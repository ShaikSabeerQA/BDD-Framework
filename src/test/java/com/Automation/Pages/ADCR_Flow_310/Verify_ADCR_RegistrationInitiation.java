package com.Automation.Pages.ADCR_Flow_310;

import java.util.HashMap;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.ImportRegistration_Approvaland_AuditTrails_Testcase_310.Import_Registration_Approval_Audit_Trails_310V;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Verify_ADCR_RegistrationInitiation extends ActionEngine {

	public static String initMainDocUniqueCode = "";
	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {
		return initMainDocUniqueCode;
	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

	}

	Properties prop;
	JavascriptExecutor js = (JavascriptExecutor) driver;

	public static String Uniquecode = "";

	public static String getUniqueCode() {
		return Uniquecode;
	}

	public static void setUniquecode(String uniquecode) {
		Uniquecode = uniquecode;
	}

	ESign esign = PageFactory.initElements(driver, ESign.class);
	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = "(//a[text()='Associated Document Change Request'])[1]")
	WebElement associateDocumentChangeRequest;

	@FindBy(xpath = "//span[text()='Associated Document Change Request']/parent::span")
	WebElement lblassociateDocumentChangeRequest;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox' and @placeholder='Search This Page']")
	WebElement searchThisPageTxtBox;
	@FindBy(xpath = "//input[@class = 'form-control caliber-textbox d-block']")
	WebElement searchThisPageTxtBox1;

	@FindBy(id = "btnClientSearch")
	WebElement searchThisPagebtn;

	@FindBy(id = "DMSDocStatusReset_AsscDocumentbtnClientSearch")
	WebElement searchThisPagebtn1;

	@FindBy(id = "btnAdvSearch")
	WebElement docPrepReqAdvancedSearch;

	@FindBy(id = "btnTtlRcrds")
	WebElement docPrepReqtotalRecordsCountBtn;

	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lbldocrecorsPerPage;

	@FindBy(id = "PageSize")
	WebElement docrecorsPerPage;

	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lbldocpageNumBoxtxt;

	@FindBy(id = "PageNo")
	WebElement docpageNumBoxtxt;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	@FindBy(id = "select2-SearchType-container")
	WebElement docsearchByDD;

	@FindBy(xpath = "//th[text()='Doc. Unique Code']")
	WebElement lblDocUniquecode;

	@FindBy(xpath = "//th[text()='Doc. Title']")
	WebElement lblDoctitle;

	@FindBy(xpath = "//th[text()='Doc Type']")
	WebElement lblDocType;

	@FindBy(xpath = "//th[text()='Stage']")
	WebElement lblStage;

	@FindBy(xpath = "//th[text()='Status']")
	WebElement lblStatus;

	/*
	 * // Document preparation request-->search by-->arrow
	 *
	 * @FindBy(id = "select2-SearchType-container") WebElement docsearchByDD;
	 *
	 * //
	 */

	@FindBy(xpath = "//li[text()='Preparation Request Initiated Between']")
	WebElement ddPreparationRequestInitiatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement buttonApplyCal;

	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddTopRec;

	@FindBy(xpath = "//td[contains(text(),'Yam_MainDoc')]")
	WebElement searchByTopRec;

	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddDocsearchByUcode;

	@FindBy(xpath = "//li[text()='Doc. Title']")
	WebElement ddTitle;

	@FindBy(id = "SrhUniqueCode")
	WebElement docPrepReqLiketxtBox;

	@FindBy(xpath = "//div[@id='SrhDiv2' and contains(text(),'Like')]")
	WebElement docPrepReqLiketxtBox2;

	@FindBy(id = "SrhDescription")
	WebElement docLikeTextBox;

	@FindBy(id = "displayBtn")
	WebElement docPrepReqApplyBtn;

	@FindBy(xpath = "//span[@id='SubTitle']/parent::div/parent::div")
	WebElement lblAssociateDocumentChangeRequestRegistration;

	@FindBy(xpath = "//button[@id='btnSubmit_1']/following-sibling::button")
	WebElement lblviewexistinghyperlink;

	@FindBy(xpath = "//label[text()='Unique Code']")
	WebElement lbluniquecode;

	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement lblDocumentUniquecode;

	@FindBy(xpath = "//label[text()='Document Unique Code']/following-sibling::div")
	WebElement valDocumentUniquecode;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement lbldocumentTitle;

	@FindBy(xpath = "//label[text()='Document Title']/following-sibling::div")
	WebElement valdocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lbldocumentversiontype;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = "//h1[@id='cfnMsg_Message']/following-sibling::span")
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDone;

	@FindBy(xpath = "//label[text()='Document Correction']")
	WebElement lbldocumentcorrection;

	@FindBy(xpath = "//label[text()='Revision']")

	WebElement lblrevision;

	@FindBy(xpath = "//input[@id='VersionType_1']")

	WebElement lblrevisionradio;

	@FindBy(xpath = "//button[@id='btnModal_DMSDocStatusReset_AsscDocument']")

	WebElement addItemAssociate;

	@FindBy(xpath = "//button[@class = 'DMSDocStatusReset_AsscDocumentAddRemoveBtn btn btn-sm  notselected']")

	WebElement addBut;

	@FindBy(xpath = "//button[@id = 'DMSDocStatusReset_AsscDocument_selectBtn']")

	WebElement addButton;

	@FindBy(xpath = "//label[@for='DMSDocStatusReset_DocResetDesc']")

	WebElement lblremarksreasons;

	@FindBy(xpath = "//textarea[@id='DMSDocStatusReset_DocResetDesc']")

	WebElement lblremarksreasonstexbox;

	@FindBy(xpath = "(//button[text()='Submit'])[2]")

	WebElement submitbtn;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;

	// done button in esign
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	@FindBy(id = "cfnMsg_Next")
	WebElement btnDon;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;

	@FindBy(xpath = " //span[@id='btnAdvSearch']")
	WebElement advSearchbtn;

	@FindBy(id = "SearchType")
	WebElement searchBox;

	@FindBy(id = "SrhUniqueCode")
	WebElement uniqueCode;

	@FindBy(xpath = "//button[@class='caliber-button-primary']")
	WebElement applybtn;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement selectDocs;

	@FindBy(xpath = "//input[@id='VersionType_1']")
	WebElement revisionRadiobtn;

	@FindBy(xpath = "//textarea[@id='DMSDocStatusReset_DocResetDesc']")
	WebElement textarea;

	@FindBy(xpath = "//button[@id='btnSubmit'][1]")
	WebElement aDCRbtnSubmit;

	@FindBy(xpath = "//input[@id='txtESignPassword']")
	WebElement passwordtxt;

	@FindBy(xpath = "//input[@id='btnConfirm_1']/self::input")
	WebElement submitEsign;

	@FindBy(xpath = "//input[@id='btnSubmitTmp_1']")
	WebElement assoDocumentPrepsubmit;

	@FindBy(xpath = "//input[@id='btnSubmitTmp']")
	WebElement mainAssoDocumentPrepsubmit;

	// input[@id='btnSubmitTmp']
	@FindBy(xpath = "//button[@id='Submit_Esign']//self::button")
	WebElement proceedEsign;

	// Element for AssociateDocChangeReqReview() Method

	@FindBy(xpath = "//a[text()='My Tasks']/self::a")
	WebElement mytasks;

	@FindBy(xpath = "//span[text()='Associated Document Change Request Approval']/self::span")
	WebElement aDCRreqapp;

	@FindBy(xpath = "a[text()='Revision']/self::a")
	WebElement documentRevisionBtn;

	// Element for AssociateDocChangeReqReview() Method

	@FindBy(xpath = "//label[text()='Approve']/self::label")
	WebElement approveBtn;

	@FindBy(xpath = "//textarea[@id='Remarks']/self::textarea")
	WebElement sendremarkstext;

	@FindBy(xpath = "//span[text()='Document Tasks']/self::span")
	WebElement documentTasks;

	// Element for Document Revision Associate docs
	@FindBy(xpath = "//a[text()='Revision']")
	WebElement documentRevision;

	@FindBy(xpath = "//input[@id='btnConfirm'] ")
	WebElement buttonSubmit;

	// Document Prep of Associate Document
	@FindBy(xpath = "//*[@id=\"ListTab\"]/tbody/tr[4]")
	WebElement associateDocPrep;
	// Document Under prepration approver submit
	@FindBy(xpath = "//button[@id='btnSubmit'][1]")
	WebElement submitEsign1;

	// Document Under Publish Initiation

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[3]")
	WebElement associateDocPublishInitiation;

	@FindBy(xpath = "//input[@id='btnConfirm']")
	WebElement associateDocPublishInitiationConfrmbtn;

	@FindBy(xpath = " //button[@class='caliber-button-primary']")
	WebElement associateDocPublishInitiationSubmitbutton;

	@FindBy(xpath = "//button[@id='ConfirmOkBtn']")
	WebElement associateDocPublishInitiationPopUpbtn;

	public void AssociateDCR() {

		PageFactory.initElements(driver, this);
	}

