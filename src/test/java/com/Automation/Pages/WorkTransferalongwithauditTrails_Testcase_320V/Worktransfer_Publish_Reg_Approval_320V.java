package com.Automation.Pages.WorkTransferalongwithauditTrails_Testcase_320V;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.TimeUtil;

public class Worktransfer_Publish_Reg_Approval_320V extends ActionEngine{

		JavascriptExecutor js = (JavascriptExecutor) driver;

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
			@FindBy(xpath = "//div[@id='multipopupfilter2_filter']")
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

		@FindBy(xpath = "(//div[@id='loadingBar']//following-sibling::div/child::div/child::ul/child::li[text()='TODAY'])[1]")
		WebElement btnToday;

		@FindBy(xpath = "(//div[@id='loadingBar']//following-sibling::div/child::div/child::ul/child::li[text()='YESTERDAY'])[1]")
		WebElement btnYesterday;

		@FindBy(xpath = "(//div[@id='loadingBar']//following-sibling::div/child::div/child::ul/child::li[text()='TODAY'])[2]")
		WebElement btnToday2;

		@FindBy(xpath = "(//div[@id='loadingBar']//following-sibling::div/child::div/child::ul/child::li[text()='YESTERDAY'])[2]")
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
		@FindBy(xpath = "//textarea[@id='DocumentPublish_Prtremarks']")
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

		@FindBy(id = "txtESignPassword")
		WebElement Esign;

		@FindBy(id = "Submit_Esign")
		WebElement EsignProceed;

		@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
		WebElement groupsubmit;

		@FindBy(xpath = LocatorsRepository.Confirmationtext)
		WebElement confirmationTex;

		// done button in esign
//			@FindBy(xpath = LocatorsRepository.btnDonePopUp)
//			WebElement btnDonePopUpRevision;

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
		@FindBy(id = "DocumentPublish_ToUserToGroup_0UserGrpDetBtn")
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

		@FindBy(xpath = "//th[contains(text(),'Document List')]")
		WebElement documentslistlabel;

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

		// Approve Radio Button
		@FindBy(xpath = "//label[text()='Approve']")
		WebElement radiobuttonApprove;

		// Return Radio button
		@FindBy(xpath = "//input[@id='SelectedDecision_3']/..")
		WebElement radiobuttonReturn;

		// Reasons/Remarks label
		@FindBy(xpath = "//label[text()='Remarks/Reasons']")
		WebElement labelReasonsOrRemarks;

		// Text Box for Reasons/Remarks
		@FindBy(xpath = "//label[text()='Remarks/Reasons']/following-sibling::textarea")
		WebElement textboxResonsOrRemarks;

		// Add Hyper Link
		@FindBy(id = "btnModal_Remarks")
		WebElement linkAdd;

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

