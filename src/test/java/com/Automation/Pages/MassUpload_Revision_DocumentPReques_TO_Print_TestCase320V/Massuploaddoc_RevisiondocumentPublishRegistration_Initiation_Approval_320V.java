package com.Automation.Pages.MassUpload_Revision_DocumentPReques_TO_Print_TestCase320V;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Massuploaddoc_RevisiondocumentPublishRegistration_Initiation_Approval_320V extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	JavascriptExecutor jse1 = (JavascriptExecutor) driver;
	ESign esign = PageFactory.initElements(driver, ESign.class);
	String SkipThisFieldText = "null";
	WebElement Ele;
	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[1]")
	WebElement slectingSecondDoc;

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

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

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
	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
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
//				@FindBy(xpath = "(//div[@class='calendar-table'])[3]/table/thead/following-sibling::tbody/descendant::td[@class='today available']/following-sibling::td[1]")
//				WebElement nextDaydateReviewBfrPublish;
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

	@FindBy(xpath = "//input[@class='form-control caliber-textbox' and @placeholder='Search This Page']")
	WebElement txtBoxDeptGlobalsearch_320;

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

	// label clear all
	@FindBy(xpath = "//span[text()='Clear All']/..")
	WebElement lblClrAll;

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

	@FindBy(xpath = "//textarea[@id='DocumentPublish_Prtremarks']")
	WebElement txtBoxPrintReason320;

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
	@FindBy(xpath = "//input[@id='DocumentPublish_ToUserToGroup_0WorkType_A1_1']/following-sibling::label")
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
	@FindBy(id = "btnConfirm")
	WebElement finalSubmitPublish;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement groupsubmit;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeading;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTex;

	// done button in esign
	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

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
	@FindBy(xpath = "//button[@id='DocumentPublish_ToUserToGroup_0UserGrpDetBtn']")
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

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement mainDocHyperLink;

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

	// ------------------------approval----------------------
	@FindBy(id = "PreviewBtn")
	WebElement btnPreviewapproval;

	@FindBy(xpath = "(//label[contains(text(),'Approval-1 Assigned To')])[2]")
	WebElement lblApprovalAssignedToApp;

	@FindBy(xpath = "(//label[contains(text(),'Approval-1 Assigned To')])[2]/following-sibling::span")
	WebElement valApprovalAssignedToApp;

	// label decision
	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement lblDecision;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement rdoApprove;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_3']/..")
	WebElement rdoReturn;

	// Drop Radio Button
	@FindBy(xpath = "//label[text()='Drop']")
	WebElement rdoDrop;

	// Reasons/Remarks label
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement lblReasonsOrRemarks;

	// Text Box for Reasons/Remarks
	@FindBy(id = "Remarks")
	WebElement txtResonsOrRemarks;

	// Add Hyper Link
	@FindBy(id = "btnModal_Remarks")
	WebElement linkAdd;

	@FindBy(xpath = "//a[@id='btnModal_DocumentPublish_Remarks']")
	WebElement linkAdd2;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement lblStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement btnSearchIcon;

	@FindBy(xpath = "//span[@id='DocumentPublish_RemarksbtnClientSearch']")
	WebElement btnSearchIcon2;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBox;

	@FindBy(xpath = "//td[text()='No Data Available in Table']")
	WebElement nodataErrReturnscreen;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnCloseApproval;

	@FindBy(xpath = "//span[@id='DocumentPublish_Remarks_CloseBtn']")
	WebElement btnCloseApproval2;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement lblResonsOrRemarksStandReasonsOrRemarks;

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
	WebElement lblReturned2;

	// Returned radiobutton
	@FindBy(xpath = "//input[@data-ucode='Returned']")
	WebElement rdoReturned;

	// Re initiated label
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']/..")
	WebElement lblReIntiated;

	// Re initiated radio button
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
	WebElement rdoReIntiated;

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

	// label inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']/..")
	WebElement lblinactvated;

	// label inactive
	@FindBy(xpath = "//input[@data-ucode='Inactivated']")
	WebElement rdoinactvated;

	// Remarks cancel button
	@FindBy(id = "Remarks_cancelBtn")
	WebElement btnRemarksCancel;

	@FindBy(xpath = "//button[@id='DocumentPublish_Remarks_cancelBtn']")
	WebElement btnRemarksCancel2;

	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement btnAddRemarks;

	@FindBy(xpath = "//textarea[@id='Remarks']")
	WebElement textboxResonsOrRemarks;

	@FindBy(xpath = "//button[@id='DocumentPublish_Remarks_selectBtn']")
	WebElement btnAddRemarks2;

	// final submit button
	@FindBy(xpath = "//span[@class='field-validation-valid float-left']/following-sibling::button")
	WebElement finalSubmitApproval;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpApproval;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;
	// --------------------------------Return---------------------------------

	@FindBy(xpath = "//div[@class='approve-status']/span[1]/span[1]")
	WebElement ApprovalRequiredValue;

	@FindBy(xpath = "//div[@class='approve-status']/span[2]/span[1]")
	WebElement ApprovalCompletedValue;
	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[1]")
	WebElement lblApproveStatus1;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[1]/following-sibling::span")
	WebElement lblApproveStatus2;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[2]")
	WebElement lblApproveStatus3;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[2]/following-sibling::span")
	WebElement lblApproveStatus4;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[3]")
	WebElement lblApproveStatus5;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[text()='No. of Approvals Required:'])[3]/following-sibling::span")
	WebElement lblApproveStatus6;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[1]")
	WebElement lblFinalStatusRe_initiate1;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[2]")
	WebElement lblFinalStatusRe_initiate2;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[3]")
	WebElement lblFinalStatusRe_initiate3;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[1]")
	WebElement lblEventsRe_initiate;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[2]")
	WebElement lblEventsRe_initiate2;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[3]")
	WebElement lblEventsRe_initiate3;
	// -----------------------------------initiated------------------------------------
	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]")
	WebElement lblInitiatedRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]")
	WebElement lblInitiatedRe_initiate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]")
	WebElement lblInitiatedRe_initiate3;

	// ----------------------------------initiator---------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[1]")
	WebElement lblinitiatorRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[1]")
	WebElement lblinitiatorRe_initiate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[1]")
	WebElement lblinitiatorRe_initiate3;
	// -------------------------------Date and
	// Time-----------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[2]")
	WebElement lblDate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[2]")
	WebElement lblDate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[2]")
	WebElement lblDate3;
	// -----------------------------lbl remarks
	// reasons-------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::span")
	WebElement lblRemarks_ReasonsRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::span")
	WebElement lblRemarks_ReasonsRe_initiate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::span")
	WebElement lblRemarks_ReasonsRe_initiate3;
	// ----------------------------------progress report--------------------------
	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[3]")
	WebElement lblProgressReport1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[3]")
	WebElement lblProgressReport2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[3]")
	WebElement lblProgressReport3;

	// ------------------------------------------------------------------------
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

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]")
	WebElement lblApproved_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[1]")
	WebElement lblApproved_By2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[2]")
	WebElement lblTime_approved2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::span")
	WebElement lblRemarks_Approved2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[3]")
	WebElement lblsugg_approved2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]")
	WebElement lblApproved_3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[1]")
	WebElement lblApproved_By3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[2]")
	WebElement lblTime_approved3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::span")
	WebElement lblRemarks_Approved3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[3]")
	WebElement lblsugg_approved3;
	// -------------------------re
	// initiated----------------------------------------------

	@FindBy(xpath = "//p[@class='status-message' and text()='Re-Initiation']")
	WebElement lblReinitiated;

	@FindBy(xpath = "//p[@class='status-message' and text()='Re-Initiation']/following-sibling::p[1]")
	WebElement lblRe_initiatedBy;

	@FindBy(xpath = "//p[@class='status-message' and text()='Re-Initiation']/following-sibling::p[2]")
	WebElement lblRe_initiatedOn;

	@FindBy(xpath = "//p[@class='status-message' and text()='Re-Initiation']/following-sibling::span")
	WebElement lblRemarksRe_initiated;

	@FindBy(xpath = "//p[@class='status-message' and text()='Re-Initiation']/following-sibling::p[3]")
	WebElement lblRe_initiatedSugg;

	@FindBy(xpath = "//span[@id='Remarks-error']")
	WebElement errEnterValue;

	@FindBy(xpath = "//td[@class='dataTables_empty']")
	WebElement errNoDataAvailable;

	@FindBy(xpath = "//i[@class='total-records']/parent::span")
	WebElement btnTotalRecordCount;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement btnCloseTotalRecordCount;

	@FindBy(xpath = "//div[contains(text(),'Total Records Count')]")
	WebElement btnTotalRecordCountMsg;

	@FindBy(xpath = LocatorsRepository.errValuForRecordsPerPage)
	WebElement errValueforRecPerPages;

	@FindBy(xpath = LocatorsRepository.errValueForPageNo)
	WebElement errValueForPageNo;

	// -- Dept elements

	@FindBy(xpath = "//span[@class='popup-value-item-close DocumentPublish_SelRepDomremove-multipopup']")
	WebElement btnClose_PresentDept;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span[@id='DocumentPublish_SelRepDombtnClientSearch']")
	WebElement btnGlobalSearchIcon;

	@FindBy(xpath = "//label[contains(text(),'Distribution - Departments')]/following::button[@class='btn btn-popup'][1]")
	WebElement btnAddDistributionDepartments;

	@FindBy(xpath = "//label[text()='Find']/following::input[@id='DocumentPublish_SelRepDom_FindTxt']")
	WebElement txtBoxDepartment;

	@FindBy(xpath = "//input[@id='DocumentPublish_SelRepDom_DisplayBtn']")
	WebElement btnaApplyDepartmentList;

	@FindBy(xpath = "//table[@id='multipopupfilter2']/tbody/tr/td[3]/button")
	WebElement btnDepartmentAddRow;

	@FindBy(xpath = "//button[@id='DocumentPublish_SelRepDom_selectBtn' and @class='caliber-button-primary']")
	WebElement btnMainDepartmentAdd;

	@FindBy(xpath = "//textarea[@id='DocumentPublish_Prtremarks']")
	WebElement txtArea_PublishPrintReason_Remarks_Area;

	@FindBy(xpath = "//input[@id='PreviewBtn']")
	WebElement btnPreview_DocPublish;

	@FindBy(xpath = "//div[@style='height:520px']/../div/span") // apply this close btn everywhere not easily get xpath
	WebElement btnClosePreview;

	// Elements for hyperlink complete Audit Trails-- view

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[6]/a")
	WebElement hyperLink_viewMainPublish_Doc;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[6]/a")
	WebElement hyperLink_ViewReffPublish_Doc;

	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a") // 1
	WebElement linkFormat;

	@FindBy(xpath = "//span[@id='FormatPreviewCloseBtn']") // 2
	WebElement btnFormatPreviewClose; // close btn

	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a") // 3
	WebElement link_ExternalDocument;

	@FindBy(id = "PreviewBtn") // 4
	WebElement btnPreviewAt_ApprovalStage;// preview At Approval level inside the view audit trail

	@FindBy(xpath = "//div[@style='height:500px']/../div/span") // 4
	WebElement btn_CloseAt_Preview_AuditTrails;// preview At Approval level inside the view audit trail

	@FindBy(xpath = "//div[@style='height:500px']/preceding::div/child::span[@class='list-filter-icons popup-close-button iframe-popup-close-button']") // 4
	WebElement btn_CloseAt_Preview_AuditTrails1;// preview At Approval level inside the view audit trail

	@FindBy(xpath = "//div[@style='height:520px']/../div/span") // 4
	WebElement btnPreview_CloseExternalDocument;// close btn

	@FindBy(xpath = "//a[@class='back-button audit-back-button']") // 5
	WebElement btnBack_View_CompleteAuditTrails; // arrow back btn

	@FindBy(className = "select2-search__field")
	WebElement searchBox;

	@FindBy(xpath = "//label[@for='DocumentPublish_Remarks']")
	WebElement remarksaAndReasonsPublish;

	@FindBy(xpath = "//textarea[@id='DocumentPublish_Remarks']")
	WebElement txtBoxremarksaAndReasonsPublish;

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']")
	WebElement lblReturned; // ruturned Label

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::p[1]")
	WebElement returned_By;// returned By skumar4

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::p[2]")
	WebElement returned_Date;

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::span")
	WebElement lblReturnedRemarks;

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::p[3]")
	WebElement returnedRemarks;

	// ---------------------------------------------------------------------------------------------

	/*
	 * This Method is for Document publish initiation transaction
	 */

	public void Massuploaddoc_Revision_documentPublishInitiation(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.",

				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",

				"Document Manager Menu");
		click2(transMenu, "Click On Transactions Menu.",

				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		switchToBodyFrame(driver);
		waitForElementVisibile(lblMyTask);
		highLightEle(driver, lblMyTask, "MyTask Label", test);
		click2(lblDocTasks, "Click on Document Task Menu.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Task Menu");
		String uniquecode = Massuploaddoc_Revision_PRRequest_Registration_Approval_320V.mainDocUniqueCode;
		if (txtBxSearchThisPage.isDisplayed()) {
			sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.", uniquecode,
					"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
					"Unique Code ");
		} else {
			click2(btnClientSearch, "Click on 'Search This Page' icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
					CommonStrings.SearchThisPageIcon_AR.getValue(), CommonStrings.SearchThisPageIcon_Sc.getValue());
			waitForElementVisibile(txtBxSearchThisPage);
			sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.", uniquecode,
					"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
					"Unique Code ");
		}
		click2(btnClientSearch, "Click on 'Search This Page' icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), CommonStrings.SearchThisPageIcon_Sc.getValue());
		waitForElementVisibile(txtBxSearchThisPage);

//		String uniquecode = Massuploaddoc_Revision_PRRequest_Registration_Approval_320V.mainDocUniqueCode;
		sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.", uniquecode,
				"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
				"Unique Code ");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced search icon");
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced search icon");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		highLightEle(driver, lblRecordsPerPage, "Record Per Page Label", test);
		highLightEle(driver, txtBoxRecPerPage, " Record Per Page Textbox", test);
		highLightEle(driver, lblpageNo, "Page Number Label", test);
		highLightEle(driver, txtBoxPageNo, " Page Number textbox", test);
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		highLightEle(driver, ddSearchBy, "Search By Dropdown", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), CommonStrings.Top250Records_AR.getValue());
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocTitle, "Click on Doc. Title option.",
				"<div><b>*</b> Doc. Title option should be clicked."
						+ "<div><b>*</b> Like textbox should be displayed.</div>",
				"Doc. Title option." + "<div><b>*</b> Like textbox is displayed.", "Doc. Title option");
		highLightEle(driver, txtLikeDocTitle, "Textbox Document Title.", test);

		sendKeys(txtLikeDocTitle, "Enter valid Document Title into the Like textbox.", testData.get("docTitle"),
				"Entered Document Title should be displayed in the Like textbox.", "Document Title", "Document Title");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Label SearchBy.", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
