package com.Automation.Pages.ADCR_Complete_End_To_End_Flow;

import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Base.TestEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class ADCR_Publish_Initiation_Approval_E2E extends ActionEngine {

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	// - main Document Code

	public static String initMainDocUniqueCode = "";
	public static String initMainDocUniqueCode2 = "";

	public static String mainDocUniqueCode;
	public static String mainDocUniqueCode2;

	public static String getMainDocUniqueCode() {

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

//	        System.out.println("=="+docTitleText);

	}

	public static String getMainDocUniqueCode2() {// Accessor

		return initMainDocUniqueCode2;

	}

	public static void setMainDocUniqueCode2(String mainDocUniqueCode2) {// Mutator

		initMainDocUniqueCode2 = mainDocUniqueCode2;

//	        System.out.println("=="+docTitleText);

	}

	public static String Uniquecode = "";

	public static String getUniqueCode() {
		return Uniquecode;
	}

	public static void setUniquecode(String uniquecode) {
		Uniquecode = uniquecode;
	}

	public static String AssociateUniquecode = "";

	public static String getAssociateUniquecode() {
		return AssociateUniquecode;
	}

	public static void setAssociateUniquecode(String associateunicode) {
		AssociateUniquecode = associateunicode;
	}

	JavascriptExecutor js = (JavascriptExecutor) driver;

	ESign esign = PageFactory.initElements(driver, ESign.class);

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = "//span[text()='Document Publish']/parent::span")
	WebElement labelDocumentPublishUnderPublishDocumentsList;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[1]")
	WebElement slectingSecondDoc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[3]/td[1]")
	WebElement slectingSecondDoc2;
	@FindBy(xpath = "(//tbody/tr[@id='Pubclckrwurl'])[2]/child::td[1]")
	WebElement assdocselection;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[6]/a")
	WebElement hyperLinkViewAssociate;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[6]/a")
	WebElement hyperLinkViewMain;

	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement eleMyTask;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement lblMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement lblDocTasks;

	@FindBy(xpath = "//span[text()='Document Tasks']/parent::span")
	WebElement labelDocumetTaskDocumentList;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox d-block']")
	WebElement searchThisPagetextbox;

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement btnClientSearch;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBoxClientSearch;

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

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Doc. Unique Code']")
	WebElement labelDocumentUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement valueDocumentUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Doc. Title']")
	WebElement labelDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[2]")
	WebElement valueDocumentTitle;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Doc Type']")
	WebElement labelDocumentType;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[3]")
	WebElement valueDocumentType;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Stage']")
	WebElement labelStage;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[4]")
	WebElement valueStage;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Incharge Group/User']")
	WebElement labelInchargeGroupUser;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[5]")
	WebElement valueInchargeGroupUser;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[text()='Status']")
	WebElement labelStatus;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[6]")
	WebElement valueStatus;

	// records per page label
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblRecordsPerPage;

	// records per page text box
	@FindBy(xpath = "//input[@id='PageSize']")
	WebElement txtBoxRecPerPage;

	@FindBy(xpath = "//span[@id='PageSize-error']")
	WebElement errRecPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblpageNo;

	// text box page no
	@FindBy(xpath = "//input[@id='PageNo']")
	WebElement txtBoxPageNo;

	@FindBy(xpath = "//span[@id='PageNo-error']")
	WebElement errPageNNo;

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

	// Calender icon
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	// Apply button in calender
	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	// cancel button in calender
	@FindBy(xpath = "//button[text()='CANCEL' and @class='cancelBtn caliber-button-sm caliber-button-auto caliber-button-secondary mr-4']")
	WebElement btnCancelCal;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtLikeDocTitle;

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//div[@id='FromDate_dateRangeSelector']/../preceding-sibling::div[1]/input")
	WebElement txtLike;

	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;
	// -------------------------------------------------------------------------------------labels---------------------------------------------------------------------
	// MainHeading
	@FindBy(xpath = "//span[text()='Document Publish']/..")
	WebElement titleHeading;

	@FindBy(xpath = "//th[contains(text(),'Unique Code')]")
	WebElement lblUniqCode;

	@FindBy(xpath = "//th[contains(text(),'Version Number')]")
	WebElement lblVersionNum;

	@FindBy(xpath = "//th[contains(text(),'Document Title')]")
	WebElement lblDocTitle2;

	@FindBy(xpath = "//th[contains(text(),'Document Type')]")
	WebElement lblDocType2;

	@FindBy(xpath = "//th[text()='VersionType']")
	WebElement lblVersionType;

	@FindBy(xpath = "//th[text()='Document Type']")
	WebElement lblDocumentType;

	@FindBy(xpath = "//th[text()='Complete Audit Trails']")
	WebElement lblCompltAuditTrails;

	@FindBy(xpath = "//th[contains(text(),'Complete Audit Trails')]/following-sibling::th")
	WebElement lblSelectall;

	@FindBy(xpath = "//th[text()='Publish Status']")
	WebElement lblPublishStatus;

	@FindBy(xpath = "//th[text()='Target Date']")
	WebElement lblTargetDate;

	// page heading
	@FindBy(xpath = "//span[text()=' Document Publish ']/../..")
	WebElement initiatorpageHeadingPublish;

	// label uniq code
	@FindBy(xpath = "//label[@for='DocumentPublish_DocPubCode']")
	WebElement lblUniqCodePublish;

	// value uniq code
	@FindBy(xpath = "//label[@for='DocumentPublish_DocPubCode']/following-sibling::input")
	WebElement valuniqcodePublish;

	// label document title
	@FindBy(xpath = "//label[@for='DocumentPublish_DocPubDesc']")
	WebElement lbldocTitlePublish;

	// value document title
	@FindBy(xpath = "//label[@for='DocumentPublish_DocPubDesc']/following-sibling::input")
	WebElement valDocTitlePublish;

	// label version number
	@FindBy(xpath = "//label[@for='DocumentPublish_VersionNo']")
	WebElement lblVersionNumPunlish;

	// value version number
	@FindBy(xpath = "//label[@for='DocumentPublish_VersionNo']/following-sibling::input")
	WebElement valVersionNumPublish;

	// label effective form
	@FindBy(xpath = "//label[@for='DocumentPublish_EffectiveDate']")
	WebElement lbleffectiveFromPublish;

	// text box effective frome
	@FindBy(id = "DocumentPublish_EffectiveDate_display")
	WebElement txtBoxEffectiveFromPublish;

	// calender icon at effective from
	@FindBy(xpath = "//button[@id='DocumentPublish_EffectiveDate_btn']/span")
	WebElement iconCalEffectiveFromPublish;

	@FindBy(xpath = "//div[@class='daterangepicker ltr auto-apply show-ranges single openscenter show-calendar']")
	WebElement datePickerId;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li[text()='Today'])[1]")
	WebElement btnToday;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li/following-sibling::li[text()='Yesterday'])[1]")
	WebElement btnYesterday;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li[text()='Today'])[2]")
	WebElement btnToday2;

	@FindBy(xpath = "(//div[@class='ranges'])[2]/ul/li[text()='Yesterday']")
	WebElement btnYesterday2;

	@FindBy(xpath = "(//td[@data-title='r3c1'])[3]")
	WebElement nextDayDate;

	@FindBy(xpath = "(//td[@data-title='r3c2'])[3]")
	WebElement dateBeyondSRBfr;

	@FindBy(xpath = "(//th[@class='next available'])[3]")
	WebElement nextMonth;

	@FindBy(xpath = "//span[@id='DocumentPublish_EffectiveDate-error']")
	WebElement errMessageEffectiveFromPublish;

	@FindBy(xpath = "//span[@id='DocumentPublish_ReviewDate-error']")
	WebElement errMessageReviewBfrPublish;

	// label review required
	@FindBy(xpath = "//label[@for='DocumentPublish_ReviewRequired']")
	WebElement lblReviewRequired;

	// review required radio button yes
	@FindBy(xpath = "//input[@name='DocumentPublish.ReviewRequired']/following-sibling::label[text()='Yes']")
	WebElement rdo_Yes_ReviewRequiredPublish;

	// review required radio button No
	@FindBy(xpath = "//input[@name='DocumentPublish.ReviewRequired']/following-sibling::label[text()='No']")
	WebElement rdo_No_ReviewRequiredPublish;

	// label review before
	@FindBy(xpath = "//label[@for='DocumentPublish_ReviewDate']")
	WebElement lblReviewbefore;

	// calender icon review befor
	@FindBy(xpath = "//button[@id='DocumentPublish_ReviewDate_btn']/span")
	WebElement iconCalReviewbeforePublish;

	// next day date
	// td[contains(@class,'today active start-date active end-date
	// available')]/following-sibling::td[1]