		public void WorktransferPublish_Registration_Initiation_320V(HashMap<String, String> testData) throws Throwable {

			TimeUtil.shortWait();
			waitForElementVisibile(docsiQIcon);
			highLightEle(driver, docsiQIcon, "docsiQIcon", test);

			click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
					CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

			highLightEle(driver, docManagerMenu, "document Manager Menu", test);

			click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
					CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");
			highLightEle(driver, transMenu, "Transaction Menu", test);
			click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
					CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

			highLightEle(driver, myTasklabel, "MyTask Label", test);
			click2(myTasklabel, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
					CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
			switchToBodyFrame(driver);
			highLightEle(driver, labelMyTask, "MyTask Label", test);
			highLightEle(driver, labelDocumentTasks, "Document Tasks Label", test);
			click2(labelDocumentTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
					CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
			highLightEle(driver, documentTasksDocumentListlabel, "Document Tasks Document List Label", test);
			highLightEle(driver, clientsearchbutton, "Search this page icon", test);
			click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			
			String uniquecode = PR_Request_100MB_Uploaddocument_320.mainDocUniqueCode;
			
			sendKeys(txtBxSearchThisPage, "Enter valid Document Unique code into ‘Search this Page’ textbox.",
					uniquecode,
					"<div><b>*</b> Document Unique Code should be entered.</div><div>* Records should be displayed based on the search criteria.</div>",
					"Document Unique Code.</div>",
					"Search this page textbox");
			highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);

			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
			click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
					CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search button");
			highLightEle(driver, btnTotalRecord, "Total Records button", test);
			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
					"Total Records Count icon");
			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					"Records Count Close icon");
			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
			highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
			highLightEle(driver, labelpageNo, "PageNo", test);
			highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
			highLightEle(driver, labelSearchBy, "SearchBy Label", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
					CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
			highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);
			highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
			highLightEle(driver, ddAppDocTitle, "Doc. Title Dropdown", test);
			highLightEle(driver, ddAppInitiatedBetween, "Initiated Between Dropdown", test);
			highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);
			click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
					CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
			highLightEle(driver, buttonApplyApp, "Apply button", test);
			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			highLightEle(driver, btnTotalRecord, "Total Records button", test);
			click2(buttonTotalRecord, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");
			highLightEle(driver, labelSearchBy, "SearchBy Label", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
					CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
			highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
			click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
					"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
					"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
					"Doc. Unique Code option");
			highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);
			sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.",uniquecode ,
					"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
					"Unique Code", "Doc. Unique Code Textbox");
			highLightEle(driver, buttonApplyApp, "Apply button", test);
			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			highLightEle(driver, btnTotalRecord, "Total Records button", test);
			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");
			highLightEle(driver, labelSearchBy, "SearchBy Label", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
					CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
			highLightEle(driver, ddAppDocTitle, "Document Title", test);
			click2(ddAppDocTitle, "Click on Document Title option.",
					"<div><b>*</b> Document Title option should be clicked.</div><div><b>*</b> Document Title textbox should be displayed.",
					"Document Title option.</div><div><b>*</b> Document Title textbox is displayed.</div>",
				"Document Title option");
			highLightEle(driver, txtLikeDocTitle, "Document title Textbox", test);
			sendKeys(txtLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.",testData.get("docTitle") ,
					"Document Title should be entered into'Document title' textbox and it should be displayed in a textbox.</div>",
					"Document Title", "Document Title Textbox");
			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");
			highLightEle(driver, btnTotalRecord, "Total Records button", test);
			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");
			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");
			highLightEle(driver, labelSearchBy, "SearchBy Label", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
					CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
			click2(initiatedbetweenlabel, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
					CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between option");
			highLightEle(driver, iconCalender, "Calender Icon", test);
			click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
					CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
			selectDateInitiatedBtwn(btnApplyCal);
			highLightEle(driver, btnApplyApp, "Apply button", test);
			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");

			highLightEle(driver, labelSearchBy, "SearchBy Label", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
					CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

			highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);

			click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
					"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
					"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
					"Doc. Unique Code");

			highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);

			sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.",uniquecode,
					"Doc. Unique Code should be entered into and it should be displayed in a textbox.",
					"Doc. Unique Code", "Doc. Unique Code Textbox");

			highLightEle(driver, buttonApplyApp, "Apply button", test);

			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");

			highLightEle(driver, labelDocumentUniqueCode, "Document Uniquecode Label", test);
			highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
			highLightEle(driver, labelDocumentTitle, "Document Title Label", test);
			highLightEle(driver, valueDocumentTitle, valueDocumentTitle.getText(), test);
			highLightEle(driver, labelDocumentType, "Document Type Label", test);
			highLightEle(driver, valueDocumentType, valueDocumentType.getText(), test);
			highLightEle(driver, labelStage, "Stage Label", test);
			highLightEle(driver, valueStage, valueStage.getText(), test);
			highLightEle(driver, labelInchargeGroupUser, "Incharge Group-Users Label", test);
			highLightEle(driver, valueInchargeGroupUser, valueInchargeGroupUser.getText(), test);
			highLightEle(driver, labelStatus, "Status Label", test);
			highLightEle(driver, valueStatus, valueStatus.getText(), test);
			highLightEle(driver, labelDocumentUniqueCode, "Document Uniquecode Label", test);
			highLightEle(driver, valueDocumentUniqueCode, valueDocumentUniqueCode.getText(), test);
			click2(selectingDocument, "Click on 'Doc. Unique Code.",
					"<div><b>*</b> Doc. Unique Code should be clicked.</div><div><b>*</b> Document publish under documents list screen should be displayed.",
					"Doc. Unique Code.</div><div><b>*</b> Document publish under documents list screen is displayed.",
					"Doc. Unique Code");
			highLightEle(driver, labelDocumentPublishUnderPublishDocumentsList,
					"label Document Publish Under Publish DocumentsList", test);
			highLightEle(driver, lblUniqCode, "lblUniqCode", test);
			highLightEle(driver, lblVersionNum, "lblVersionNum", test);
			highLightEle(driver, lblDocTitle2, "lblDocTitle2", test);
			highLightEle(driver, lblVersionType, "lblVersionType", test);
			highLightEle(driver, lblDocumentType, "lblDocumentType", test);
			highLightEle(driver, lblCompltAuditTrails, "lblCompltAuditTrails", test);
			highLightEle(driver, lblPublishStatus, "lblPublishStatus", test);
			highLightEle(driver, lblTargetDate, "lblTargetDate", test);
			highLightEle(driver, selectingDocument, selectingDocument.getText(), test);
			click2(selectingDocument, "Click on 'Unique Code' of the Main Document.",
					"<div><b>*</b> Main Document Unique Code should be clicked.</div><div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
					"Main Document Unique Code.</div><div><b>*</b> Document Publish Registration Initiation screen is displayed.",
					"Main Document Unique Code");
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
			click2(iconCalEffectiveFromPublish, "Click on effective  from calender icon and select the date.",
					CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
					CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
			highLightEle(driver, btnYesterday, "btnYesterday", test);
			click2(btnYesterday, "Click on Yesterday button.",
					"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
					"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
					"Yesterday button");
			highLightEle(driver, iconCalEffectiveFromPublish, "iconCalEffectiveFromPublish", test);
			click2(iconCalEffectiveFromPublish, "Click on Effective  From calender icon and select the date.",
					CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
					CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
			highLightEle(driver, btnToday, "btnToday", test);
			click2(btnToday, "Click on Today button.",
					"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
					"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
					"Today button");
			highLightEle(driver, txtBoxEffectiveFromPublish, "txtBoxEffectiveFromPublish", test);
			highLightEle(driver, lblReviewRequired, "lblReviewRequired", test);
			highLightEle(driver, rdo_Yes_ReviewRequiredPublish, "rdo_Yes_ReviewRequiredPublish", test);
			highLightEle(driver, rdo_No_ReviewRequiredPublish, "rdo_No_ReviewRequiredPublish", test);
			highLightEle(driver, lblReviewbefore, "lblReviewbefore", test);
			highLightEle(driver, txtBoxReviewBfrPublish, "txtBoxReviewBfrPublish", test);
			highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

			click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
					"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
					"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
			highLightEle(driver, btnYesterday2, "btnYesterday", test);
			click2(btnYesterday2, "Click on Yesterday button.", "Yesterday button should be clicked.", "Yesterday button.",
					"Yesterday button");
			highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

			click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
					"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
					"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");
			highLightEle(driver, btnToday2, "btnToday", test);

			click2(btnToday2, "Click on Today button.",
					"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
					"Today button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
					"Today button.");

			highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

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

			highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

			click2(iconCalReviewbeforePublish, "Click on Review Before icon and select the date.",
					"<div><b>*</b> Review Before icon should be clicked.</div><div><b>*</b> Calender should be displayed.</div>",
					"Review Before icon.</div><div><b>*</b> Calender is displayed.</div>", "Review Before Calender Icon");

			click2(nextDayDate, "Click on Nextday date.",
					"<div><b>*</b> Nextday date shouldbe clicked, date should be selected and calender should be closed.",
					"Nextday date.", "Nextday date");

			highLightEle(driver, lblautoPublish, "lblautoPublish", test);
			highLightEle(driver, rdo_Yes_AutoDistributionPublish, "rdo_Yes_AutoDistributionPublish", test);
			highLightEle(driver, rdo_No_AutoDistributionPublish, "rdo_No_AutoDistributionPublish", test);
			highLightEle(driver, lblAutoDistPub, "lblautoPublish", test);
			highLightEle(driver, rdo_yes_autoDistribution, "rdo_Yes_AutoDistributionPublish", test);
			highLightEle(driver, rdo_No_autoDistribution, "rdo_No_AutoDistributionPublish", test);
			highLightEle(driver, lblDistDept_Pub, "lblDistDept_Pub", test);
//			highLightEle(driver, valDistDep, "valDistDep", test);
			highLightEle(driver, btnAddItemDistDept, "btnAddItemDistDept", test);

			click2(btnAddItemDistDept, "Click on Add Item button against ‘Distribution-Departments’.",
					"<div><b>*</b> Add Item button against 'Distribution-Departments’ should  be clicked.</div><div><b>*</b> Department list window should be displayed.",
					"Add Item button against‘Distribution-Departments’.</div><div><b>*</b> Department list window is displayed.",
					"Distribution-Department Add Item button");

			highLightEle(driver, titleDeptList, "titleDeptList", test);
			highLightEle(driver, iconSearch, "iconSearch", test);
			highLightEle(driver, btnDepartmentslist_advanceSearch, "btnDepartmentslist_advanceSearch", test);
			highLightEle(driver, btn_Close_Department_List, "btn_Close_Department_List", test);
			highLightEle(driver, btnCloseuserGrp, "btnCloseuserGrp", test);
//			click2(iconSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
//					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
//
//			sendKeys(searchThisPagetextbox, "Enter valid Document Unique code into ‘Search this Page’ textbox.",
//				testData.get("txtFindDeptList")	,
//					"<div><b>*</b> Unique Code should be entered.</div><div><b>*</b> Records should be displayed based on the search criteria.</div>",
//					"Unique Code.</div><div><b>*</b> Records are displayed  based on the search criteria.",
//					"Search this page textbox");ss
			click2(btnDepartmentslist_advanceSearch, "Click on Advanced search icon.",
					"<div><b>*</b> Advanced search filter should be clicked.</div><div><b>*</b> The available search filter options should  be disappeared.</div>",
					"Advanced Search filter icon.</div><div><b>*</b> The available search filter options are disappeared.</div>",
					"Advanced Search Icon");
//			TimeUtil.shortertWait();
//			click2(btnDepartmentslist_advanceSearch, "Again Click onAdvanced search icon.",
//					"<div><b>*</b> ‘Advanced Search’ Icon should be clicked.</div><div><b>*</b> The option to search with ‘Unique Code',‘Find’ and‘Record Limit’ should be displayed.</div>",
//					"‘Advanced Search’  Icon.</div><div><b>*</b> The option to search with ‘Unique Code',‘Find’ and‘Record Limit’ are displayed.</div>",
//					"Advanced Search Icon");

			click2(searchboxDD_Departments, "Click on Search By Dropdown.",
					"<div><b>*</b> Search by dropdown should be clicked.</div><div><b>*</b> The option to search with ‘Unique Code’, ‘Department name’ should be available.</div>",
					"Search By Dropdown.</div><div><b>*</b> The option to search with ‘Unique Code’, ‘Department name’ are available.</div>",
					"Search By Dropdown");

			highLightEle(driver, dd_UniqueCode, "dd_UniqueCode", test);
			highLightEle(driver, dd_DepartmentName, "dd_DepartmentName", test);

			click2(dd_UniqueCode, "Click on Unique Code option.", "Unique Code option should be clicked.",
					"Unique Code option.", "Unique Code option");

			highLightEle(driver, lblFind, "lblFind", test);
			highLightEle(driver, txtFind, "txtFind", test);

			sendKeys(txtFind, "Enter valid Unique Code into ‘Find’ text box.",testData.get("txtFindDeptList") ,
					"Unique Code should be entered and it should be displayed in the Find textbox.",
					"Unique Code and it is displayed", "Unique Code Textbox");

			highLightEle(driver, lblRecordLimit, "lblRecordLimit", test);
			highLightEle(driver, txtRcedLimit, "txtRcedLimit", test);
			highLightEle(driver, btnApplyDeptList, "btnApplyDeptList", test);
			highLightEle(driver, labelUniquecode, "UniqueCode Label", test);
			highLightEle(driver, valueUniquecode, valueUniquecode.getText(), test);
			highLightEle(driver, labelDepartmentName, "Department Name Label", test);
			highLightEle(driver, valueDepartmentName, valueDepartmentName.getText(), test);

			click2(btnApplyDeptList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, lblSearchBy_deptList, "lblSearchBy_deptList", test);

			click2(searchboxDD_Departments, "Click on Search By Dropdown.",
					"<div><b>*</b> Search by dropdown should be cliked.<div><b>*</b> The option to searchwith ‘Unique Code’, ‘Department name’ should be available.</div>",
					"Search By Dropdown.</div><div><b>*</b> The option to search with ‘Unique Code, ‘Deparment  Name’ are available.</div>",
					"Search By Dropdown");

			click2(dd_DepartmentName, "Click on Department Name option.", "Department Name option should be clicked.",
					"Department option.", "Department Name option");

			highLightEle(driver, lblFind, "lblFind", test);
			highLightEle(driver, txtFind, "txtFind", test);

			sendKeys(txtFind, "Enter valid Department Name into find text box.",testData.get("txtFindDeptName") ,
					"Entered Department Name should be dipslayed in the Find textbox.", "Department Name",
					"Department Name Textbox");

			highLightEle(driver, lblRecordLimit, "lblRecordLimit", test);
			highLightEle(driver, txtRcedLimit, "txtRcedLimit", test);
			highLightEle(driver, btnApplyDeptList, "btnApplyDeptList", test);
//			highLightEle(driver, buttonaddDeptList, "add button Distribution department", test);
//
//			click2(buttonaddDeptList, "Click on department Add button.",
//					"<div><b>*</b> Department Add button should be clicked.</div><div><b>*</b> Department should be added.</div><div><b>*</b> Remove button should be displayed.</div><div><b>*</b> Selected items, Claer All columns should be displayed and Add button should be enabled.</div>",
//					"Department Add button.</div><div><b>*</b> Department is added.</div><div><b>*</b> Remove button is displayed.</div><div><b>*</b> Selected items, Claer All columns are displayed and Add button is enabled.</div>", "Department Add button");

			TimeUtil.shortWait();
			highLightEle(driver, btnRemove, "btnRemove", test);
			highLightEle(driver, lblSelectditems, "lblSelectditems", test);
			highLightEle(driver, valueSelectditems, valueSelectditems.getText(), test);
			highLightEle(driver, lblClrAll, "Clear All Label", test);
			highLightEle(driver, buttonClrAll, "Clearr All button", test);
			highLightEle(driver, btnCancel, "btnCancel", test);
			highLightEle(driver, btnselect, "btnselect", test);

			click2(btnselect, "Click on Add button.",
					"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Document Publish  Registration Initiation  screen should be dipalyed.</div>",
					"Add button.</div><div><b>*</b> Document Publish  Registration Initiation  screen is dipalyed.</div>",
					"Add button");
			scrollToViewElement(valDistDep);
			highLightEle(driver, valDistDep, "valDistDep", test);
			highLightEle(driver, lblDeptName, "Department", test);
			highLightEle(driver, valDeptName, "Departmentvalue", test);
			highLightEle(driver, lblNoOfCopies, "No .of Copies", test);
			highLightEle(driver, valNoOfCopies, "No .of Copies value", test);
			highLightEle(driver, lblAllowToView, "Allow To View", test);
			highLightEle(driver, valueAllowToView, "Allow To Viewcheckbox", test);
			scrollToViewElement(lblPrintReason2);
			highLightEle(driver, lblPrintReason2, "Print Reason", test);
			highLightEle(driver, txtBoxPrintReason, "txtBoxPrintReason", test);

			sendKeys(txtBoxPrintReason, "Enter Print Reason into Print Reason textbox.",testData.get("printReason") ,
					"Print Reason should be entered and displayed in the Print Reason textbox.", "Print Reason.",
					"Print Reason Textbox");

			highLightEle(driver, lblApproverAssignedTo, "lblApproverAssignedTo", test);
			highLightEle(driver, btnAddItemApproverReinitate, "btnAddItemApproverReinitate", test);

			click2(btnAddItemApproverReinitate, "Click Add Item button againest the‘Approver-1 Assigned To’ field.",
					"<div><b>*</b> Add Item button againest the 'Approver-1 Assigned  To' filed should be clicked.</div><div><b>*</b> Workflow Selection window should be displayed.</div>",
					"Add Item againest the 'Approver-1 Assigned To' filed.</div><div><b>*</b> Workflow Selection window is displayed.</div>",
					"Add Item button");

			highLightEle(driver, lblWorkSelection, "lblWorkSelection", test);
			highLightEle(driver, btnCloseApp, "btnCloseApp", test);
			highLightEle(driver, lblWorkTypeApprover, "lblWorkTypeApprover", test);
			highLightEle(driver, rdoAssignToUserApprover, "rdoAssignToUserApprover", test);
			highLightEle(driver, rdoAssignToGrpApprover, "rdoAssignToGrpApprover", test);

			click2(add_ItemSingle_User, "Click on Incharge Add Item button.",
					"<div><b>*</b> Incharge Add Item button should be clicked.</div><div><b>*</b> Users List window should be displayed.</div>",
					"Incharge Add Item button.</div><div><b>*</b> Users List window is displayed.</div>",
					"Incharge Add Item button");

			waitForElementVisibile(lblUserListHeadingSingleUser);
			highLightEle(driver, lblUserListHeadingSingleUser, "lblUserListHeadingSingleUser", test);
			waitForElementVisibile(btn_Close_User_list);
			highLightEle(driver, btn_Close_User_list, "btn_Close_User_list", test);
			highLightEle(driver, btn_AdvanceSearchUserList, "btn_AdvanceSearchUserList", test);
			highLightEle(driver, lblSearchByWorkflowUser, "lblSearchByWorkflowUser", test);

			click2(dropDownapproverAssignedTo, "Click on Search by dropdown.",
					"<div><b>*</b> Search by dropdown should be clicked.</div><div><b>*</b> 'UserName' and 'Role' options should be displayed.</div>",
					"Serach by dropdown.</div><div><b>*</b> 'UserName and 'Role' options are displayed'.</div>",
					"Search By Dropdown");
			highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);

			highLightEle(driver, dd_SelectUserLIst_ByRole, "dd_SelectUserLIst_ByRole", test);
			click2(dd_SelectUserLIst_ByRole, "Click on Role option.", "Role option should be clicked.", "Role option.",
					"Role option");
			highLightEle(driver, txtBox_UserList, "Userlist textbox", test);

			sendKeys(txtBox_UserList, "Enter valid Role into find textbox.", Constants.role320_ST,
					"Role should be entered and displayed in find textbox", "Role", "Find Textbox");

			highLightEle(driver, labelRecordLimit, "label record limit", test);
			highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);

			click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			click2(dropDownapproverAssignedTo, "Click on Search by dropdown.",
					"<div><b>*</b> Search by dropdown should be clicked.</div><div><b>*</b> 'UserName' and 'Role' options should be displayed.</div>",
					"Serach by dropdown.<div><div><b>*</b> 'UserName and 'Role' options are displayed.</div>",
					"Search By Dropdown");

			highLightEle(driver, dd_SelectUserLIst_ByUser, "dd_SelectUserLIst_ByUser", test);

			click2(dd_SelectUserLIst_ByUser, "Click on UserName option.", "UserName option should be clicked.",
					"UserName option.", "UserName option");

			highLightEle(driver, txtBox_UserList, "Userlist textbox", test);

			sendKeys(txtBox_UserList, "Enter valid UserName into find textbox.", Constants.users320_ST,
					"UserName should be entered and displayed  into find textbox.", "UserName", "Find Textbox");

			highLightEle(driver, labelRecordLimit, "label record limit", test);
			highLightEle(driver, textBoxRecordLimit, "Record limit textbox", test);

			click2(btnApply_UserList, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			waitForElementVisibile(rdo_Button_SelectUserSingle);
			TimeUtil.shortWait();

			click2(rdo_Button_SelectUserSingle, "Click on UserName radio button.",
					"<div><b>*</b> UserName radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>", "Radio button.</div><div><b>*</b> Add button is enabled.</div>", "UserName Radio button");

			highLightEle(driver, btn_cancel, "btn_cancel", test);
			highLightEle(driver, btn_AddSelected_UserSingle, "btn_AddSelected_UserSingle", test);

			click2(btn_Close_User_list, "Click on Close button.",
					"<div><b>*</b> Close button should  be clicked.</div><div><b>*</b> Workflow Selection window should be displayed.</div>",
					"Close button.</div><div><b>*</b> Workflow Selection window is displayed.</div>", "Close button");

			TimeUtil.shortWait();

			click2(rdoAssignToGrpApprover, "Click on Assign to group radio button.",
					"<div><b>*</b> Assign to group radio button should be clicked.</div><div><b>*</b> 'Reviewer/Approver’ Group hyperlink should be displayed.</div>",
					"Assigned to group radio button.</div><div><b>*</b> 'Reviewer/Approver’ Group hyperlink is displayed.</div>",
					"Assign To Group Radio button");

			highLightEle(driver, lblReviewOrApproverGroup, "lblReviewOrApproverGroup", test);
			highLightEle(driver, approverGroupName, "approverGroupName", test);

			click2(approverGroupName, "Click on ‘Reviewer/Approver Group’ hyperlink.",
					"<div><b>*</b> Reviewer/Approver Group’ hyperlink should be clicked.</div><div><b>*</b> User List screen should be displayed.</div>",
					"‘Reviewer/Approver Group’ hyperlink.</div><div><b>*</b> User List screen is displayed.</div>",
					"‘Reviewer/Approver Group’ hyperlink");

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

			click2(btnClosePopUp, "Click on close button.",
					"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> WorkFlow selection screen should be displayed.</div>",
					"Close button.</div><div><b>*</b> WorkFlow selection screen should be displayed.</div>",
					"Close button");
			click2(btnAddApprover, "Click on Add button.",
					"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
					"Add button.</div><div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
					"Add button");

			TimeUtil.shortWait();
			scrollToViewElement(btnPreview);
			highLightEle(driver, btnPreview, "btnPreview", test);

			click2(btnPreview, "Click on preview button.",
					"<div><b>*</b> Preview button should be clicked.</div><div><b>*</b> Document preview should be diplayed.",
					"Preview button.</div><div><b>*</b> Document preview is displayed.</div>", "Preview button");

			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.shortWait();
			highLightEle(driver, documentslistlabel, "Document List Label", test);
			highLightEle(driver, mainDocHyperLink, "mainDocHyperLink", test);

			click2(mainDocHyperLink, "Click on Main Document hyperLink.",
					"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
					"Main Document hyperlink.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
					"Main Document hyperlink");

			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
//			highLightEle(driver, chngHisyHyperLink, "chngHisyHyperLink", test);
//			click(chngHisyHyperLink, "chngHisyHyperLink");
//			TimeUtil.shortWait();
//			scrollDownMethodUsingFor();
//			scrollUpMethodUsingFor();
//			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			highLightEle(driver, btnPreviewClose, "btnPreviewClose", test);

			click2(btnPreviewClose, "Click on Document preview close icon.",
					"<div><b>*</b> Document preview close icon should be clicked.</div><div><b>*</b> Document preview should be closed.</div><div><b>*</b> Document Publish Registration Initiation screen should be displayed.</div>",
					"Document preview button.</div><div><b>*</b> Document preview is closed.</div><div><b>*</b> Document Publish Registration Initiation screen is displayed.</div>",
					"Close(X) icon");

			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			highLightEle(driver, finalSubmitPublish, "finalSubmitPublish", test);

			click2(finalSubmitPublish, "Click Main Document submit button.",
					"<div><b>*</b> Main document Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed.</div>",
					"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit Button");
			TimeUtil.shortWait();
			highLightEle(driver, Esign, "e-sign Textbox", test);
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST_wrt"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
			TimeUtil.shortertWait();
			highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
			click2(EsignProceed, "Click on Proceed button.",
					"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Document Publish Under Publish Documents List screen should be diplayed.</div>",
					"Proceed button.</div>"
							+ "<div><b>*</b> Document Publish Under Publish Documents List screen is displayed.</div>",
					"Proceed button");
			TimeUtil.shortWait();
			click2(groupsubmit, "Click on Group Submit button.",
					"<div><b>*</b> Group Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed.</div>",
					"Group Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Group Submit Button");
			TimeUtil.shortWait();
			highLightEle(driver, Esign, "e-sign Textbox", test);
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST_wrt"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
					
			click2(EsignProceed, "Click on Proceed button.",
					"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be diplayed.</div>",
					"Proceed button.</div>"
							+ "<div><b>*</b> Document Tasks Document List screen is displayed.</div>",
					"Proceed button");

			TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1"));

		}

		// ........................................Publish
		// Approval.......................................................................................................

		public void WorktransferPublish_Registration_Approval_320V(HashMap<String, String> testData)
				throws Throwable {
			TimeUtil.shortWait();
			waitForElementVisibile(docsiQIcon);
			highLightEle(driver, docsiQIcon, "docsiQIcon", test);
			click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
					CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
			highLightEle(driver, docManagerMenu, "document Manager Menu", test);
			click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
					CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");
			highLightEle(driver, transMenu, "Transaction Menu", test);
			click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
					CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");
			highLightEle(driver, myTasklabel, "MyTask Label", test);
			click2(myTasklabel, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
					CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
			switchToBodyFrame(driver);
			highLightEle(driver, labelMyTask, "MyTask Label", test);
			highLightEle(driver, labelDocumentTasks, "Document Tasks Label", test);
			click2(labelDocumentTasks, "Click on Document Task.", CommonStrings.DocumentTaskMenu_AC.getValue(),
					CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Tasks");
			highLightEle(driver, documentTasksDocumentListlabel, "Document Tasks Document List Label", test);
			highLightEle(driver, clientsearchbutton, "Search this page icon", test);
			click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			
			String uniquecode = PR_Request_100MB_Uploaddocument_320.mainDocUniqueCode;
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					uniquecode ,
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based onthe search criteria.</div>",
					"Uniquecode.</div>",
					"Search this page textbox");
			highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);

			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
			click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
					CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");

			highLightEle(driver, labelRecordsPerPage, "RecordsPerPage", test);
			highLightEle(driver, textboxRecordPerPage, "textBox RecordsPerPage", test);
			highLightEle(driver, labelpageNo, "PageNo", test);
			highLightEle(driver, textboxPageNo, "TextBox PageNo", test);
			highLightEle(driver, labelSearchBy, "SearchBy Label", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
					CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

			highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);
			highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);
			highLightEle(driver, ddAppDocTitle, "Doc. Title Dropdown", test);
			highLightEle(driver, ddAppInitiatedBetween, "Initiated Between Dropdown", test);
			highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);

			click2(dropdowndAppTopRecords, "Click on Top250Recordsoption.", CommonStrings.Top250Records_AC.getValue(),
					CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");

			highLightEle(driver, buttonApplyApp, "Apply button", test);

			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");

			highLightEle(driver, labelSearchBy, "SearchBy Label", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
					CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

			highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);

			click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
					"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
					"Doc. Unique code option.</div><div><b>*</b> Doc. Unique Code textbox is displayed.",
					"Doc. Unique Code");

			highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);

			sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Unique Code' textbox.",uniquecode ,
					"Unique Code should be entered into 'Uniquecode' textbox and it should be displayed in a textbox.",
					"Doc. Unique Code.", "Doc. Unique Code Textbox");

			highLightEle(driver, buttonApplyApp, "Apply button", test);

			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");

			highLightEle(driver, labelSearchBy, "SearchBy Label", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
					CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

			highLightEle(driver, ddAppDocTitle, "Document Title", test);

			click2(ddAppDocTitle, "Click on Doc. Title option.",
					"<div><b>*</b> Doc. title optionshould be clicked </div>"
							+ "<div><b>*</b> Doc. Title textbox should be displayed.</div>",
					"Doc. Title option,</div><div><b>*</b> Doc. Title textbox is displayed.", "Doc. Title");

			highLightEle(driver, txtLikeDocTitle, "Document title Textbox", test);

			sendKeys(txtLikeDocTitle, "Enter valid Document Title into 'Doc. Title' textbox.",testData.get("docTitle") ,
					"Doc. Title should be entered into 'Doc. Title' textbox and it should be displayed in a textbox.",
					"Doc. Title.", "Doc. Title Textbox");

			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, btnTotalRecord, "Total Records Count icon", test);

			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");

			highLightEle(driver, labelSearchBy, "SearchBy Label", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
					CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

			click2(initiatedbetweenlabel, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
					CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between");

			highLightEle(driver, iconCalender, "Calender Icon", test);

			click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
					CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");

			selectDateInitiatedBtwn(btnApplyCal);
			highLightEle(driver, btnApplyApp, "Apply button", test);

			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");

			highLightEle(driver, labelSearchBy, "SearchBy Label", test);
			highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
					CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");

			highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);

			click2(ddAppDocUniqCode, "Click on Doc. Unique Code Option.",
					"<div><b>*</b> Doc. Unique Code option should be cliked.</div><div><b>*</b> Doc. Unique Code textbox should be displayed.",
					"Doc. Unique Code label and Doc. Unique Code textbox is displayed.", "Doc. Unique Code");

			highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);

			sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Doc. Uniquecode' textbox.",uniquecode,
					"Doc. Unique Code should be entered into 'Doc. Unique Code' textbox and it should be displayed in a textbox.",
					"Doc. Unique Code.", "Doc. Unique Code Textbox");

			highLightEle(driver, buttonApplyApp, "Apply button", test);

			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.", CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Count icon");

			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");

			highLightEle(driver, selectingDocument, "Selecting Document", test);
			click2(selectingDocument, "Click on 'Doc. Unique Code value.",
					"<div><b>*</b> Doc. Unique Code value should be clicked.</div><div><b>*</b> Document publish under Approval Documents list screen should be displayed.</div>",
					"Doc. Unique Code value.</div><div><b>*</b> Document publish under Approval Documents list screen is displayed.</div>",
					"Doc. Unique Code value.");

			highLightEle(driver, titleHeading, "Title Heading", test);
			highLightEle(driver, labelUniqCode, labelUniqCode.getText(), test);
			highLightEle(driver, labelDocumentTitle2, labelDocumentTitle2.getText(), test);
			highLightEle(driver, labelVersionNumber, labelVersionNumber.getText(), test);
			highLightEle(driver, labelVersionType, labelVersionType.getText(), test);
			highLightEle(driver, labelTargetDate, labelTargetDate.getText(), test);
			highLightEle(driver, labelCompltAuditTrails, "Complete AuditTrails Label", test);
			highLightEle(driver, labelSelectall, "Select All", test);
			highLightEle(driver, selectingDocument, selectingDocument.getText(), test);
			highLightEle(driver, slectingSecondDoc, slectingSecondDoc.getText(), test);
			highLightEle(driver, labelDecision, "Decision Label", test);
			highLightEle(driver, radiobuttonApprove, "Approve Radio button", test);
			highLightEle(driver, radiobuttonReturn, "Return Radio button", test);

			click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
					CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
			highLightEle(driver, labelReasonsOrRemarks, "ReasonsOrRemarks Label", test);
			highLightEle(driver, textboxResonsOrRemarks, "ResonsOrRemarks Textbox", test);
			highLightEle(driver, linkAdd, "linkAdd", test);
			click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
					CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
			highLightEle(driver, labelStandReasonsOrRemarks, "Standard ReasonsOrRemarks Label", test);
			highLightEle(driver, buttonSearchIcon, "SearchIcon button", test);
			highLightEle(driver, buttonCloseApproval, "Approval Close button", test);
			highLightEle(driver, labelResonsOrRemarksStandReasonsOrRemarks,
					labelResonsOrRemarksStandReasonsOrRemarks.getText(), test);
			click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			TimeUtil.shortWait();
			sendKeys(textSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.",testData.get("approved") ,
					"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
					"Remarks/Reasons.</div>","Search This Page Textbox");
			highLightEle(driver, labelapproved, "Approved Radio button", test);
			click2(approvedradiobutton, "Click on Approve radio button.", CommonStrings.Approvebutton_AC.getValue(),
					CommonStrings.Approvebutton_AR.getValue(), "Approve Radio button");
			highLightEle(driver, buttonRemarksCancel, "Remarks Cancel button", test);
			highLightEle(driver, buttonAddRemarks, "AddRemarks button", test);
			click2(buttonAddRemarks, "Click on Add button.",
					"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>",
					"Add button.</div><div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>",
					"Add button");
			highLightEle(driver, buttonSubmitt, "Submitt button", test);

			click2(buttonSubmitt, "Click Submit button",
					"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed.</div>",
					"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit Button");
			TimeUtil.shortWait();
			highLightEle(driver, Esign, "e-sign Textbox", test);
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Approverpwd_ST"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
			highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
			click2(EsignProceed, "Click on Proceed button.",
					"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Publish Registration Approved along with Unique Code and Done button.</div>",
					"Proceed button.</div>"
							+ "<div><b>*</b> Confirmation Message is displayed as Document Publish Registration Approved along with Unique Code and Done button.</div>",
					"Proceed button");
			TimeUtil.mediumWait();

			// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
			TimeUtil.shortWait();
			Confirmationmsg2(labelconfirmation, Confirmationtext);

			highLightEle(driver, buttonDonePopUpRevision, "Done button", test);

			click2(buttonDonePopUpRevision, "Click on Done button",
					"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
					"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
					"Done button");

		}

	}