//				String uniquecode = DocumentPreparationRequest_Approval.mainDocUniqueCode;

		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		highLightEle(driver, selectingDocument, selectingDocument.getText(), test);
		click2(selectingDocument, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Publish Under Publish Documents List screen should be displayed.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Publish Under Publish Documents List screen is displayed.</div>",
				"Record appeared based on search criteria");
		click2(selectingDocument, "Click on Main Document.",
				"<div><b>*</b> Main Document should be clicked.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.",
				"Main Document." + "<div><b>*</b> Document Publish Registration Initiation screen is displayed.",
				"Main Document");
		highLightEle(driver, initiatorpageHeadingPublish, "initiatorpageHeadingPublish", test);
		highLightEle(driver, lblUniqCodePublish, "lblUniqCodePublish", test);
		highLightEle(driver, valuniqcodePublish, "valuniqcodePublish", test);
		highLightEle(driver, lbldocTitlePublish, "lbldocTitlePublish", test);
		highLightEle(driver, valDocTitlePublish, "valDocTitlePublish", test);
		highLightEle(driver, lblVersionNumPunlish, "lblVersionNumPunlish", test);
		highLightEle(driver, valVersionNumPublish, "valVersionNumPublish", test);
		highLightEle(driver, lbleffectiveFromPublish, "lbleffectiveFromPublish", test);
		highLightEle(driver, txtBoxEffectiveFromPublish, "txtBoxEffectiveFromPublish", test);
		highLightEle(driver, iconCalEffectiveFromPublish, "iconCalEffectiveFromPublish", test);
		highLightEle(driver, lblReviewRequired, "lblReviewRequired", test);
		highLightEle(driver, rdo_Yes_ReviewRequiredPublish, "rdo_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, rdo_No_ReviewRequiredPublish, "rdo_No_ReviewRequiredPublish", test);
		highLightEle(driver, lblReviewbefore, "lblReviewbefore", test);
		highLightEle(driver, txtBoxReviewBfrPublish, "txtBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		highLightEle(driver, lblautoPublish, "lblautoPublish", test);
		highLightEle(driver, rdo_Yes_AutoDistributionPublish, "rdo_Yes_AutoDistributionPublish", test);
		highLightEle(driver, rdo_No_AutoDistributionPublish, "rdo_No_AutoDistributionPublish", test);
		highLightEle(driver, rdo_Yes_ReviewRequiredPublish, "rdo_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, rdo_No_ReviewRequiredPublish, "rdo_No_ReviewRequiredPublish", test);
		highLightEle(driver, lblReviewbefore, "lblReviewbefore", test);
		highLightEle(driver, txtBoxReviewBfrPublish, "txtBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		highLightEle(driver, lblautoPublish, "lblautoPublish", test);
		highLightEle(driver, rdo_Yes_AutoDistributionPublish, "rdo_Yes_AutoDistributionPublish", test);
		highLightEle(driver, rdo_No_AutoDistributionPublish, "rdo_No_AutoDistributionPublish", test);
		highLightEle(driver, lblPrevVersionPublish, "Previous Version", test);
		highLightEle(driver, linkHyperdocView, "Document View", test);
		highLightEle(driver, linkHyperDocCompleteAuditTrails, "Document Complete Audit Trails", test);
		highLightEle(driver, linkHyperdocView, "Document Viewhyperlink", test);
		click4(linkHyperdocView, "<div><b>*</b> Document preview should be displayed.",
				"<div><b>*</b> Document preview is displayed.", "Document View hyperlink");
		switchToWindowTwo();
		TimeUtil.mediumWait();

//			highLightEle(driver, labeldocumentslist, "Document List Label", test);
		highLightEle(driver, mainDocHyperLink, "mainDocHyperLink", test);
		click4(mainDocHyperLink, "</div><div><b>*</b> Document Preview should be displayed.</div>",
				"<div><b>*</b> Document Preview should be displayed.</div>", "Document hyperlink");
		TimeUtil.shortWait();
		switchToWindowTwo();
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
//			TimeUtil.shortWait();
//			highLightEle(driver, chngHisyHyperLink, "chngHisyHyperLink", test);
//			click4(chngHisyHyperLink, "<div><b>*</b> Changehistory preview should be displayed.",
//					"<div><b>*</b> Changehistory preview is displayed.", "Changehistory hyperlink");
//			TimeUtil.shortWait();
//			scrollDownMethodUsingFor();
//			scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
//				highLightEle(driver, btnPreviewClose, "btnPreviewClose", test);
//				click(btnPreviewClose, "preview close button");
		driver.close();
		switchtoWidowOne();

		switchToBodyFrame(driver);
		highLightEle(driver, linkHyperDocCompleteAuditTrails, "Document Complete Audit Trails", test);
		click4(linkHyperDocCompleteAuditTrails,
				"<div><b>*</b> Complete Audit Trails-Audit Trails screen should be displayed.",
				"<div><b>*</b> Complete Audit Trails-Audit Trails screen is displayed.",
				"Document Complete Audit Trails hyperlink");
//			highLightEle(driver, completeauditlbl, "Complete Audit Trails - Audit Trails Label", test);
		WebElement ele4 = driver.findElement(By.xpath("//a[@title='Back']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", ele4);
		js.executeScript("arguments[0].scrollIntoView();", ele4);
//			highLightEle(driver, ele4, "ele3", test);
//			doubleClick(driver, ele4, "ele3");
//			TimeUtil.shortWait();
//			click(ele4, "Click on Back arrow button.");
//			TimeUtil.shortWait();
//			click(ele4, "Click on Back arrow button.");
		click2(ele4, "Click on Back Arrow.",
				"<div><b>*</b> Back Arrow should be clicked.</div>"
						+ "<div><b>*</b> Complete Audit Trails-Audit Trails screen should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Back Arrow." + "<div><b>*</b> Complete Audit Trails-Audit Trails screen is closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
				"Back Arrow");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", valuePrevVersioneffectivedate);
		highLightEle(driver, lblPrevVersioneffectivedate, "Previous Version Effective Date", test);
		highLightEle(driver, valuePrevVersioneffectivedate, "Previous Version Effective Datevalue", test);
		highLightEle(driver, lblPrevVersionReviewdate, "Previous Version Review Date", test);
		highLightEle(driver, valuePrevVersionReviewdate, "Previous Version Review Datevalue", test);
		highLightEle(driver, lblAutoDistPub, "lblautoPublish", test);
		highLightEle(driver, rdo_yes_autoDistribution, "rdo_Yes_AutoDistributionPublish", test);
		highLightEle(driver, rdo_No_autoDistribution, "rdo_No_AutoDistributionPublish", test);
		highLightEle(driver, lblDistDept_Pub, "lblDistDept_Pub", test);
		js.executeScript("arguments[0].scrollIntoView();", valDistDep);
		highLightEle(driver, valDistDep, "valDistDep", test);
		highLightEle(driver, btnAddItemDistDept, "btnAddItemDistDept", test);
		click2(btnAddItemDistDept, "Click Add Item button of Distribution - Departments.",
				"<div><b>*</b> Add Item button of Distribution - Departments should be clicked.</div>"
						+ "<div><b>*</b> Department List window should be displayed.</div>",
				"Add Item button of Distribution - Departments."
						+ "<div><b>*</b> Department List window is displayed.</div>",
				"Add Item button");
		TimeUtil.shortWait();
		highLightEle(driver, titleDeptList, "titleDeptList", test);
		// click(btnRemove, "remove button");
//				highLightEle(driver, iconSearch, "iconSearch", test);
//				highLightEle(driver, btnDepartmentslist_advanceSearch, "btnDepartmentslist_advanceSearch", test);
//				if (searchboxDD_Departments.isDisplayed()) {
//					click2(btnDepartmentslist_advanceSearch, "Again click Advanced Search icon.",
//							"<div><b>*</b> Advanced Search icon should be clicked."
//									+ "<div><b>*</b> All the search filter options should be displayed.",
//							"Advanced Search icon." + "<div><b>*</b> All the search filter options are displayed.",
//							"Advanced Search icon");
//				} else {

//				}
		// highLightEle(driver, btn_Close_Department_List, "btn_Close_Department_List",
		// test);
		highLightEle(driver, btnCloseuserGrp, "btnCloseuserGrp", test);
		highLightEle(driver, iconSearch, "iconSearch", test);
		if (txtBoxDeptGlobalsearch_320.isDisplayed()) {

			sendKeys(txtBoxDeptGlobalsearch_320, "Enter valid data into the ‘Search This Page’ Search textbox.",
					testData.get("txtFindDeptList"),
					"Entered data should be displayed in the ‘Search This Page’ Search textbox.",

					"Unique code", "Unique code");

		} else {
			click2(iconSearch, "Click on 'Serach This Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			TimeUtil.shortWait();
			waitForElementVisibile(txtBoxDeptGlobalsearch_320);
			sendKeys(txtBoxDeptGlobalsearch_320, "Enter valid data into the ‘Search This Page’ Search textbox.",
					testData.get("txtFindDeptList"),

					"Entered data should be displayed in the ‘Search This Page’ Search textbox.",

					"Unique code", "Unique code");
		}

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("applicationUrl")))

		{
//			if (txtBoxDeptGlobalsearch.isDisplayed()) {
//				sendKeys(txtBoxDeptGlobalsearch, "Enter valid data into the ‘Search This Page’ Search textbox.",
//						txtFindDeptList, "Entered data should be displayed in the ‘Search This Page’ Search textbox.",
//						"Unique code", "Unique code");
//			} else 
			if (iconSearch.isDisplayed()) {
				click2(iconSearch, "Click on 'Serach This Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
						CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
				TimeUtil.shortWait();
				waitForElementVisibile(txtBoxDeptGlobalsearch);
				sendKeys(txtBoxDeptGlobalsearch, "Enter valid data into the ‘Search This Page’ Search textbox.",
						testData.get("txtFindDeptList"),

						"Entered data should be displayed in the ‘Search This Page’ Search textbox.",

						"Unique code", "Unique code");
			}

		}

		click2(btnDepartmentslist_advanceSearch, "Click Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Seach icon");
		click2(btnDepartmentslist_advanceSearch, "Again click Advanced Search icon.",
				"<div><b>*</b> Advanced Search icon should be clicked."
						+ "<div><b>*</b> All the search filter options should be displayed.",
				"Advanced Search icon." + "<div><b>*</b> All the search filter options are displayed.",
				"Advanced Search icon");
		TimeUtil.shortWait();

		try {

			if (searchboxDD_Departments.isDisplayed()) {
				click2(searchboxDD_Departments, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
						"Search By Dropdown");
			} else {
				click2(btnDepartmentslist_advanceSearch, "Click on Advamced Search icon.",
						CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
						"Advanced Search icon");
				click2(searchboxDD_Departments, "Click on Search By Dropdown.",
						"<div><b>*</b> Search By Dropdown should be clicked."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
						"Search By Dropdown."
								+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
						"Search By Dropdown");
			}
		} catch (Exception e) {

		}

		highLightEle(driver, dd_UniqueCode, "dd_UniqueCode", test);
		highLightEle(driver, dd_DepartmentName, "dd_DepartmentName", test);
		click2(dd_UniqueCode, "Click on Unique Code option.", "<div><b>*</b> Unique Code option should be clicked.",
				"Unique Code option.", "Unique Code option");
		highLightEle(driver, lblFind, "lblFind", test);
		highLightEle(driver, txtFind, "txtFind", test);
		sendKeys(txtFind, "Enter valid Unique Code into the Find textbox.", testData.get("txtFindDeptList"),

				"Entered Unique Code should be displayed in the Find textbox.",

				"Unique Code", "Unique Code");
		highLightEle(driver, lblRecordLimit, "lblRecordLimit", test);
		highLightEle(driver, txtRcedLimit, "txtRcedLimit", test);
		highLightEle(driver, btnApplyDeptList, "btnApplyDeptList", test);
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(searchboxDD_Departments, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Unique Code' and 'Department Name' are displayed.",
				"Search By Dropdown");
		click2(dd_DepartmentName, "Click on Department Name option.",
				"<div><b>*</b> Department Name option should be clicked.", "Department Name option.",
				"Department Name option");
		highLightEle(driver, lblFind, "lblFind", test);
		highLightEle(driver, txtFind, "txtFind", test);
		sendKeys(txtFind, "Enter valid Department Name into Find textbox.", testData.get("txtFindDeptName"),
				"Entered Department Name should be displayed in the Find textbox.", "Department Name",
				"Department Name");
		highLightEle(driver, lblRecordLimit, "lblRecordLimit", test);
		highLightEle(driver, txtRcedLimit, "txtRcedLimit", test);
		highLightEle(driver, btnApplyDeptList, "btnApplyDeptList", test);
		click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.shortWait();
		highLightEle(driver, btnRemove, "btnRemove", test);
		highLightEle(driver, lblSelectditems, "lblSelectditems", test);
		highLightEle(driver, lblClrAll, "lblClrAll", test);
		highLightEle(driver, btnCancel, "btnCancel", test);
		highLightEle(driver, btnselect, "btnselect", test);

		click2(btnselect, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b>  Department List window should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b>  Department List window is closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, lblDeptName, "Department", test);
		highLightEle(driver, valDeptName, "Departmentvalue", test);
		highLightEle(driver, lblNoOfCopies, "No .of Copies", test);
		highLightEle(driver, valNoOfCopies, "No .of Copies value", test);
		highLightEle(driver, lblAllowToView, "Allow To View", test);
		highLightEle(driver, valueAllowToView, "Allow To Viewcheckbox", test);
//				highLightEle(driver, lblPrintReason2, "Print Reason", test);
//				highLightEle(driver, txtBoxPrintReason, "txtBoxPrintReason", test);
		if (txtBoxPrintReason320.isDisplayed()) {

			sendKeys(txtBoxPrintReason320, "Enter valid Reason Code into the Print Reason textbox.",
					testData.get("printReason"), "Entered Reason should be displayed in the Print Reason textbox.",
					"Reason", "Reason");
		} else {
			sendKeys(txtBoxPrintReason, "Enter valid Reason Code into the Print Reason textbox.",
					testData.get("printReason"), "Entered Reason should be displayed in the Print Reason textbox.",
					"Reason", "Reason");
		}
		highLightEle(driver, lblApproverAssignedTo, "lblApproverAssignedTo", test);
		highLightEle(driver, btnAddItemApproverReinitate, "btnAddItemApproverReinitate", test);
		click2(btnAddItemApproverReinitate, "Click on 'Add Item' button of ‘Approver-1 Assigned To’ field.",
				"<div><b>*</b> 'Add Item' in the 'Approver-1 Assigned To' filed should be" + "</div>clicked."
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"'Add Item' button of 'Approver-1 Assigned To' filed.</div>"
						+ "<div><b>*</b> Workflow Selection window is be displayed.</div>",
				"Add item button");
		highLightEle(driver, lblWorkSelection, "lblWorkSelection", test);
		highLightEle(driver, btnCloseApp, "btnCloseApp", test);
		highLightEle(driver, lblWorkTypeApprover, "lblWorkTypeApprover", test);
		highLightEle(driver, rdoAssignToUserApprover, "rdoAssignToUserApprover", test);
		highLightEle(driver, rdoAssignToGrpApprover, "rdoAssignToGrpApprover", test);
		click2(add_ItemSingle_User, "Click on Incharge 'Add Item' button.",
				"<div><b>*</b> Incharge 'Add Item' button should be clicked.</div> "
						+ "<div><b>*</b> Users List window should be displayed.</div>",
				"Incharge 'Add Item' button.</div>" + "<div><b>*</b> Users List window is displayed.</div>",
				"Incharge Add Item button");
		waitForElementVisibile(lblUserListHeadingSingleUser);
		highLightEle(driver, lblUserListHeadingSingleUser, "lblUserListHeadingSingleUser", test);
//				click(global_searchIcon_UserList, "global_searchIcon_UserList");
//				sendText(global_SearchArea, Constants.role, Constants.role);
		waitForElementVisibile(btn_Close_User_list);
		highLightEle(driver, btn_Close_User_list, "btn_Close_User_list", test);
		highLightEle(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
		highLightEle(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);
		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
				"<div><b>*</b> 'Search by Dropdown' should be clicked.</div>"
						+ "<div><b>*</b> The options to search with 'User Name' and 'Role' should be displayed.</div>",
				"'Search By Dropdown'.</div>" + "<div><b>*</b> The options to search with 'User Name and 'Role' "
						+ "are displayed.",
				"Search By Dropdown");
		highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);
		highLightEle(driver, dd_SelectUserLIst_ByRole, "dd_SelectUserLIst_ByRole", test);
		click2(dd_SelectUserLIst_ByRole, "Click on 'Role' option.", "<div><b>*</b> 'Role' option should be clicked.",
				"'Role' option.", "Role option");
		highLightEle(driver, txtBox_UserList, "Userlist textbox", test);
		sendKeys(txtBox_UserList, "Enter valid Role into Find textbox.", Constants.role320_ST,
				"Entered data should be displayed in the Find textbox.", "'Role'.", "Role");
		highLightEle(driver, labelRecordLimit, "label record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);
		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropDownapproverAssignedTo, "Click on Search by Dropdown.",
				"<div><b>*</b> Search by Dropdown should be clicked.<div><b>*</b> The options to search with "
						+ "'User Name' and 'Role' " + "should be displayed.",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with 'User Name' and 'Role' are displayed.",
				"Search By Dropdown");
//				highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);
		click2(dd_SelectUserLIst_ByUser, "Click on 'User Name' option.",
				"<div><b>*</b> 'User Name' option should be clicked.", "'User Name' option.", "User Name option");
		highLightEle(driver, txtBox_UserList, "Userlist textbox", test);
		sendKeys(txtBox_UserList, "Enter valid User Name into the Find textbox.", Constants.users320_ST,
				"Entered User Name should be displayed in the Find textbox.", "User Name.", "User Name");
		highLightEle(driver, labelRecordLimit, "label record limit", test);
		highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);
		click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		waitForElementVisibile(rdo_Button_SelectUserSingle);
		TimeUtil.shortWait();
		click2(rdo_Button_SelectUserSingle, "Click on radio button to select the user.",
				"<div><b>*</b> Radio button should be clicked to select the user.</div>"
						+ "<div><b>*</b> Add button should be enabled.</div>",
				"Radio button to select the user." + "<div><b>*</b> Add button is enabled.</div>",
				"Radio button to select the user");
		highLightEle(driver, btn_cancel, "btn_cancel", test);
		highLightEle(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);
		click2(btn_Close_User_list, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> Workflow Selection window is displayed.</div>", "Close icon");
		TimeUtil.shortWait();
		click2(rdoAssignToGrpApprover, " Click on Assign to group radio button.",
				"<div><b>*</b> Assign to group radio button should be clicked.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver’ Group hyperlink should be displayed.</div>",
				"Assigned to group radio button.</div>"
						+ "<div><b>*</b> 'Reviewer/Approver’ Group hyperlink is displayed.</div>",
				"Assign To group radio button");
		highLightEle(driver, lblReviewOrApproverGroup, "lblReviewOrApproverGroup", test);
		click2(approverGroupName, "Click on ‘Reviewer/Approver Group’ hyperlink.",
				"<div><b>*</b> Reviewer/Approver Group’ hyperlink should be clicked.</div>"
						+ "<div><b>*</b> User List window should be displayed.</div>",
				"Reviewer/Approver Group.</div>" + "<div><b>*</b> User List window is displayed.</div>",
				"Reviewer/Approver Group");
		highLightEle(driver, lblUserList, "lblUserList", test);
		highLightEle(driver, btnClosePopUp, "btnClosePopUp", test);
		highLightEle(driver, lblUserName, "lblUserName", test);
		highLightEle(driver, lblRole, "lblRole", test);
		highLightEle(driver, name1, name1.getText(), test);
		highLightEle(driver, name2, name2.getText(), test);
//				highLightEle(driver, name3, name3.getText(), test);
//				highLightEle(driver, name4, name4.getText(), test);
//				highLightEle(driver, name5, name5.getText(), test);
//				highLightEle(driver, name6, name6.getText(), test);
		highLightEle(driver, btnCloseuserGrp, "btnCloseuserGrp", test);
		click2(btnClosePopUp, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> User List window should be closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window should be displayed.</div>",
				"Close icon.</div>" + "<div><b>*</b> User List window is closed.</div>"
						+ "<div><b>*</b> WorkFlow selection window is displayed.</div>",
				"Close icon");
		click2(btnAddApprover, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Workflow Selection window should be closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
				"Add button." + "<div><b>*</b> Workflow Selection window closed.</div>"
						+ "<div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
				"Add button");
		TimeUtil.shortWait();
		js.executeScript("arguments[0].scrollIntoView();", btnPreview);
		highLightEle(driver, btnPreview, "btnPreview", test);
		click2(btnPreview, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked."
						+ "<div><b>*</b> Document Preview should be displayed.",
				"Preview button." + "<div><b>*</b> Document Preview is displayed.", "Preview button");
		TimeUtil.shortWait();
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
//			TimeUtil.longwait();
		//
//			TimeUtil.longwait();
		//
//			click2(chngHisyHyperLink, "Click on Main document change history hyperlink.",
//					"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
//							+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
//					"Main document change history hyperlink."
//							+ "<div><b>*</b> Main document change history preview is displayed.</div>",
//					"Main document change history hyperlink");
//			TimeUtil.mediumWait();
//			TimeUtil.longwait();
//			TimeUtil.longwait();
//			TimeUtil.longwait();
//			scrollDownMethodUsingForSmallDoc();
//			scrollUpMethodUsingForSmallDoc();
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
		click2(finalSubmitPublish, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		ESign esign = PageFactory.initElements(driver, ESign.class);
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				"<div><b>*</b> Document Publish Under Publish Documents List screen should be displayed.",
				"<div><b>*</b> Document Publish Under Publish Documents List screen is displayed.");
		TimeUtil.mediumWait();
		highLightEle(driver, groupsubmit, "groupsubmit", test);
		click2(groupsubmit, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				"<div><b>*</b> Document Publish Under Publish Documents List screen should be displayed.</div>",
				"<div><b>*</b> Document Publish Under Publish Documents List screen is displayed.</div>");
	}

//	<<<<<<<<HEAD:src/test/java/com/Automation/Pages/Publish_Flows/DocumentPublish_Approval.java
//
//	public void DC_publishApproval(HashMap<String, String> testData) throws Throwable {
//		String uniquecode = DocumentPreparationRequest_Approval.initMainDocUniqueCode;
//		String title = DocumentPreparation_approval_AuditTrails_NewFlow.document_Title;
////		String uniquecode = "17202452-00";
////		String title = "EtoE_Scenario31";

	public void Massuploaddoc_Revision_publishApproval(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.",

				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",

				"Document Manager Menu");
		click2(transMenu, "Click On Transactions Menu.",

				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> My Task menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		click2(eleMyTask, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		switchToBodyFrame(driver);
		highLightEle(driver, lblMyTask, "lblMyTask", test);
		highLightEle(driver, lblDocTasks, "lblDocTasks", test);
		click2(lblDocTasks, "Click on Document Task Menu.", CommonStrings.DocumentTaskMenu_AC.getValue(),
				CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Task Menu");
		String uniquecode = Massuploaddoc_Revision_PRRequest_Registration_Approval_320V.initMainDocUniqueCode;
		if (txtBxSearchThisPage.isDisplayed()) {
			sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.", uniquecode,
					"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
					"Unique Code ");
		} else {
			click2(btnClientSearch, "Click on 'Search This Page' icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
					CommonStrings.SearchThisPageIcon_AR.getValue(), CommonStrings.SearchThisPageIcon_Sc.getValue());
			waitForElementVisibile(txtBxSearchThisPage);
			sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.", uniquecode,
					"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
					"Unique Code ");
		}
		click2(btnClientSearch, "Click on 'Search This Page' icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), CommonStrings.SearchThisPageIcon_Sc.getValue());
		waitForElementVisibile(txtBxSearchThisPage);
		sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.", uniquecode,
				"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
				"Unique Code ");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced search icon");
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced search icon");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		highLightEle(driver, lblRecordsPerPage, "Record Per Page Label", test);
		highLightEle(driver, txtBoxRecPerPage, " Record Per Page Textbox", test);
		highLightEle(driver, lblpageNo, "Page Number Label", test);
		highLightEle(driver, txtBoxPageNo, " Page Number textbox", test);
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		highLightEle(driver, ddSearchBy, "Search By Dropdown", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), CommonStrings.Top250Records_AR.getValue());
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocTitle, "Click on Doc. Title option.",
				"<div><b>*</b> Doc. Title option should be clicked."
						+ "<div><b>*</b> Like textbox should be displayed.</div>",
				"Doc. Title option." + "<div><b>*</b> Like textbox is displayed.", "Doc. Title option");
		highLightEle(driver, txtLikeDocTitle, "Textbox Document Title.", test);

		sendKeys(txtLikeDocTitle, "Enter valid Document Title into the Like textbox.", testData.get("docTitle"),
				"Entered Document" + "</br>" + "Title should be displayed in the Like textbox.", "Document Title",
				"Document Title");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
				"Initiated Between option.</div>" + "<div><b>*</b> Calender icon is displayed.</div>",
				"Initiated Between option");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Label SearchBy.", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title The options to search with Initiated Between"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Doc. Unique Code, Doc. Title and Initiated Between"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");

		sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniquecode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",

				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		highLightEle(driver, selectingDocument, "selectingDocument", test);
		click2(selectingDocument, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>",
				"Record appeared based on search criteria");