//			@FindBy(xpath = "(//div[@class='calendar-table'])[3]/table/thead/following-sibling::tbody/descendant::td[@class='today available']/following-sibling::td[1]")
//			WebElement nextDaydateReviewBfrPublish;
	// td[@class='today available']/following-sibling::td[1]

	@FindBy(id = "DocumentPublish_ReviewDate-error")
	WebElement errorMessageReviewBfr;

	// review befor textBox
	@FindBy(id = "DocumentPublish_ReviewDate_display")
	WebElement txtBoxReviewBfrPublish;

	// label auto publish as yes
	@FindBy(xpath = "//label[contains(text(),' Auto Publish Associate')]")
	WebElement lblautoPublish;

	// radio button yes at auto distribution
	@FindBy(xpath = "//input[@name='DocumentPublish.AutoPublish']/following-sibling::label[text()='Yes']")
	WebElement rdo_Yes_AutoDistributionPublish;

	// radio button no at auto distribution
	@FindBy(xpath = "//input[@name='DocumentPublish.AutoPublish']/following-sibling::label[text()='No']")
	WebElement rdo_No_AutoDistributionPublish;

	// label previous version
	@FindBy(xpath = "//label[text()='Previous Version']")
	WebElement lblPrevVersionPublish;

	// hyperlink document view
	@FindBy(xpath = "//label[text()='Previous Version']/following-sibling::div/a[text()='Document View']")
	WebElement linkHyperdocView;

	// hyper link document complete audit trails
	@FindBy(xpath = "//label[text()='Previous Version']/following-sibling::div/a[2]")
	WebElement linkHyperDocCompleteAuditTrails;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement completeauditlbl;

	// Previous Version Effective Date
	@FindBy(xpath = "//label[text()='Previous Version Effective Date']")
	WebElement lblPrevVersioneffectivedate;

	// hyperlink document view
	@FindBy(xpath = "//label[text()='Previous Version Effective Date']/following-sibling::div/label")
	WebElement valuePrevVersioneffectivedate;

	// Previous Version Review Date
	@FindBy(xpath = "//label[text()='Previous Version Review Date']")
	WebElement lblPrevVersionReviewdate;

	@FindBy(xpath = "//label[text()='Previous Version Review Date']/following-sibling::div/label")
	WebElement valuePrevVersionReviewdate;

	// ---------------------------------------------------------- complete AUDIT
	// TRAILS---------------------------------------------------------------------------------------------------
	@FindBy(xpath = "//span[text()='Complete Audit Trails ']/..")
	WebElement auditTrailsHeading;

	@FindBy(xpath = "//span[text()='Preparation Request']")
	WebElement lblPrepRequest;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']")
	WebElement btnBack;

	// audit revision title Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevAT;

	// registration value Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValue;

	// Document type label audit trails
	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement lblDocTypeAT;

	// Document type value audit trails
	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement valDocTypeAT;

	// Department type label audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement lblDeptTypeAT;

	// Department type value audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement valDeptTypeAT;

	// document repository/section label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Repository/Section')]")
	WebElement lblDocRepoORSEcAT;

	// document repository/section value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Repository/Section')]/following-sibling::span")
	WebElement valDocRepoORSEcAT;

	// Department Name label audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
	WebElement lblDeptNameAT;

	// Department Name value audit trail
	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::span")
	WebElement valDeptNameAT;

	// document version type label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lblDocVerTypeAT;

	// document version type value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]/following-sibling::span")
	WebElement valDocVerTypeAT;

	// Existing Version Document label audit trail
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]")
	WebElement lblExiVerDocAT;

	// Existing Version Document value audit trail
	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]/following-sibling::span")
	WebElement valExiVerDocAT;

	// initial document title label
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]")
	WebElement lblIniDocTitleAT;

	// value initial document title
	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]/following-sibling::span")
	WebElement valIniDocTitleAT;

	// label final document title
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]")
	WebElement lblFinalDocTitleAT;

	// value final document title
	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]/following-sibling::span")
	WebElement valFinalDocTitleAT;

	// Unique Code Definition label audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]")
	WebElement lblUniqCodeDefAT;

	// Unique Code Definition value audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]/following-sibling::span")
	WebElement valUniqCodeDefAT;

	// Document Base Code label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]")
	WebElement lblDocBaseCodeAT;

	// Document Base Code value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]/following-sibling::span")
	WebElement valDocBaseCodeAT;

	// Document Unique Code label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement lbldocUniqCodeAT;

	// Document Unique Code value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement valdocUniqCodeAT;

	// Document Version Number label audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]")
	WebElement lblDocVerNumAT;

	// Document Version Number value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]/following-sibling::span")
	WebElement valDocVerNumAT;

	// Caption Value label audit trail
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]")
	WebElement lblCaptionvalue;

	// Caption Value audit trail
	@FindBy(xpath = "//label[contains(text(),'Caption Value')]/following-sibling::span")
	WebElement valCaptionvalue;

	// label change control number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]")
	WebElement lblChangrCntrlNum;

	// value change control number
	@FindBy(xpath = "//label[contains(text(),'Change Control Number')]/following-sibling::span")
	WebElement valChangrCntrlNum;

	// Approval label audit trail
	@FindBy(xpath = "//label[contains(text(),'Approver')]")
	WebElement lblApprovalAT;

	// Approval value audit trail
	@FindBy(xpath = "//label[contains(text(),'Approver')]/following-sibling::span")
	WebElement valApprovalAT;

	// file attachment if any label audit trail
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]")
	WebElement lblFileAttachAT;

	// file attachment if any value audit trail
	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]/following-sibling::span")
	WebElement valFileAttachAT;

	// label preparation
	@FindBy(xpath = "//span[text()='Preparation']")
	WebElement lblPreparationAuditTrails;

	// label revision number
	@FindBy(xpath = "(//span[contains(text(),'Revision No.:')])[2]")
	WebElement lblrevisionNum;

	// label registration
	@FindBy(xpath = "(//span[contains(text(),'0 -  Registration')])[2]")
	WebElement lblRegistration;

	// label unique code
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[3]")
	WebElement lbluniqCodeAuditTrails;

	// label value unique code
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[3]/following-sibling::span")
	WebElement valuniqCodeAuditTrails;

	// label document title
	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[3]")
	WebElement lblDocTitleAuditTrails;

	// value document title
	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[3]/following-sibling::span")
	WebElement valDocTitleAuditTrails;

	// label change control number
	@FindBy(xpath = "(//label[contains(text(),'Change Control Number')])[2]")
	WebElement lblChnageControlNumAuditTrails;

	// value change control number
	@FindBy(xpath = "(//label[contains(text(),'Change Control Number')])[2]/following-sibling::span")
	WebElement valChnageControlNumAuditTrails;

	// label distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]")
	WebElement lblDistDeptAuditTrails;

	// value distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following-sibling::span")
	WebElement valDistDeptAuditTrails;

	// label distribution department
	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])[2]")
	WebElement lblDistDeptAuditTrails2;

	// value distribution department
	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')]/following-sibling::span)[2]")
	WebElement valDistDeptAuditTrails2;

	// lable Department
	@FindBy(xpath = "(//th[text()='Department'])[1]")
	WebElement lblDepartmentAuditTrails;

	// value Department
	@FindBy(xpath = "(//th[text()='Department'])[1]/../../following-sibling::tbody/tr/td")
	WebElement valDepartmentAuditTrails;

	// lable no of copies
	@FindBy(xpath = "(//th[text()='Department'])[1]/following-sibling::th[1]")
	WebElement lblnoOfCopiesAuditTrails;

	// value no of copies
	@FindBy(xpath = "(//th[text()='Department'])[1]/../../following-sibling::tbody/tr/td[2]")
	WebElement valnoOfCopiesAuditTrails;

	// lable allow to view
	@FindBy(xpath = "(//th[text()='Department'])[1]/following-sibling::th[2]")
	WebElement lblAllowToViewAuditTrails;

	// value allow to view
	@FindBy(xpath = "(//th[text()='Department'])[1]/../../following-sibling::tbody/tr/td[3]")
	WebElement valAllowToViewAuditTrails;

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To ')])[2]")
	WebElement lblApprovalAssinedAssociate;

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To ')])[2]/following-sibling::span")
	WebElement valApprovalAssinedAssociate;

	// label margins
	@FindBy(xpath = "//label[text()='Top:']/../../../../../preceding-sibling::label")
	WebElement lblMarginsAuditTrails;

	// label top
	@FindBy(xpath = "//label[text()='Top:']")
	WebElement lblTopAuditTrails;

	// value top
	@FindBy(xpath = "//label[text()='Top:']/../following-sibling::td[1]")
	WebElement valTopAuditTrails;

	// label bottom
	@FindBy(xpath = "//label[text()='Bottom:  ']")
	WebElement lblBottomAuditTrails;

	// value bottom
	@FindBy(xpath = "//label[text()='Bottom:  ']/../following-sibling::td[1]")
	WebElement valBottomAuditTrails;

	// label left
	@FindBy(xpath = "//label[text()='Left:']")
	WebElement lblLeftAuditTrails;

	// value left
	@FindBy(xpath = "//label[text()='Left:']/../following-sibling::td[1]")
	WebElement valLeftAuditTrails;

	// label right
	@FindBy(xpath = "//label[text()='Right:']")
	WebElement lblRightAuditTrails;

	// value right
	@FindBy(xpath = "//label[text()='Right:']/../following-sibling::td[1]")
	WebElement valRightAuditTrails;

	// label head from top
	@FindBy(xpath = "//label[text()='Header From Top:']")
	WebElement lblHeadFromTopAuditTrails;

	// value head from top
	@FindBy(xpath = "//label[text()='Header From Top:']/../following-sibling::td[1]")
	WebElement valHeadFromTopAuditTrails;

	// label footer from bottom
	@FindBy(xpath = "//label[text()='Footer From Bottom:']")
	WebElement lblfooterFromBottomAuditTrails;

	// value footer from bottom
	@FindBy(xpath = "//label[text()='Footer From Bottom:']/../following-sibling::td[1]")
	WebElement valFooterFromBottomAuditTrails;

	// label page size
	@FindBy(xpath = "//label[contains(text(),'Page Size')]")
	WebElement lblPageSizeAuditTrails;

	// value page size
	@FindBy(xpath = "//label[contains(text(),'Page Size')]/following-sibling::span")
	WebElement valPazeSizeAuditTrails;

	// label work flow
	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]")
	WebElement lblWorkFlowAuditTrails;

	// value work flow
	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]/following-sibling::span")
	WebElement valWorkFlowAuditTrails;

	// label approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]")
	WebElement lblApprovalAssignedTo;

	// value approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]/following-sibling::span")
	WebElement valApprovalAssignedTo;

	// label approval assigned to associate
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lblapprovalAssignedAssociate;

	// value approval assigned to associate
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following-sibling::span")
	WebElement valapprovalAssignedToAssociate;

	// label format
	@FindBy(xpath = "//label[contains(text(),'Format')]")
	WebElement lblFormatAuditTrails;

	// value format
	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a")
	WebElement valFormatAuditTrails;

	// close button format
	@FindBy(id = "FormatPreviewCloseBtn")
	WebElement btnCloseFormat;

	// label external document
	@FindBy(xpath = "//label[contains(text(),'External Document')]")
	WebElement lblExternalDocAuditTrails;

	// value external document
	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a")
	WebElement valExternalDocAuditTrails;

	@FindBy(xpath = "//div[@style='height:520px']/preceding-sibling::div/span[@id='PreviewCloseBtn']")
	WebElement btnCloseExternalDocAuditTrails;

	// span[@class='list-filter-icons popup-close-button
	// iframe-popup-close-button'][@id='c']
	@FindBy(xpath = "//div[@id='PreviewModal']/div[@role='document']/descendant::span")
	WebElement btnCloseExternalDocAuditTrailsInside;
	// div[@id='PreviewModal']/div[@role='document']/descendant::span

	// label document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]")
	WebElement lblE_SignedByAuditTrails;

	// valuel document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]/following-sibling::span")
	WebElement valE_SignedByAuditTrails;

	// label document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]")
	WebElement lblE_SignedOnAuditTrails;

	// valuel document writer task esigned by
	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]/following-sibling::span")
	WebElement valE_SignedOnAuditTrails;

	// Event label audit trail
	@FindBy(xpath = "(//span[text()='Events'])[2]")
	WebElement AuditTrails;

	// label document publish
	@FindBy(xpath = "//span[text()='Document Publish']/..")
	WebElement lblDocPublish;

	// label revision number
	@FindBy(xpath = "(//span[contains(text(),'Revision No.:')])[3]")
	WebElement lblrevisionNumPublish;

	// label registration
	@FindBy(xpath = "(//span[contains(text(),'0 -  Registration')])[3]")
	WebElement lblRegistrationPublish;

	// label document type
	@FindBy(xpath = "(//label[contains(text(),'Document Type')])[2]")
	WebElement lbldocType;

	// val document type
	@FindBy(xpath = "(//label[contains(text(),'Document Type')])[2]/following-sibling::span")
	WebElement valdoctype;

	// label unique code publish
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[4]")
	WebElement lbluniqcodePub;

	// value unique code publish
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[4]/following-sibling::span")
	WebElement valUniqCodePub;

	// label document title
	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[4]")
	WebElement lbldocTitlePub;

	// value document title
	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[4]/following-sibling::span")
	WebElement valdocTitlePub;

	// label version number
	@FindBy(xpath = "(//label[contains(text(),'Version Number')])[2]")
	WebElement lblVersionNumPub;

	// value version number
	@FindBy(xpath = "(//label[contains(text(),'Version Number')])[2]/following-sibling::span")
	WebElement valVersionNumPub;

	// label effective from
	@FindBy(xpath = "//label[contains(text(),'Effective From')]")
	WebElement lbleffectiveFromPub;

	// value effective from
	@FindBy(xpath = "//label[contains(text(),'Effective From')]/following-sibling::span")
	WebElement valeffectiveFromPub;

	// label review required
	@FindBy(xpath = "//label[contains(text(),'Review Required')]")
	WebElement lblReviewrequiredPub;

	// value review required
	@FindBy(xpath = "//label[contains(text(),'Review Required')]/following-sibling::span")
	WebElement valReviewrequiredPub;

	// lable review before
	@FindBy(xpath = "//label[contains(text(),'Review Before')]")
	WebElement lblReviewBfrPub;

	// value review before
	@FindBy(xpath = "//label[contains(text(),'Review Before')]/following-sibling::span")
	WebElement valReviewBfrPub;

	// label auto publish
	@FindBy(xpath = "//label[contains(text(),'Auto Publish Associated ')]")
	WebElement lblAutoPublish;

	// value auto publish
	@FindBy(xpath = "//label[contains(text(),'Auto Publish Associated ')]/following-sibling::span")
	WebElement valAutoPublish;

	// label auto distribution
	@FindBy(xpath = "//label[contains(text(),'Auto Distribute/Auto Print Request After Publish')]")
	WebElement lblAutoDistributionPub;

	// value auto distribution
	@FindBy(xpath = "//label[contains(text(),'Auto Distribute/Auto Print Request After Publish')]/following-sibling::span")
	WebElement valAutoDistributionPub;

	// label distribution department
	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])[2]")
	WebElement lblDistDeptPub;

	// value distribution department
	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])[2]/following-sibling::span")
	WebElement valDistDeptPub;

	// lable Department
	@FindBy(xpath = "(//th[text()='Department'])[2]")
	WebElement lblDepartmentPub;

	// value Department
	@FindBy(xpath = "(//th[text()='Department'])[2]/../../following-sibling::tbody/tr/td")
	WebElement valDepartmentPub;

	// value Department
	@FindBy(xpath = "(//th[text()='Department'])[2]/../../following-sibling::tbody/tr/td[1]")
	WebElement valDepartmentPub2;

	// lable no of copies
	@FindBy(xpath = "(//th[text()='Department'])[2]/following-sibling::th[1]")
	WebElement lblnoOfCopiesPub;

	// value no of copies
	@FindBy(xpath = "(//th[text()='Department'])[2]/../../following-sibling::tbody/tr/td[2]")
	WebElement valnoOfCopiesPub;

	// lable allow to view
	@FindBy(xpath = "(//th[text()='Department'])[2]/following-sibling::th[2]")
	WebElement lblAllowToViewPub;

	// value allow to view
	@FindBy(xpath = "(//th[text()='Department'])[2]/../../following-sibling::tbody/tr/td[3]")
	WebElement valAllowToViewPub;

	// label approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[3]")
	WebElement lblApprovalAssignedTPub;

	// label approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[3]/following-sibling::span")
	WebElement valApprovalAssignedTPub;

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]")
	WebElement lblApprovalAssignedInitiation;

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]/following-sibling::span")
	WebElement valApprovalAssignedInitiation;

	// value approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[3]/following-sibling::span")
	WebElement valApprovalAssignedToPub;

	// label print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]")
	WebElement lblPrintReason;

	// value print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement valPrintReason;

	// label print reqest
	@FindBy(xpath = "//span[text()='Print Request']")
	WebElement lblPrintRequest;

	// label unique code
	@FindBy(xpath = "//th[text()='Unique Code']")
	WebElement lblUniqcodePrintRequest;

	// value unique code
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[1]")
	WebElement valUniqcodePrintRequest;

	// label print type
	@FindBy(xpath = "//th[text()='Print Type']")
	WebElement lblprintType;

	// value print type
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[2]")
	WebElement valprintType;
	// ----------------------------------------------------------------------------------------------------------------------------
	// label audit trails
	@FindBy(xpath = "//th[text()='Audit Trails']")
	WebElement lblAuditTrailsPub;

	// value audit trails
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[3]/a")
	WebElement valAuditTrailsPub;

	// labelPrintRequestAuditTrails
	@FindBy(xpath = "//span[text()='Print Request ']/..")
	WebElement lblPrintRequestAuditTrails;

	// label uniq code print audit trails
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]")
	WebElement lblUniqCodePrintRequestAuditTrails;

	// value uniq code print audit trails
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]/following-sibling::span")
	WebElement valUniqCodePrintRequestAuditTrails;

	// label document uniq code print audit trails
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[2]")
	WebElement lblDocUniqCodePrintRequestAuditTrails;

	// value uniq code print audit trails
	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[2]/following-sibling::span")
	WebElement valDocUniqCodePrintRequestAuditTrails;

	// label document title
	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement lbldocTitlePrintRequestAuditTrails;

	// value document title
	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valdocTitlePrintRequestAuditTrails;

	// label auto distribution workflow
	@FindBy(xpath = "//label[contains(text(),'Auto Distribution Workflow')]")
	WebElement lblAutoDistWorkFlowPrintRequestAuditTrails;

	// value auto distribution workflow
	@FindBy(xpath = "//label[contains(text(),'Auto Distribution Workflow')]/following-sibling::span")
	WebElement valAutoDistWorkFlowPrintRequestAuditTrails;

	// lable print type
	@FindBy(xpath = "//label[contains(text(),'Print Type')]")
	WebElement lblPrintTypePrintRequestAuditTrails;

	// value print type
	@FindBy(xpath = "//label[contains(text(),'Print Type')]/following-sibling::div")
	WebElement valPrintTypePrintRequestAuditTrails;

	// label change hiostory required
	@FindBy(xpath = "//label[contains(text(),'Change History Required')]")
	WebElement lblChngHistReqPrintRequestAuditTrails;

	// value change hiostory required
	@FindBy(xpath = "//label[contains(text(),'Change History Required')]/following-sibling::div")
	WebElement valChngHistReqPrintRequestAuditTrails;

	// label Required Copy Count
	@FindBy(xpath = "//label[contains(text(),'Required Copy Count')]")
	WebElement lblReqCopyCountPrintRequestAuditTrails;

	// value Required Copy Count
	@FindBy(xpath = "//label[contains(text(),'Required Copy Count')]/following-sibling::div")
	WebElement valReqCopyCountPrintRequestAuditTrails;

	// value request for copy to
	@FindBy(xpath = "//label[contains(text(),'Request For Copy To')]")
	WebElement lblReqForCopyPrintRequestAuditTrails;

	// value request for copy to
	@FindBy(xpath = "//label[contains(text(),'Request For Copy To')]/following-sibling::div")
	WebElement valReqForCopyPrintRequestAuditTrails;

	// label copy to
	@FindBy(xpath = "(//label[contains(text(),'Copy To')])[2]")
	WebElement lblCopyToPrintRequestAuditTrails;

	// value copy to
	@FindBy(xpath = "(//label[contains(text(),'Copy To')]/following-sibling::div)[2]")
	WebElement valCopyToPrintRequestAuditTrails;

	// label departments
	@FindBy(xpath = "//th[contains(text(),'Department(s)')]")
	WebElement lblDepartmentsPrintRequestAuditTrails;

	// label department name
	@FindBy(xpath = "//th[contains(text(),'Department Name')]")
	WebElement lblDepatmentNamePrintRequestAuditTrails;

	// value department name
	@FindBy(xpath = "//th[contains(text(),'Department Name')]/../../following-sibling::tbody/tr/td[1]")
	WebElement valDepatmentNamePrintRequestAuditTrails;

	// label Document
	@FindBy(xpath = "//th[contains(text(),'Document(s)')]")
	WebElement lblDocumentsPrintRequestAuditTrails;

	// value Document
	@FindBy(xpath = "//th[contains(text(),'Department Name')]/../../following-sibling::tbody/tr/td[2]")
	WebElement valDocumentsPrintRequestAuditTrails;

	// label no of copies
	@FindBy(xpath = "//th[contains(text(),'No. of Copies')]")
	WebElement lblNoOfCopiesPrintRequestAuditTrails;

	// value no of copies
	@FindBy(xpath = "//th[contains(text(),'Department Name')]/../../following-sibling::tbody/tr/td[3]")
	WebElement valNoOfCopiesPrintRequestAuditTrails;

	// label preview
	@FindBy(xpath = "//th[contains(text(),'Preview')]")
	WebElement lblPreviewPrintRequestAuditTrails;

	// button preview
	@FindBy(id = "PreviewBtn_173")
	WebElement btnPreviewPrintRequestAuditTrails;

	// close button
	@FindBy(xpath = "(//span[@id='PreviewCloseBtn'])[1]")
	WebElement btnClosePreviewPrintRequestAuditTrails;

	@FindBy(xpath = "//div[@style='height:520px']/../div/span")
	WebElement btnPreviewClose;

	// label print range
	@FindBy(xpath = "//label[contains(text(),'Print Range')]")
	WebElement lblPrintRange;

	// value print range
	@FindBy(xpath = "//label[contains(text(),'Print Range')]/following-sibling::div")
	WebElement valPrintRange;

	// label print rquest valid upto
	@FindBy(xpath = "//label[contains(text(),'Print Request Valid Upto')]")
	WebElement lblPrintReqstValidUpto;

	// value print rquest valid upto
	@FindBy(xpath = "//label[contains(text(),'Print Request Valid Upto')]/following-sibling::div")
	WebElement valPrintReqstValidUpto;

	// lable print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]")
	WebElement lblPrintReasonPrintRequestAuditTrails;

	// value print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement valPrintReasonPrintRequestAuditTrails;

	// label events
	@FindBy(xpath = "//span[text()='Events']")
	WebElement lblEventPrintRequestAuditTrails;

	// label initiated
	@FindBy(xpath = "//span[text()='Events']/../following-sibling::table/tbody/tr/td[1]")
	WebElement lblInitiatedPrintRequestAuditTrails;

	// label system manager
	@FindBy(xpath = "//span[text()='Events']/../following-sibling::table/tbody/tr/td[2]")
	WebElement lblSystemManager;

	// label initiatedOn
	@FindBy(xpath = "//span[text()='Events']/../following-sibling::table/tbody/tr/td[3]")
	WebElement lblInitiatedOnPrintRequestAuditTrails;

	// label initiatedOn
	@FindBy(xpath = "//span[text()='Events']/../following-sibling::table/tbody/tr/td[4]")
	WebElement lblInitiatedSuggPrintRequestAuditTrails;

	// label approval status
	@FindBy(xpath = "//span[text()='No. of Approvals Required:']")
	WebElement lblapprovalStatus1;

	// label approval status
	@FindBy(xpath = "//span[text()='No. of Approvals Completed:']")
	WebElement lblapprovalStatus2;

	// back button
	@FindBy(xpath = "//i[@class='ft-arrow-left ft-arrow-left-bkarrow']")
	WebElement btnBackPrintRequestAuditTrails;
	// -------------------------------------------------------------------------------------------------------------
	// label initaiated by
	@FindBy(xpath = "//th[text()='Initiated By']")
	WebElement lblInitiatedByPub;

	// value initaiated by
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[4]")
	WebElement valInitiatedByPub;

	// label initaiated On
	@FindBy(xpath = "//th[text()='Initiated On']")
	WebElement lblInitiatedOnPub2;

	// value initaiated by
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[5]")
	WebElement valInitiatedOnPub;

	// label print log
	@FindBy(xpath = "//th[text()='Print Log']")
	WebElement lblPrintLogPub;

	// value print log
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[6]/a")
	WebElement valPrintLogPub;

	// print log close button
	@FindBy(id = "PrintLogList_CloseBtn")
	WebElement btnClosePrintLog;

	// label report log
	@FindBy(xpath = "//th[text()='Reprint Log']")
	WebElement lblreportLogpub;

	// value report log
	@FindBy(xpath = "//th[text()='Unique Code']/../../following-sibling::tbody/tr/td[7]/a")
	WebElement valReportLogPub;

	// button preview
	@FindBy(id = "PreviewBtn")
	WebElement btnPreview;

	// back button at audit trails inside
	@FindBy(xpath = "//a[@class='back-button audit-back-button']")
	WebElement btnBackInside;

	// label previous version effective date
	@FindBy(xpath = "//label[text()='Previous Version Effective Date']")
	WebElement lblPreviousVersionEffectiveDate;

	// value previous version effective date
	@FindBy(xpath = "//label[text()='Previous Version Effective Date']/../div/label")
	WebElement valPreviousVersionEffectiveDate;

	// label previous version review date
	@FindBy(xpath = "//label[text()='Previous Version Review Date']")
	WebElement lblpreviousVersionReviewDate;

	// value previous version review date
	@FindBy(xpath = "//label[text()='Previous Version Review Date']/../div/label")
	WebElement valpreviousVersionReviewDate;

	// label auto distribution
	@FindBy(xpath = "//label[@for='DocumentPublish_AutoDistributionReq']")
	WebElement lblAutoDistPub;

	// radio button yes at auto distribution
	@FindBy(xpath = "//label[@for='DocumentPublish_AutoDistributionReq']/following-sibling::div/div/div/label[text()='Yes']")
	WebElement rdo_yes_autoDistribution;

	// radio button No at auto distribution
	@FindBy(xpath = "//label[@for='DocumentPublish_AutoDistributionReq']/following-sibling::div/div/div/label[text()='No']")
	WebElement rdo_No_autoDistribution;

	// label distribution department
	@FindBy(xpath = "//label[text()='Distribution - Departments']")
	WebElement lblDistDept_Pub;

	// value Distribution - Departments
	@FindBy(xpath = "//div[@id='DocumentPublish_SelRepDomCodeDiv']/div")
	WebElement valDistDep;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::thead/tr/th[1]")
	WebElement lblDept_reinitiate;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::tbody/tr/td[1]")
	WebElement valDept_reinitiate;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::thead/tr/th[2]")
	WebElement lblNoofCopies_reinitiate;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::tbody/tr/td[2]")
	WebElement valNoofCopies_reinitiate;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::thead/tr/th[3]")
	WebElement lblAllow_reinitiate;

	@FindBy(xpath = "//div[@id='RepoDomainDiv']/descendant::tbody/tr/td[3]")
	WebElement valAllow_reinitiate;

	// add item button at distribution departments
	@FindBy(id = "btnModal_DocumentPublish_SelRepDom")
	WebElement btnAddItemDistDept;

	@FindBy(xpath = "//span[@id='DocumentPublish_SelRepDomId-error']")
	WebElement selectValerrDistDept;

	@FindBy(xpath = "//span[text()='Department List']")
	WebElement titleDeptList;

	// Search icon
	@FindBy(xpath = "//span[@id='DocumentPublish_SelRepDombtnClientSearch']")
	WebElement iconSearch;

	// Advance Search button

	@FindBy(id = "DocumentPublish_SelRepDombtnAdvSearch")
	WebElement btnDepartmentslist_advanceSearch;

	@FindBy(xpath = "//span[@id='DocumentPublish_SelRepDom_CloseBtn']")
	WebElement btn_Close_Department_List;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox d-block']")
	WebElement txtBoxDeptGlobalsearch;

	@FindBy(xpath = "//select[@id='DocumentPublish_SelRepDom_selectDdl']/preceding-sibling::label")
	WebElement lblSearchBy_deptList;

	@FindBy(xpath = "//span[@id='select2-DocumentPublish_SelRepDom_selectDdl-container']")
	WebElement searchboxDD_Departments;
	// div[@class='col-sm-4']/span/span/span/span[@class='select2-selection__arrow']
	// span[@id='select2-DocumentPublish_SelRepDom_selectDdl-container']
	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Department Name')]")
	WebElement dd_DepartmentName; // drop down by Department name in department list

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]")
	WebElement dd_UniqueCode; // drop down by Unique Code in department list

	// Add button in dept list
	@FindBy(id = "DocumentPublish_SelRepDom_DisplayBtn")
	WebElement btnApplyDeptList;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/thead/child::tr/child::th[1]")
	WebElement labelUniquecode;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/tbody/child::tr/child::td[1]")
	WebElement valueUniquecode;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/thead/child::tr/child::th[2]")
	WebElement labelDepartmentName;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/tbody/child::tr/child::td[2]")
	WebElement valueDepartmentName;

	@FindBy(xpath = "(//button[text()='Add'])[1]")
	WebElement buttonaddDeptList;

	@FindBy(xpath = "//input[@id='DocumentPublish_SelRepDom_FindTxt']/../label")
	WebElement lblFind;

	@FindBy(xpath = "//input[@id='DocumentPublish_SelRepDom_FindTxt']")
	WebElement txtFind;

	@FindBy(xpath = "//input[@id='DocumentPublish_SelRepDom_RecordLimit']/../label")
	WebElement lblRecordLimit;

	@FindBy(xpath = "//input[@id='DocumentPublish_SelRepDom_RecordLimit']")
	WebElement txtRcedLimit;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/descendant::td[3]/button")
	WebElement btnAdd;

	@FindBy(xpath = "//button[@class='DocumentPublish_SelRepDomAddRemoveBtn btn btn-sm selected']")
	WebElement btnRemove;

	// selected items
	@FindBy(xpath = "//th[text()=' Selected Items']")
	WebElement lblSelectditems;

	@FindBy(xpath = "//tbody[@id='DocumentPublish_SelRepDom_tblSelectedItems']/child::tr/child::td[1]")
	WebElement valueSelectditems;

	// label clear all
	@FindBy(xpath = "//span[text()='Clear All']/..")
	WebElement lblClrAll;

	@FindBy(xpath = "//tbody[@id='DocumentPublish_SelRepDom_tblSelectedItems']/child::tr/child::td[2]")
	WebElement buttonClrAll;

	// cancel button
	@FindBy(id = "DocumentPublish_SelRepDom_cancelBtn")
	WebElement btnCancel;

	// select button
	@FindBy(id = "DocumentPublish_SelRepDom_selectBtn")
	WebElement btnselect;

	// Department name label
	@FindBy(xpath = "//th[text()='Department']")
	WebElement lblDeptName;

	// value depatment name
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td")
	WebElement valDeptName;

	// label No of Copies
	@FindBy(xpath = "//th[text()='Department']/following-sibling::th")
	WebElement lblNoOfCopies;

	// value no of copies
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[2]")
	WebElement valNoOfCopies;

	// label allow to view
	@FindBy(xpath = "//input[@id='DocumentPublish_selectall']/..")
	WebElement lblAllowToView;

	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[3]")
	WebElement valueAllowToView;

	// label print reason
	@FindBy(xpath = "//label[@for='DocumentPublish_Prtremarks']")
	WebElement lblPrintReason2;

	// textBox print reason
	@FindBy(xpath = "//div[@id='RepoDomainDiv']/following-sibling::div[@id='PrntRemarksDiv']/descendant::textarea")
	WebElement txtBoxPrintReason;

	// enter value error
	@FindBy(id = "DocumentPublish_Prtremarks-error")
	WebElement errEnterValuePublish;

	// ---------------------------------------------------------------------------------------------------------------------------------------------------
	// label approver assigned to
	@FindBy(xpath = "//label[text()='Approver-1 Assigned To ']")
	WebElement lblApproverAssignedTo;

	@FindBy(id = "DocumentPublish_ToUserToGroup_0CodeDiv")
	WebElement S_Approver;

	@FindBy(xpath = "//button[@id='btnModal_DocumentPublish_ToUserToGroup_0']")
	WebElement btnAddItemApproverReinitate;

	// select value error
	@FindBy(xpath = "//input[@value='DocumentPublish']/following-sibling::span/span[text()='Select Value']")
	WebElement errAppSelectValue;

	// approver ADD ITEM
	@FindBy(xpath = "//input[@class='tousertogrpcls input-validation-error']/../button")
	WebElement docPrepReqapproverAddItem;

	// work selection label
	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkSelection;

	// approver work Type label
	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeApprover;

	// Approver Assign to user
	@FindBy(xpath = "//label[@for='DocumentPublish_ToUserToGroup_0WorkType_A1_0']")
	WebElement rdoAssignToUserApprover;

	// Approver assign to group
	@FindBy(xpath = "//label[@for='DocumentPublish_ToUserToGroup_0WorkType_A1_1']")
	WebElement rdoAssignToGrpApprover;

	// approver add button
	@FindBy(xpath = "//button[contains(@id,'DocumentPublish_ToUserToGroup') and @class='caliber-button-primary']")
	WebElement btnAddApprover;

	@FindBy(xpath = "//span[text()='Workflow Selection']")
	WebElement lblWorkFlowSelection;

	@FindBy(xpath = "//label[text()=' Work Type ']")
	WebElement lblWorkTypeSubHeading;

	@FindBy(xpath = "//label[text()='Incharge']")
	WebElement lblInchargeSubHeading;

	@FindBy(xpath = "(//span[text()='User List'])[1]")
	WebElement lblUserListHeadingSingleUser;

	@FindBy(xpath = "//div[@id='DocumentPublish_UserList0_filterpanel']/descendant::label[text()='Search By']")
	WebElement lblSearchByWorkflowUser;

	@FindBy(xpath = "//span[@id='DocumentPublish_UserList0btnClientSearch']")
	WebElement global_searchIcon_UserList;

	@FindBy(xpath = "//div[@id='ListTab_filter']/label/input[@class='form-control caliber-textbox d-block']")
	WebElement global_SearchArea;

	@FindBy(xpath = "//span[@id='DocumentPublish_UserList0_CloseBtn']")
	WebElement btn_Close_User_list;

	@FindBy(xpath = "//button[@id='btnModal_Preparation_ToUserToGroup_0']")
	WebElement btn_Add_AssignedtoUserApproval;

	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_0WorkType_A1_0']")
	WebElement rdoBtn_AssignToUser;

	@FindBy(xpath = "//input[@id='Preparation_ToUserToGroup_0WorkType_A1_1']")
	WebElement rdoBtn_AssignToUserGroup;

	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0UserGrpDetBtn']")
	WebElement link_review_ApprovalGroup;

	@FindBy(xpath = "//button[@id='UserGroupDetcancelBtn']")
	WebElement btn_Cancel_ApprovalGroup;

	@FindBy(xpath = "//button[@id='btnModal_DocumentPublish_UserList0']")
	WebElement add_ItemSingle_User;

	@FindBy(xpath = "//span[@id='DocumentPublish_UserList0btnClientSearch']")
	WebElement dd_Search_BoxUserList;

	@FindBy(xpath = "//span[@id='DocumentPublish_UserList0btnAdvSearch']")
	WebElement btn_AdvanceSearchUserList;

	@FindBy(xpath = "//span[@id='select2-DocumentPublish_UserList0_selectDdl-container']")
	WebElement dropDownapproverAssignedTo;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Users Name')]")
	WebElement dd_SelectUserLIst_ByUser;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Role')]")
	WebElement dd_SelectUserLIst_ByRole;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_FindTxt']")
	WebElement txtBox_UserList;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_RecordLimit']/preceding-sibling::label")
	WebElement labelRecordLimit;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_RecordLimit']")
	WebElement textBoxRecordLimit;

	@FindBy(xpath = "//input[@id='DocumentPublish_UserList0_DisplayBtn']")
	WebElement btnApply_UserList;

	@FindBy(xpath = "//input[@class='radioCls margin-right-10 caliber-labeled-option']")
	WebElement rdo_Button_SelectUserSingle; // select by single user from users

	@FindBy(xpath = "//button[@id='DocumentPublish_UserList0_selectBtn']")
	WebElement btn_AddSelected_UserSingle; // select by single user from users add button

	@FindBy(xpath = "//button[@id='DocumentPublish_UserList0_cancelBtn']")
	WebElement btn_cancel;

	@FindBy(xpath = "//button[@id='Preparation_ToUserToGroup_0_selectBtn']")
	WebElement btn_Main_AddSelected_UserSingle;

	// Final submit
	@FindBy(xpath = "(//input[@id='PreviewBtn']/parent::div/child::input)[1]")
	WebElement finalSubmitPublish;

	@FindBy(xpath = "//button[@id='ConfirmOkBtn']")
	WebElement alertmessageok;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement groupsubmit;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationText;

	// done button in esign