//	public void AssociateDocChangeRequest(String DocUniqueCodeval) {

	public void associateDocChangeRequest(HashMap<String, String> testData) {
//		String docuniquecode, String doctitle, String remarks

		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transMenu, "Transactions Menu", test);
		click4(transMenu,
				"<div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Associate Document Change Request Menu should be available.</div>",
				"<div><b>*</b> List of Menus are displayed.</div><div><b>*</b> Associate Document Change Request Menu is available.</div>",
				"Transaction Menu");
		highLightEle(driver, associateDocumentChangeRequest, "Associate Document Change Request", test);
		click4(associateDocumentChangeRequest,
				"<div><b>*</b> Associated Document Change Request Document List screen should be displayed.</div>",
				"<div><b>*</b> Associated Document Change Request Document List is displayed.</div>",
				"Associate Document Change Request Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, lblassociateDocumentChangeRequest, "Associate Document Change Request Label", test);
		// highLightEle(driver, searchThisPageTxtBox, "Search This Page TextBox", test);

		click2(searchThisPagebtn, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode;
		sendKeys(searchThisPageTxtBox, "Enter valid Document Unique code into ‘Search this Page’ textbox.",
				testData.get("documentUniqueCode"),
				"<div><b>*</b> Document Unique Code should be entered and displayed in a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, docPrepReqAdvancedSearch, "Advanced Search button", test);
		click2(docPrepReqAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(docPrepReqAdvancedSearch, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_2AC.getValue(), CommonStrings.AdvanceSearch_2AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, docPrepReqtotalRecordsCountBtn, "Total Records button", test);
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, lbldocrecorsPerPage, "Document Records PerPage Label", test);
		highLightEle(driver, docrecorsPerPage, "Document Records PerPage", test);
		highLightEle(driver, lbldocpageNumBoxtxt, "Document Page Number Textbox Label", test);
		highLightEle(driver, docpageNumBoxtxt, "Document Page Number Textbox Label", test);
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		highLightEle(driver, docsearchByDD, "Document Search By Dropdown", test);
		click2(docsearchByDD, "Click on Search By Dropdown.", CommonStrings.ADCRsearchByDropdown_AC.getValue(),
				CommonStrings.ADCRsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddTopRec, "Top250 Records Dropdown", test);
		highLightEle(driver, ddDocsearchByUcode, "Search By Uniquecode Dropdown", test);
		highLightEle(driver, ddTitle, "Title Dropdown", test);
		highLightEle(driver, ddPreparationRequestInitiatedBetween, "Preparation Request Initiated Between Dropdown",
				test);
		highLightEle(driver, ddPreparationRequestInitiatedBetween, "Preparation Request Initiated Between Dropdown",
				test);
		highLightEle(driver, ddTopRec, "Top250 Records Dropdown", test);
		click2(ddTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		highLightEle(driver, docPrepReqApplyBtn, "Apply button", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);

		highLightEle(driver, docsearchByDD, "Document Search By Dropdown", test);
		click2(docsearchByDD, "Click on Search By Dropdown.", CommonStrings.ADCRsearchByDropdown_AC.getValue(),
				CommonStrings.ADCRsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddDocsearchByUcode, "Search By Uniquecode Dropdown", test);
		click4(ddDocsearchByUcode, "<div><b>*</b> Doc. Uniquecode textbox should be displayed.</div>",
				"<div><b>*</b> Doc. Unique Code textbox is displayed.</div>", "Doc. Unique Code option");
		highLightEle(driver, docPrepReqLiketxtBox, "Uniquecode Textbox", test);

		sendKeys(docPrepReqLiketxtBox, "Enter valid Doc. Unique Code into the Doc. Unique Code textbox.", uniquecode,
				"Doc. Unique Code should be entered and displayed in a textbox.", "Doc. Unique Code",
				"Doc Unique Code textbox");
		highLightEle(driver, docPrepReqApplyBtn, "Apply button", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, docsearchByDD, "Document Search By Dropdown", test);
		click2(docsearchByDD, "Click on Search By Dropdown.", CommonStrings.ADCRsearchByDropdown_AC.getValue(),
				CommonStrings.ADCRsearchByDropdown_AR.getValue(), "Search By Dropdown");
		highLightEle(driver, ddTitle, "Doc. Title Dropdown", test);
		click4(ddTitle, "<div><b>*</b> Doc. Title textbox should be displayed.</div>",
				"<div><b>*</b> Doc. Title textbox is displayed.</div>", "Doc. Title option");
		highLightEle(driver, docLikeTextBox, "Document Title Textbox", test);

		sendKeys(docLikeTextBox, "Enter valid Doc. Title into the Doc. Title textbox.", testData.get("documentTitle"),
				"Doc, Title should be entered and displayed in a textbox.", "Doc. Title", "Doc. Title textbox");
		highLightEle(driver, docPrepReqApplyBtn, "Apply button", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, docsearchByDD, "Document Search By Dropdown", test);
		click2(docsearchByDD, "Click on Search By Dropdown.", CommonStrings.ADCRsearchByDropdown_AC.getValue(),
				CommonStrings.ADCRsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddPreparationRequestInitiatedBetween, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between option");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(buttonApplyCal);
		highLightEle(driver, docPrepReqApplyBtn, "Apply button", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, docsearchByDD, "Document Search By Dropdown", test);
		click2(docsearchByDD, "Click on Search By Dropdown.", CommonStrings.ADCRsearchByDropdown_AC.getValue(),
				CommonStrings.ADCRsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click4(ddDocsearchByUcode, "<div><b>*</b> Doc. Uniquecode textbox should be displayed.</div>",
				"<div><b>*</b> Doc. Unique Code textbox is displayed.</div>", "Doc. Unique Code option");
		highLightEle(driver, docPrepReqLiketxtBox, "Uniquecode Textbox", test);
		sendKeys(docPrepReqLiketxtBox, "Enter valid Doc. Unique Code into the Doc. Unique Code textbox.", uniquecode,
				"Doc. Unique Code should be entered and displayed in a textbox.", "Doc. Unique Code",
				"Doc Unique Code textbox");
		highLightEle(driver, docPrepReqApplyBtn, "Apply button", test);
		click2(docPrepReqApplyBtn, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(docPrepReqtotalRecordsCountBtn, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		highLightEle(driver, lblDocUniquecode, "Dpcument Uniquecode Label", test);
		highLightEle(driver, lblDoctitle, "Document Uniquecode Title", test);
		highLightEle(driver, lblDocType, "Document Type Label", test);
		highLightEle(driver, lblStage, "Stage Label", test);
		highLightEle(driver, lblStatus, "Status Label", test);
		highLightEle(driver, selectingDocument, "Selecting Document", test);

		click4(selectingDocument,
				"<div><b>*</b> Associated Document Change Request Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Associated Document Change Request Registration Initiation screen is displayed.</div>",
				"Doc. Unique Code value");
		highLightEle(driver, lblAssociateDocumentChangeRequestRegistration, "Stage Label", test);
		highLightEle(driver, lblviewexistinghyperlink, "Stage Label", test);
		highLightEle(driver, lbluniquecode, "Stage Label", test);
		highLightEle(driver, lblDocumentUniquecode, "Stage Label", test);
		highLightEle(driver, valDocumentUniquecode, "Stage Label", test);
		highLightEle(driver, lbldocumentTitle, "Stage Label", test);
		highLightEle(driver, valdocumentTitle, "Stage Label", test);
		highLightEle(driver, lbldocumentversiontype, "Stage Label", test);
		highLightEle(driver, lblrevision, "Revision Label", test);
		highLightEle(driver, lbldocumentcorrection, "Revision Label", test);
		highLightEle(driver, lblrevisionradio, "Revision Label", test);
		click4(lblrevisionradio, "<div><b>*</b> Document Version Revision radio button should be selected.</div>",
				"<div><b>*</b> Document Version Revision radio button is selected.</div>",
				"Document Version Revision radio button");

		click2(addItemAssociate, "Click on Submit button",
				"<div><b>*</b> add Item button should be clicked.</div><div><b>*</b> Associate Documents List Screen should be displayed if configured.</div>",
				"Associate Document List.</div><div><b>*</b> Associate Document List is displayed.</div>",
				"Associate Document List");
		TimeUtil.mediumWait();

		click2(searchThisPagebtn1, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		String assuniquecode = Import_Registration_Approval_Audit_Trails_310V.mainDocUniqueCode2;
		sendKeys(searchThisPageTxtBox1, "Enter valid Document Unique code into ‘Search this Page’ textbox.",
				assuniquecode, "<div><b>*</b> Document Unique Code should be entered and displayed in a textbox.</div>",
				"Document Unique Code.</div>", "Search this page textbox");

		click2(addBut, "Click on add button",
				"<div><b>*</b> add  button should be clicked.</div><div><b>*</b> Associate Document Change Request Registration Screen should be displayed.</div>",
				"Associate Document Change Request Registration.</div><div><b>*</b> Associate Document List is displayed.</div>",
				"Associate Document Change Request Registration");

		click2(addButton, "Click on add button",
				"<div><b>*</b> add  button should be clicked.</div><div><b>*</b> Associate Document Change Request Registration Screen should be displayed.</div>",
				"Associate Document Change Request Registration.</div><div><b>*</b> Associate Document List is displayed.</div>",
				"Associate Document Change Request Registration");

		highLightEle(driver, lblremarksreasons, "Revision Label", test);
		highLightEle(driver, lblremarksreasonstexbox, "Remarks/Reasons Textbox", test);
		sendKeys(lblremarksreasonstexbox, "Enter valid Reason(s) into the Reason(s) textbox.", testData.get("remarks"),
				"Reason(s) should be entered and dispalyed in a textbox.", "Reason(s)", "Reason(s) textbox");
		highLightEle(driver, submitbtn, "Submit button", test);

		click2(submitbtn, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_SK1"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);

//		click4(EsignProceed,
//				"<div><b>*</b> Confirmation Message should be displayed as Associated Document Change Request Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
//				"<div><b>*</b> Confirmation Message is displayed as Associated Document Change Request Registration Initiated Unique Code {Unique Code} along with Done button.</div>",
//				"Proceed button");

		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK1"));

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		TimeUtil.shortWait();
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);

		click4(btnDon,
				"<div><b>*</b> Associated Document Change Request Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Associated Document Change Request Document List screen is displayed.</div>",
				"Done button");

	}

}