//			highLightEle(driver, titleHeading, "titleHeading", test);
		highLightEle(driver, selectingDocument, "selectingDocument", test);
		highLightEle(driver, slectingSecondDoc, "Associatedocument", test);
		highLightEle(driver, lblDecision, "lblDecision", test);
		highLightEle(driver, rdoApprove, "rdoApprove", test);
		highLightEle(driver, rdoReturn, "rdoReturn", test);
		click2(rdoApprove, "Click on Approve Radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		highLightEle(driver, lblReasonsOrRemarks, "lblReasonsOrRemarks", test);
		highLightEle(driver, txtResonsOrRemarks, "txtResonsOrRemarks", test);
		highLightEle(driver, linkAdd, "linkAdd", test);
		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		highLightEle(driver, lblStandReasonsOrRemarks, "lblStandReasonsOrRemarks", test);
		highLightEle(driver, btnSearchIcon, "btnSearchIcon", test);
		highLightEle(driver, btnCloseApproval, "btnCloseApproval", test);
		highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "lblResonsOrRemarksStandReasonsOrRemarks", test);
		click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
		TimeUtil.shortWait();
		sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
				ConfigsReader.getPropValue("approved"),
				"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",
				"Remarks/Reasons", "Remarks/Reasons");
		highLightEle(driver, lblapproved, "rdoApproved", test);
		click2(rdoApproved, "Click on Approve radio button.",

				CommonStrings.Approvebutton_AC.getValue(), CommonStrings.Approvebutton_AR.getValue(),
				"Approve Radio button");
		highLightEle(driver, btnRemarksCancel, "btnRemarksCancel", test);
		highLightEle(driver, btnAddRemarks, "btnAddRemarks", test);
		click2(btnAddRemarks, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
				+ "<div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>"
				+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");

		sendKeys(textboxResonsOrRemarks, "Enter valid data into the ‘Remarks/Reason’ textbox.",
				testData.get("approved"),

				"<div><b>*</b> Entered data should be displayed in the 'Remarks/Reason' textbox.</div>",

				"Remarks/Reasons", "Remarks/Reasons textbox");

		highLightEle(driver, btnSubmitt, "btnSubmitt", test);
		click2(btnSubmitt, "<div><b>*</b> Click on submit button.",
				"<div><b>*</b> submit button should be " + "clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		ESign esign1 = PageFactory.initElements(driver, ESign.class);
		esign1.e_Sign(ConfigsReader.getPropValue("320Approverpwd_ST"),
				"<div><b>*</b> Document Publish Registration Approved Unique"
						+ "Code:{Unique Code} should be displayed as confirmation message.</div>",
				"<div><b>*</b> Document Publish Registration Approved Unique Code:{Unique Code}"
						+ " is displayed as confirmation message.</div>");

		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> Document Task Document List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",
				"Done button");

	}

}