//		@FindBy(xpath = LocatorsRepository.btnDonePopUp)
//		WebElement btnDonePopUpRevision;

	// close button approver
	@FindBy(xpath = "//span[text()='Workflow Selection']/../following-sibling::span")
	WebElement btnCloseApp;

	// work type label
	@FindBy(xpath = "//div[@id='modalBody_PreparationRequest_ToUserToGroup_0']/div/div/label[text()=' Work Type ']")
	WebElement lblWorkType;

	// work type Assign to user
	@FindBy(xpath = "//input[contains(@id,'DocumentPublish_ToUserToGroup_0WorkType_A1_0')]/..")
	WebElement rdoAssignToUser;

	// Add button Assign to group
	@FindBy(xpath = "//label[text()='Assign to Group']")
	WebElement btnAddAssignToGroups;

	// label Review/Approver Group
	@FindBy(xpath = "//label[text()='Review/Approver Group']")
	WebElement lblReviewOrApproverGroup;

	// label approver group name
	@FindBy(xpath = "//div[@class='form-group']/button[@class='btn btn-link']")
	WebElement approverGroupName;

	// label userList
	@FindBy(xpath = "//div[@id='usergrpdet-quickSearch']/../preceding-sibling::span/span")
	WebElement lblUserList;

	// close pop upbutton
	@FindBy(id = "UserGroupDetCloseBtn")
	WebElement btnClosePopUp;

	// label User name
	@FindBy(xpath = "//th[text()='User Name']")
	WebElement lblUserName;

	// label role
	@FindBy(xpath = "//th[text()='Role']")
	WebElement lblRole;

	// Names of approvers
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]/preceding-sibling::tr")
	WebElement name1;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]")
	WebElement name2;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[3]")
	WebElement name3;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[4]")
	WebElement name4;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[5]")
	WebElement name5;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[6]")
	WebElement name6;

	// close button
	@FindBy(id = "UserGroupDetcancelBtn")
	WebElement btnCloseuserGrp;

	// submit button
	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement btnSubmitt;

	@FindBy(xpath = "//span[@id='vcInlineCheckError']")
	WebElement errIncorrectPassword;

	// error message
	@FindBy(xpath = "//span[@id='publishListdata_0__PubBaseId-error']")
	WebElement docPublishInitiationPending1;

	@FindBy(xpath = "//span[@id='publishListdata_1__PubBaseId-error']")
	WebElement docPublishInitiationPending2;

	@FindBy(xpath = "//label[@for='DocumentPublish_Remarks']")
	WebElement lblRemarksReasonsRe_initiation;

	// ----------------------------publish initiation Audit//
	// trails---------------------------------------

	// Audit Trails Menu
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docPrepReviAuditTrails;

	// Document publish---->audit trails
	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0107")
	WebElement docPrepReqSubMenu;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Document Publish']")
	WebElement docpublishSubMenu;

	// search this page audit Trails
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtbxSearchThisPadeAT;

	// search button Audit trails
	@FindBy(id = "btnClientSearch")
	WebElement btnSearchAT;

	// Advanced search Audit trails
	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvSearchAT;

	// Total records Audit trails
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecAT;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecordPublishAuditTrails;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsgPublishAuditTrails;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountClsPublishAuditTrails;

	// records per page label Audit trails
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblRecPerPageATPublishAuditTrails;

	// records per page text box Audit trails
	@FindBy(id = "PageSize")
	WebElement txtRecPerPageAT;

	// page no label Audit trails
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblPageNoAT;

	// page no textbox Audit trails
	@FindBy(name = "PageNo")
	WebElement txtPageNoAT;

	// Search by drop down label Audit trails
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchByAT;

	// search by dropdown button Audit trails
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchByAT;

	// Top 250 Records drop down Audit trails
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddTopRecAT;

	// Document Unique Code drop down Audit trails
	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddDocUniqCodeATPublishAuditTrails;

	// Document Title drop down Audit trails
	@FindBy(xpath = "//li[text()='Doc. Title']")
	WebElement ddDocTitleATPublishAuditTrails;

	// Initiated between drop down Audit trails
	@FindBy(xpath = "//li[text()='Preparation Request Initiated Between']")
	WebElement ddInitiateBetweenATPublishAuditTrails;

	// Calender icon
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalenderPublishAuditTrails;

	// Apply button in calender
	@FindBy(xpath = "//button[text()='APPLY']")
	WebElement btnApplyCalPublishAuditTrails;

	// cancel button in calender
	@FindBy(xpath = "//button[text()='CANCEL']")
	WebElement btnCancelCalPublishAuditTrails;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCodePublishAuditTrails;// Document Unique Code

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtLikeDocTitlePublishAuditTrails;

	// Like text box Audit trails
	@FindBy(id = "SrhDescription")
	WebElement txtLikeATPublishAuditTrails;

	// apply button Audit trails
	@FindBy(id = "displayBtn")
	WebElement btnApplyATPublishAuditTrails;

	// Selecting Document Audit trails
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocAT;

	// label Document Preparation Request Audit trails
	@FindBy(id = "MainTitle")
	WebElement lblDocprepPublishAuditTrails;

	// label audit trails
	@FindBy(id = "SubTitle")
	WebElement lblAuditTrailsPublishAuditTrails;

	// popup button Audit trails
	@FindBy(className = "popup-close-button")
	WebElement btnPopupATPublishAuditTrails;

	// audit revision title Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblAuditRevATPublishAuditTrails;

	// registration value Audit trails
	@FindBy(xpath = "//span[@class='audit-revision-region-value']")
	WebElement lblRegValuePublishAuditTrails;

	// Document type label audit trails
	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement lblDocTypeATPublishAuditTrails;

	// Document type value audit trails
	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement valDocTypeATPublishAuditTrails;

	// Document Unique Code label audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code')]")
	WebElement lbldocUniqCodeATPublishAuditTrails;

	// Document Unique Code value audit trail
	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::span")
	WebElement valdocUniqCodeATPublishAuditTrails;

	// document title
	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement lblDocumentTitle;

	// document title
	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valDocumentTitle;

	// Document Version Number label audit trail
	@FindBy(xpath = "//label[contains(text(),'Version Number')]")
	WebElement lblDocVerNumATPublishAuditTrails;

	// Document Version Number value audit trail
	@FindBy(xpath = "//label[contains(text(),'Version Number')]/following-sibling::span")
	WebElement valDocVerNumATPublishAuditTrails;

	// label distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]")
	WebElement lblDistDeptPublishAuditTrails;

	// value distribution department
	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following-sibling::span")
	WebElement valDistDeptPublishAuditTrails;

	// lable Department
	@FindBy(xpath = "//th[text()='Department']")
	WebElement lblDepartmentPublishAuditTrails;

	// value Department
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td")
	WebElement valDepartmentPublishAuditTrails;

	// lable no of copies
	@FindBy(xpath = "//th[text()='Department']/following-sibling::th[1]")
	WebElement lblnoOfCopiesPublishAuditTrails;

	// value no of copies
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[2]")
	WebElement valnoOfCopiesPublishAuditTrails;

	// lable allow to view
	@FindBy(xpath = "//th[text()='Department']/following-sibling::th[2]")
	WebElement lblAllowToViewPublishAuditTrails;

	// value allow to view
	@FindBy(xpath = "//th[text()='Department']/../../following-sibling::tbody/tr/td[3]")
	WebElement valAllowToViewPublishAuditTrails;

	// label approval assigned to
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]")
	WebElement lblApprovalAssignedTPublishAuditTrails;

	// value approval assigned to
	@FindBy(xpath = "//label[contains(text(),'Approver-1 Assigned To')]/following-sibling::span")
	WebElement valApprovalAssignedToPublishAuditTrails;

	// label print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]")
	WebElement lblPrintReasonlishAuditTrails;

	// value print reason
	@FindBy(xpath = "//label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement valPrintReasonlishAuditTrails;

	// cancel button
	@FindBy(xpath = "//html/body/form/div[2]/div/div/div[1]/span")
	// span[text()='Document Publish ']/../following-sibling::div/span"
	WebElement btnCrossPublishAuditTrails;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement btnCross2;
	//
	@FindBy(id = "PreviewBtn")
	WebElement btnPreviewPublishAuditTrails;

	@FindBy(xpath = "//div[@style='height:500px']/preceding-sibling::div/span[@class='list-filter-icons popup-close-button iframe-popup-close-button']")
	WebElement btnpreviewCloseassociate;

	@FindBy(xpath = "//div[@style='height:500px']/preceding-sibling::div/span")
	WebElement btnCrossPreviewPublishAuditTrails;

	@FindBy(xpath = "//tbody/child::tr/child::td/child::a")
	WebElement mainDocHyperLink;

	@FindBy(xpath = "//table/thead/child::tr/child::th[contains(text(),'Document List')]")
	WebElement labeldocumentslist;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement chngHisyHyperLink;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[3]/td/a")
	WebElement hyperLinkAssociate;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[4]/td/a")
	WebElement chngHisyHyperLinkAssociate;

	// cancel button
	@FindBy(xpath = "//button[text()='Cancle' and @class='cancelBtn caliber-button-sm caliber-button-auto caliber-button-secondary mr-4']")
	WebElement initiatedBtwCancelButtonAudit;

	// close preview associate initiate
	@FindBy(xpath = "//div[@style='height:520px']/../div/span[@id='PreviewCloseBtn']")
	WebElement btnCrossPreviewAsspociateInitiate;

	@FindBy(xpath = "//a[@title='Back']")
	WebElement btncloseAssociateinitiation;

	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0016")
	WebElement docPublishSubMenu;

	@FindBy(className = "popup-close-button")
	WebElement btnPopupAT;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement closebuttonAuditTrails;

	// Selecting Document Audit trails
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[3]/td[1]")
	WebElement SelectAssociateDocument2;

	// ................................publish
	// APproval.............................................................................................................

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement myTasklabel;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement labelMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement labelDocumentTasks;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement clientsearchbutton;

	@FindBy(xpath = "//span[text()='Document Tasks']/parent::span")
	WebElement documentTasksDocumentListlabel;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement textboxSearchThisPage;

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement buttonClientSearch;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement textboxClientSearch;

	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement buttonAdvancedSearch;

	@FindBy(id = "PreviewBtn")
	WebElement buttonPreviewapproval;

	@FindBy(xpath = "(//label[contains(text(),'Approval-1 Assigned To')])[2]")
	WebElement labelApprovalAssignedToApp;

	@FindBy(xpath = "(//label[contains(text(),'Approval-1 Assigned To')])[2]/following-sibling::span")
	WebElement valueApprovalAssignedToApp;

	// label decision
	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement labelDecision;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_2']/.")
	WebElement radiobuttonApprove;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_3']/.")
	WebElement radiobuttonReturn;

	// Reasons/Remarks label
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement labelReasonsOrRemarks;

	// Text Box for Reasons/Remarks
	@FindBy(xpath = "//label[text()='Remarks/Reasons']/following-sibling::textarea")
	WebElement textboxResonsOrRemarks;

	// Add Hyper Link
	@FindBy(id = "btnModal_DocumentPublish_Remarks")
	WebElement linkAdd_Reinitiation;

	@FindBy(xpath = "//a[@id='btnModal_DocumentPublish_Remarks']")
	WebElement linkAdd2;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement labelStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement buttonSearchIcon;

	@FindBy(xpath = "//span[@id='DocumentPublish_RemarksbtnClientSearch']")
	WebElement buttonSearchIcon2;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement textSearchBox;
	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement approvedradiobutton;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement buttonCloseApproval;

	@FindBy(xpath = "//span[@id='DocumentPublish_Remarks_CloseBtn']")
	WebElement buttonCloseApproval2;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement labelResonsOrRemarksStandReasonsOrRemarks;

	// Approved label
	@FindBy(xpath = "//input[@data-ucode='Approved']/..")
	WebElement labelapproved;

	// Approved radio button
	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement radioApproved;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']/..")
	WebElement labelModified;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']")
	WebElement radioModified;

	// Transferred label
	@FindBy(xpath = "//input[@data-ucode='Transferred']/..")
	WebElement labelTransferred;

	// Transferred radio button
	@FindBy(xpath = "//input[@data-ucode='Transferred']")
	WebElement radioTransferred;

	// (As per client requirement & should be approved) label
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']/..")
	WebElement labelClientReqiAndApprove;

	// (As per client requirement & should be approved) radio button
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']")
	WebElement radioClientReqiAndApprove;

	// (Some changes are required & should be returned) label
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']/..")
	WebElement labelChangesAndReturn;

	// (Some changes are required & should be returned) radio button
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']")
	WebElement radioChangesAndReturn;

	// Init label
	@FindBy(xpath = "//input[@data-ucode='Init']/..")
	WebElement labelInit;

	// Init label radio button
	@FindBy(xpath = "//input[@data-ucode='Init']")
	WebElement radioInit;

	// Done label
	@FindBy(xpath = "//input[@data-ucode='Done ']/..")
	WebElement labelDone;

	// Done label radio button
	@FindBy(xpath = "//input[@data-ucode='Done ']")
	WebElement radioDone;

	// Initiate label
	@FindBy(xpath = "//input[@data-ucode='Initiate']/..")
	WebElement labllInitiate;

	// Initiate label radio button
	@FindBy(xpath = "//input[@data-ucode='Initiate']")
	WebElement radioInitiate;

	// label inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']/..")
	WebElement labelinactvated;

	// label inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']")
	WebElement radioinactvated;

	// Remarks cancel button
	@FindBy(id = "Remarks_cancelBtn")
	WebElement buttonRemarksCancel;

	@FindBy(xpath = "//button[@id='DocumentPublish_Remarks_cancelBtn']")
	WebElement buttonRemarksCancel2;

	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement buttonAddRemarks;

	@FindBy(xpath = "//button[@id='DocumentPublish_Remarks_selectBtn']")
	WebElement buttonAddRemarks2;

	// final submit button
	@FindBy(xpath = "//span[@class='field-validation-valid float-left']/following-sibling::button")
	WebElement finalSubmitApproval;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDonePopUpApproval;

	// search by label
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;

	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement advancesearchbutton;

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Doc. Unique Code']")
	WebElement ddAppDocumentUniqCode;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Doc. Title']")
	WebElement documentTitlelabel;

	@FindBy(id = "SrhDescription")
	WebElement documentTitletextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Initiated Between']")
	WebElement initiatedbetweenlabel;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropdowndAppTopRecords;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement textboxuniqCode;// Document Unique Code

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement buttonApplyApp;

	@FindBy(id = "btnTtlRcrds")
	WebElement buttonTotalRecord;

	@FindBy(className = "toast-message")
	WebElement totalRecordCountMessage;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement buttonRecordsCountClose;

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement textboxRecordPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement textboxPageNo;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement buttonSubmitt;
	@FindBy(xpath = "//div[@class = 'modal-footer']/button[@id = 'ConfirmOkBtn']")
	WebElement continueButton;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	// done button in esign
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDonePopUpRevision;

	@FindBy(xpath = "//th[contains(text(),'Unique Code')]")
	WebElement labelUniqCode;

	@FindBy(xpath = "//th[contains(text(),'Version Number')]")
	WebElement labelVersionNumber;

	@FindBy(xpath = "//th[contains(text(),'Document Title')]")
	WebElement labelDocumentTitle2;

	@FindBy(xpath = "//th[contains(text(),'Version Type')]")
	WebElement labelVersionType;

	@FindBy(xpath = "//th[contains(text(),'Complete Audit Trails')]")
	WebElement labelCompltAuditTrails;

	@FindBy(id = "cfnMsg_Message")
	WebElement labelconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = "//th[contains(text(),'Complete Audit Trails')]/following-sibling::th")
	WebElement labelSelectall;

	@FindBy(xpath = "//th[contains(text(),'Target Date')]")
	WebElement labelTargetDate;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingRevision;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextRevision;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDone;
//---------------------Publish re-initiation-----------------

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[1]")
	WebElement lblFinalStatusRe_initiate1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]")
	WebElement lblInitiatedRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[1]")
	WebElement lblinitiatorRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[2]")
	WebElement lblDate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::span")
	WebElement lblRemarks_ReasonsRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[3]")
	WebElement lblProgressReport1;

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']")
	WebElement lblReturned_auditTrails; // ruturned Label

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::p[1]")
	WebElement returned_By;// returned By skumar4

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::p[2]")
	WebElement returned_Date;

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::span")
	WebElement lblReturnedRemarks;

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::p[3]")
	WebElement returnedRemarks;

	// Reasons/Remarks label
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement lblReasonsOrRemarks;

	// Text Box for Reasons/Remarks
	@FindBy(id = "Preparation_Remarks")
	WebElement txtResonsOrRemarks;

	// Add Hyper Link
	@FindBy(id = "btnModal_Remarks")
	WebElement linkAdd;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement lblStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement btnSearchIcon;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBox;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnClose;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement lblResonsOrRemarksStandReasonsOrRemarks;

	@FindBy(xpath = "//div[@id='modalBody_Remarks']/descendant::td[1]/child::input[1]")
	WebElement firstRadioButton;

	// label modify
	@FindBy(xpath = "//input[@data-ucode='modify']/..")
	WebElement lblmodify;

	// modify radio button
	@FindBy(xpath = "//input[@data-ucode='modify']")
	WebElement rdoModify;

	// initiated label
	@FindBy(xpath = "//input[@data-ucode='Initiated']/..")
	WebElement lblInitiatedAdd;

	// initiated radiobutton
	@FindBy(xpath = "//input[@data-ucode='Initiated']")
	WebElement rdoInitiated;

	// Returned label
	@FindBy(xpath = "//input[@data-ucode='Returned']/..")
	WebElement lblReturned;

	// Returned radiobutton
	@FindBy(xpath = "//input[@data-ucode='Returned']")
	WebElement rdoReturned;

	// Re initiated label
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
	WebElement rdoReIntiated;
	//recordSelection
	@FindBy(name = "recordSelection")
	WebElement rdoReIntiatedAdcr;
	// Re initiated radio button
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']/..")
	WebElement lblReIntiated;

	// Approved label
	@FindBy(xpath = "//input[@data-ucode='Approved']/..")
	WebElement lblapproved;

	// Approved radio button
	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement rdoApproved;

	// Dropped label
	@FindBy(xpath = "//input[@data-ucode='Dropped']/..")
	WebElement lblDropped;

	// Dropped radio button
	@FindBy(xpath = "//input[@data-ucode='Dropped']")
	WebElement rdoDropped;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']/..")
	WebElement lblModified;

	// Modified label
	@FindBy(xpath = "//input[@data-ucode='Modified']")
	WebElement rdoModified;

	// Transferred label
	@FindBy(xpath = "//input[@data-ucode='Transferred']/..")
	WebElement lblTransferred;

	// Transferred radio button
	@FindBy(xpath = "//input[@data-ucode='Transferred']")
	WebElement rdoTransferred;

	// (As per client requirement & should be approved) label
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']/..")
	WebElement lblClientReqiAndApprove;

	// (As per client requirement & should be approved) radio button
	@FindBy(xpath = "//input[@data-ucode='As per client requirement  & should be approved']")
	WebElement rdoClientReqiAndApprove;

	// (Some changes are required & should be returned) label
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']/..")
	WebElement lblChangesAndReturn;

	// (Some changes are required & should be returned) radio button
	@FindBy(xpath = "//input[@data-ucode='Some changes are required & should be returned']")
	WebElement rdoChangesAndReturn;

	// Init label
	@FindBy(xpath = "//input[@data-ucode='Init']/..")
	WebElement lblInit;

	// Init label radio button
	@FindBy(xpath = "//input[@data-ucode='Init']")
	WebElement rdoInit;

	// Done label
	@FindBy(xpath = "//input[@data-ucode='Done ']/..")
	WebElement lblDone;

	// Done label radio button
	@FindBy(xpath = "//input[@data-ucode='Done ']")
	WebElement rdoDone;

	// Initiate label
	@FindBy(xpath = "//input[@data-ucode='Initiate']/..")
	WebElement lblInitiate;

	// Initiate label radio button
	@FindBy(xpath = "//input[@data-ucode='Initiate']")
	WebElement rdoInitiate;

	// inactivated label
	@FindBy(xpath = "//input[@data-ucode='Inactivated']/..")
	WebElement lblInactivated;

	// inactivated radio button
	@FindBy(xpath = "//input[@data-ucode='Inactivated']")
	WebElement rdoInactivated;

	// plant label
	@FindBy(xpath = "//input[@data-ucode='plant-1']/..")
	WebElement lblPlant;

	// plant radio button
	@FindBy(xpath = "//input[@data-ucode='plant-1']")
	WebElement rdoPlant;

	public void ADCR_PublishInitiation(HashMap<String, String> testData, String RevisionandCorrection) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");

		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

		click2(myTasklabel, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(labelDocumentTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Doc. Unique Code option");

		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document publish under documents list screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document publish under documents list screen is displayed.",
				"Doc. Unique Code");

		click4(assdocselection,
				"<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> Document Publish Registration Initiation screen is displayed.",
				"Associate Document Unique Code");
//		

		scrollToViewElement(valDocTitlePublish);

		scrollToViewElement(txtBoxEffectiveFromPublish);
		if (RevisionandCorrection.equals(Constants.REVISION_FLOW)) {

		click2(iconCalEffectiveFromPublish, "Click on effective  from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(btnYesterday, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(iconCalEffectiveFromPublish, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(btnToday, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");

		scrollToViewElement(txtBoxReviewBfrPublish);

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");

		click2(btnYesterday2, "Click on Yesterday button.", "Yesterday button should be clicked.", "Yesterday button.",
				"Yesterday button");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");

		click2(btnToday2, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Today button.");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextMonth, "Click on NextMonth button.",
				"<div><b>*</b> NextMonth button should be clicked.</div><div>* Date should be selected.",
				"NextMonth button.</div><div>* Date is selected.", "Next Month button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		scrollToViewElement(iconCalReviewbeforePublish);

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked, date should be selected and calender should be closed.",
				"Nextday date.", "Nextday date");
		}

		click4(btnPreviewPublishAuditTrails, "</div><div><b>*</b> Document Preview should be displayed.",
				"</div><div><b>*</b> Document Preview is displayed.", "Runtime Preview button");
//		switchToWindowTwo();
//		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.mediumWait();

		click4(mainDocHyperLink, "</div><div><b>*</b> Document Preview should be displayed.</div>",
				"<div><b>*</b> Document Preview should be displayed.</div>", "Document hyperlink");
		click2(mainDocHyperLink, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click2(btnPreviewClose, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Re-Initiation screen should be displayed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Re-Initiation screen is displayed.</div>",
				"Preview close icon");
		switchToBodyFrame(driver);
		click4(linkHyperDocCompleteAuditTrails,
				"<div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
				"<div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
				"Document Complete Audit Trails hyperlink");
		WebElement ele3 = driver.findElement(By.xpath("//a[@title='Back']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", ele3);
		TimeUtil.shortWait();
		click2(ele3, "Click on Back arrow button.",
				"<div><b>*</b> Back arrow button should be clicked.</div><div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Back arrow button.</div> <div><b>*</b> Document Publish Registration Initiation screen is displayed.",
				"Back arrow button");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btnPreview, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked."
						+ "<div><b>*</b> Document Preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document Preview is displayed.", "Preview button");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.mediumWait();
		click2(mainDocHyperLink, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click2(btnPreviewClose, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
				"Preview close icon");
		switchToBodyFrame(driver);
		TimeUtil.longwait();
		scrollToViewElement(finalSubmitPublish);
		click4(finalSubmitPublish, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"<div><b>*</b> e-sign pop-up should be displayed if configured.</div>", "submit button");

		if (alertmessageok.isDisplayed()) {
			click4(alertmessageok, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
					"<div><b>*</b> e-sign pop-up is displayed.</div>", "Ok button");

			TimeUtil.mediumWait();

			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"<div><b>*</b> 'Document Publish Under Publish Documents List' screen should be displayed.",
					"<div><b>*</b> 'Document Publish Under Publish Documents List' screen is displayed.");

		}

		else {
			TimeUtil.mediumWait();
			TimeUtil.shortWait();

			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"<div><b>*</b> 'Document Publish Under Publish Documents List' screen should be displayed.",
					"<div><b>*</b> 'Document Publish Under Publish Documents List' screen is displayed.");
		}

		TimeUtil.mediumWait();

		click2(groupsubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");

		TimeUtil.shortWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> 'Document Publish Under Publish Documents List' screen should be displayed.",
				"<div><b>*</b> 'Document Publish Under Publish Documents List' screen is displayed.");

	}

	public void ADCR_Publish_ReInitiation(String RevisionandCorrection) {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");

		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

		click2(myTasklabel, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(labelDocumentTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Doc. Unique Code option");

		
	//	String UniqueCode = "SOP_Doc61293-000";
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
//		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", UniqueCode,
//		"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
//		"Unique Code", "Doc. Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document publish under documents list screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document publish under documents list screen is displayed.",
				"Doc. Unique Code");
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document publish Registration Re-Initiation screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document publish Registration Re-Initiation screen is displayed.",
				"Doc. Unique Code");
		TimeUtil.longwait();
		
		scrollToViewElement(iconCalEffectiveFromPublish);
		if (RevisionandCorrection.equals(Constants.RevisionFlow)) {
		click2(iconCalEffectiveFromPublish, "Click on effective  from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(btnYesterday, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

		click2(iconCalEffectiveFromPublish, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");

		click2(btnToday, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");

		scrollToViewElement(txtBoxReviewBfrPublish);

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");

		click2(btnYesterday2, "Click on Yesterday button.", "Yesterday button should be clicked.", "Yesterday button.",
				"Yesterday button");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");

		click2(btnToday2, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Today button.");

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextMonth, "Click on NextMonth button.",
				"<div><b>*</b> NextMonth button should be clicked.</div><div>* Date should be selected.",
				"NextMonth button.</div><div>* Date is selected.", "Next Month button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		scrollToViewElement(iconCalReviewbeforePublish);

		click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
				"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
				"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked, date should be selected and calender should be closed.",
				"Nextday date.", "Nextday date");
		}
		TimeUtil.mediumWait();

		scrollToViewElement(linkAdd_Reinitiation);

		click2(linkAdd_Reinitiation, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");

		try {
			if (txtSearchBox.isDisplayed()) {
				sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
						CommonStrings.reinitiation.getValue(),

						"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

						"Remarks/Reasons", "Remarks/Reasons");
			} else {
				click2(buttonSearchIcon2, "Click on Search This Page icon.",

						CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
						"Search This Page icon");
				sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
						CommonStrings.reinitiation.getValue(),

						"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

						"Remarks/Reasons", "Remarks/Reasons");
			}
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		TimeUtil.shortWait();

		click2(rdoReIntiatedAdcr, "Click on Re-Initiated Radio button.",
				"<div><b>*</b> Re-Initiated Radio button should be clicked.</div>"
						+ "<div><b>*</b> Add button should be enabled.",
				"Re-Initiated Radio button.</div>" + "<div><b>*</b> Add button is enabled.",
				"Re-Initiated Radio button");
		TimeUtil.shortWait();

		click2(buttonAddRemarks2, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
				+ "<div><b>*</b> Document Preparation Registration Re-initiation screen should be displayed.</div>"
				+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Document Preparation Registration Re-initiation screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");
		TimeUtil.longwait();
		click4(btnPreviewPublishAuditTrails, "</div><div><b>*</b> Document Preview should be displayed.",
				"</div><div><b>*</b> Document Preview is displayed.", "Runtime Preview button");
//		switchToWindowTwo();
//		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.mediumWait();

		click4(mainDocHyperLink, "</div><div><b>*</b> Document Preview should be displayed.</div>",
				"<div><b>*</b> Document Preview should be displayed.</div>", "Document hyperlink");
		click2(mainDocHyperLink, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click2(btnPreviewClose, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Re-Initiation screen should be displayed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Re-Initiation screen is displayed.</div>",
				"Preview close icon");
		switchToBodyFrame(driver);
		click4(finalSubmitPublish, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"<div><b>*</b> e-sign pop-up should be displayed if configured.</div>", "submit button");

		if (alertmessageok.isDisplayed()) {
			click4(alertmessageok, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
					"<div><b>*</b> e-sign pop-up is displayed.</div>", "Ok button");

			TimeUtil.mediumWait();

			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"<div><b>*</b> 'Document Publish Under Publish Documents List' screen should be displayed.",
					"<div><b>*</b> 'Document Publish Under Publish Documents List' screen is displayed.");

		}

		else {
			TimeUtil.mediumWait();
			TimeUtil.shortWait();

			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"<div><b>*</b> 'Document Publish Under Publish Documents List' screen should be displayed.",
					"<div><b>*</b> 'Document Publish Under Publish Documents List' screen is displayed.");
		}

		TimeUtil.mediumWait();
		TimeUtil.mediumWait();

		click2(groupsubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");

		TimeUtil.shortWait();

		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> 'Document Publish Under Publish Documents List' screen should be displayed.",
				"<div><b>*</b> 'Document Publish Under Publish Documents List' screen is displayed.");
	}

	public void ADCR_AssociateDoc_PublishApproval(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");

		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

		click2(myTasklabel, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();

		click2(labelDocumentTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");

		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
				"Doc. Unique Code");

		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.", uniqueCode,
				"Unique Code should be entered into 'Uniquecode' textbox and it should be displayed in a textbox.",
				"Doc. Unique Code.", "Doc. Unique Code Textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(selectingDocument, "Click on 'Doc. Unique Code value.",
				"<div><b>*</b> Doc. Unique Code value should be clicked.</div><div><b>*</b> Document publish under Approval Documents list screen should be displayed.</div>",
				"Doc. Unique Code value.</div><div><b>*</b> Document publish under Approval Documents list screen is displayed.</div>",
				"Doc. Unique Code value.");
		TimeUtil.mediumWait();
		String methodName = TestEngine.getTestMethodName();
		// .toLowerCase();
		System.out.println(methodName);
		// Fetch the appropriate data based on the method name
		String actionData = "";
		String confirmationMessage_Ac = "";
		String confirmationMessage_Ar = "";
		if (Pattern.compile("Return").matcher(methodName).find()
//				&& Pattern.compile("reviewer1|reviewer2|approver$").matcher(methodName).find()
		) {
			actionData = CommonStrings.RETURN_ACTION_LBL.getValue();
			click4(radiobuttonReturn, "", "", "Return Radio button");
			confirmationMessage_Ac = "<div><b>*</b> Document Publish Registration Returned for Re-Initiation "
					+ "Unique Code:{Unique Code} should be displayed as confirmation message";
			confirmationMessage_Ar = "<div><b>*</b> Document PrPublisheparation Registration Returned for Re-Initiation "
					+ "Unique Code:{Unique Code} is displayed as confirmation message";
		} else if (Pattern.compile("Approve").matcher(methodName).find()
//				&& Pattern.compile("reviewer1|reviewer2|").matcher(methodName).find()
		) {
			actionData = CommonStrings.approvedSugg.getValue();
			click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
					CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
			confirmationMessage_Ac = "<div><b>*</b> Document Publish Registration Approved "
					+ "Unique Code:{Unique Code} should be displayed as confirmation message";
			confirmationMessage_Ar = "<div><b>*</b> Document Publish Registration Approved "
					+ "Unique Code:{Unique Code} is displayed as confirmation message";
		}
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		if (txtSearchBox.isDisplayed()) {
			TimeUtil.mediumWait();
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.", actionData,

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			TimeUtil.mediumWait();
			click2(buttonSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.", actionData,

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}

		TimeUtil.mediumWait();
		click4(firstRadioButton, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				actionData + " Radio button");
		TimeUtil.shortWait();
		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>",
				"Add button");

		click2(buttonSubmitt, "Click Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit Button");

		Matcher roleMatcher = Pattern.compile("reviewer1$|reviewer2$|approver$").matcher(methodName);
		String role = "";
		if (roleMatcher.find()) {
			role = roleMatcher.group();
		}

		// Determine the password and confirmation message based on the role
		String password = "";

		switch (role) {
		case "reviewer1":
			password = ConfigsReader.getPropValue("Reviewer1PWD");

			break;
		case "reviewer2":
			password = ConfigsReader.getPropValue("Reviewer2PWD");
			break;
		case "approver":
			password = ConfigsReader.getPropValue("ApproverPWD");
			break;
		default:
			// Handle the case where no role is matched, if necessary
			break;
		}
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		E_sign.e_Sign(password, confirmationMessage_Ac, confirmationMessage_Ar);
		saveUniqueCode(driver, confirmationText);
		TimeUtil.mediumWait();
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",

				"Done button");

	}

	public void Document_Publish_AuditTrails() throws Throwable {

		// AuditTrails

		highLightEle(driver, docsiQIcon, "docsiQIcon.", test);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.",
				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",
				"Document Manager Menu");
		click2(docPrepReviAuditTrails, "Click on Audit Trails Menu.",
				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request Menu should be displayed.",
				"Audit Trails menu" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request Menu is displayed.",
				"Audit Trails Menu");
		click2(docPublishSubMenu, "Click on Document Publish menu under Audit Trails menu.",
				"<div><b>*</b> Document Publish menu should be clicked.</div> "
						+ "<div><b>*</b> Document Publish Audit Trails screen should be displayed.</div>",
				"Document Publish menu." + "<div><b>*</b> Document Publish Audit Trails screen is displayed.</div>",
				"Document Preparation Request menu");
		switchToBodyFrame(driver);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Doc. Unique Code option");
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(selectingDocument, "Click on 'Doc. Unique Code.",
				"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document publish under documents list screen should be displayed.",
				"Doc. Unique Code.</div><div><b>*</b> Document publish under documents list screen is displayed.",
				"Doc. Unique Code");

		click2(SelectAssociateDocument2, "Click on Unique Code.",
				"<div><b>*</b> Unique code of the document should be clicked.</div>"
						+ "<div><b>*</b> Document Publish-Audit Trails screen should be displayed along with all the details.</div>",
				"Unique Code of the document."
						+ "<div><b>*</b> Document Publish-Audit Trails screen is displayed along with all the details.</div>",
				"Unique Code");
		driver.switchTo().frame(0);
		scrollToViewElement(btnPreview);
		click2(btnPreview, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked."
						+ "<div><b>*</b> Document Preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document Preview is displayed.", "Preview button");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.mediumWait();
		click2(mainDocHyperLink, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		click2(btnPopupAT, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked.</div>"
				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Audit Trails screen.</div>",
				"Close icon."
						+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
				"Close icon");
		driver.switchTo().frame(0);
		scrollToViewElement(closebuttonAuditTrails);
		click2(closebuttonAuditTrails, "Click on Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Document Termination Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Document Termination Audit Trails screen is displayed.</div>",
				"Close(X) icon");
	}

}
