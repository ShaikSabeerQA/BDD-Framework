package com.Automation.Pages.CompleteAuditTrails;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.TimeUtil;

public class Complete_Audit_Trails_Validation extends ActionEngine {
	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::tr[3]/td[1]")
	WebElement annexureUniqueCode;
	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	@FindBy(xpath = "//a[@class='sub-menu' and text()='Reports']")
	WebElement reportsmenu;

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

	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]")
	WebElement lblExistingversiondocument;

	@FindBy(xpath = "//label[contains(text(),'Existing Version Document')]/following-sibling::span")
	WebElement valExistingversiondocument;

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
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lblDocVerNumAT;

	// Document Version Number value audit trail
	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]/following-sibling::span")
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
	@FindBy(xpath = "(//input[@id='RepoDomainCls_0__RepDomainId']/parent::td)[1]")
	WebElement valDepartmentAuditTrails;

	// lable no of copies
	@FindBy(xpath = "(//th[text()='Department'])[1]/following-sibling::th")
	WebElement lblnoOfCopiesAuditTrails;

	// value no of copies
	@FindBy(xpath = "//input[@id='DocumentPublishRepoDomainCls_0_NoCopies']/parent::td")
	WebElement valnoOfCopiesAuditTrails;

	// lable allow to view
	@FindBy(xpath = "(//th[text()='Department'])[1]/following-sibling::th[2]")
	WebElement lblAllowToViewAuditTrails;

	// value allow to view
	@FindBy(xpath = "(//input[@id='RepoDomainCls_0__AllowtoView']/parent::td)[1]")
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

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]")
	WebElement lblDocumentwritertaskesigndby;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]/following-sibling::span")
	WebElement valDocumentwritertaskesigndby;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]")
	WebElement lblDocumentwritertaskesigndon;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]/following-sibling::span")
	WebElement valDocumentwritertaskesigndon;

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

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]")
	WebElement approvalAssignedTPublabel;

	// label approval assigned to
	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[3]/following-sibling::span")
	WebElement valApprovalAssignedTPub;

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[2]/following-sibling::span")
	WebElement approvalAssignedTPubval;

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

	@FindBy(id = "DMS_Document Manager_Reports_MENU0008")
	WebElement completeaudittrailsmenu;

	@FindBy(xpath = "//span[text()='Main Documents']/parent::span")
	WebElement maindocumentlistlbl;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement clientsearchbutton;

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

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//span[@class='select2-results']/ul/li[text()='Document Unique Code']")
	WebElement ddAppDocUniqCode;

	@FindBy(xpath = "//li[text()='Unique Code']")
	WebElement ddAppDocUniqCode2;

	// drop down by Doc. Title
	@FindBy(xpath = "//span[@class='select2-results']/ul/li[text()='Document Title']")
	WebElement ddAppDocTitle;

	// drop down by Initiated Between
	@FindBy(xpath = "//span[@class='select2-results']/ul/li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;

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

	@FindBy(xpath = "//th[text()='Document Unique Code']")
	WebElement docucodelbl;

	@FindBy(xpath = "//th[text()='Document Title']")
	WebElement doctitlelbl;

	@FindBy(xpath = "//th[text()='Multi Doc Type']")
	WebElement mulcodtypelbl;

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = "//tr[@class='click-row odd']/td[1]")
	WebElement slectingSecondDoc;

	@FindBy(xpath = "//span[text()='Document List']")
	WebElement documentlists;

	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]")
	WebElement fileattachment;

	@FindBy(xpath = "//label[contains(text(),'File Attachment(s) If Any')]/following-sibling::span")
	WebElement fileattachmenthyperlink;

	@FindBy(xpath = "//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6")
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

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[3]")
	WebElement lblProgressReport3;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement completeauditlbl;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[3]")
	WebElement remarkstext;

//		@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]")
//		WebElement margins;
//
//		@FindBy(xpath = "//label[text()='Top:']")
//		WebElement top;
//
//		@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]")
//		WebElement margins;
//
//		@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]")
//		WebElement margins;
//
//		@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]")
//		WebElement margins;
//
//		@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]")
//		WebElement margins;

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

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]")
	WebElement lblApprovedpublish;

	@FindBy(xpath = "(//p[@id='status-message-1-1'])[2]")
	WebElement approvedpublishlabel;

	@FindBy(xpath = "(//p[@id='approve-date-1-1'])[2]")
	WebElement approvedpublishvalue;

	@FindBy(xpath = "(//p[@id='approve-date-1-1'])[2]")
	WebElement approvedpublishdatevalue;

	@FindBy(xpath = "(//span[@id='event-text-1-1'])[2]")
	WebElement approvedpublishremarksreasons;

	@FindBy(xpath = "(//p[@id='progress-reports-1-1'])[2]")
	WebElement approvedpublishremarksreasonsvalue;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[1]")
	WebElement valApprovedpublish;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[2]")
	WebElement lbldateApprovedpublish;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::span")
	WebElement lblremarksreasonspublish;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::span/following-sibling::p")
	WebElement valremarksreasonspublish;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]")
	WebElement lblApproved_By2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[1]")
	WebElement valApproved_By2;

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

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[1]")
	WebElement lblapprove1assignto;

	@FindBy(xpath = "(//label[contains(text(),'Approver-1 Assigned To')])[1]/following-sibling::span")
	WebElement valapprove1assignto;

	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[contains(text(),'No. of Approvals Required:')])[1]")
	WebElement lblApproveStatus1;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[contains(text(),'No. of Approvals Required:')])[1]/following-sibling::span")
	WebElement lblApproveStatus2;

	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[contains(text(),'No. of Approvals Required:')])[2]")
	WebElement lblApproveStatus3;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[contains(text(),'No. of Approvals Required:')])[2]/following-sibling::span")
	WebElement lblApproveStatus4;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[contains(text(),'No. of Approvals Required:')])[3]")
	WebElement lblApproveStatus5;

	// Approve Status label audit trail
	@FindBy(xpath = "(//span[@class='approve-status-span']/parent::span[contains(text(),'No. of Approvals Required:')])[3]/following-sibling::span")
	WebElement lblApproveStatus6;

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

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[3]")
	WebElement lblProgressReport2;

	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])[1]")
	WebElement lblDepartment;

	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])[1]/following-sibling::span")
	WebElement valDepartment;

	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])[2]")
	WebElement departmentlabel;

	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])[2]/following-sibling::span")
	WebElement departmentvalue;

	@FindBy(xpath = "(//th[text()='Department'])[1]/following-sibling::th[1]")
	WebElement lblNoofcopies;

	@FindBy(xpath = "//input[@id='PreparationRepoDomainCls_0_NoCopies']/parent::td")
	WebElement valNoofcopies;

	@FindBy(xpath = "(//th[text()='Department'])[1]/following-sibling::th[2]")
	WebElement lblAllowtoview;

	@FindBy(xpath = "//input[@id='RepoDomainCls_0__AllowtoView']/parent::td[1]")
	WebElement valAllowtoview;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[6]/a")
	WebElement hyperLinkViewAssociate;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[6]/a")
	WebElement hyperLinkViewMain;

	@FindBy(id = "btnClientSearch")
	WebElement buttonClientSearch;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement textboxClientSearch;

	// advanced search button
	@FindBy(id = "btnAdvSearch")
	WebElement buttonAdvancedSearch;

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

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropdowndAppTopRecords;

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement buttonApplyApp;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Document Title']")
	WebElement documentTitlelabel;

	@FindBy(id = "SrhDescription")
	WebElement documentTitletextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[text()='Initiated Between']")
	WebElement initiatedbetweenlabel;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	public void CompleteAuditTrails(HashMap<String, String> testData)
//	(String docUniqCode, String documenttitle, String annexuredoc,
//			String annexuredoctitle)
					throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagermenuReportmenu_AC.getValue(),
				CommonStrings.DocumentManagermenuReportMenu_AR.getValue(), "document Manager Menu");
		highLightEle(driver, reportsmenu, "Reports menu", test);
		click2(reportsmenu, "Click on Reports Menu.", CommonStrings.ReportMenu_AC.getValue(),
				CommonStrings.ReportMenu_AR.getValue(), "Reports Menu");
		highLightEle(driver, completeaudittrailsmenu, "Complete Audit Trails menu", test);
		click2(completeaudittrailsmenu, "Click on Complete Audit Trails Menu.",
				CommonStrings.CompleteAuditTrailsMenu_AC.getValue(),
				CommonStrings.CompleteAuditTrailsMenu_AR.getValue(), "Complete Audit Trails Menu");
		switchToBodyFrame(driver);

//		String unique_Code = DocumentRevision_DocPreparationRequestReg.mainDocUniqueCode;
//		String uniquecode = unique_Code.substring(0, unique_Code.length() - 4);
		String uniquecode = "";


		if (txtBxSearchThisPage.isDisplayed()) {
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					uniquecode,
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Uniquecode.</div>", "Search this page textbox");
		} else {
			click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
					uniquecode,
					"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
					"Uniquecode.</div>", "Search this page textbox");
		}
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);

		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");

//		click2(btnAdvancedSearch, "Enter valid data in the ‘Search This Page’ text box.",
//				"Valid data should be entered into the Search this text box and Records should be displayed based on the search criteria.",
//				"entered invalid data into the Search this page text box and ’No Data Available in Table’ is displayed.");

//		click(btnAdvancedSearch, "Click on Advanced search icon");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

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

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completeAuditsearchByDropdown_AC.getValue(),
				CommonStrings.completeAuditsearchByDropdown_AR.getValue(), "Search By Dropdown");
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

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completeAuditsearchByDropdown_AC.getValue(),
				CommonStrings.completeAuditsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);

		click2(ddAppDocUniqCode, "Click on Doc. UniqueCode option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Document Unique Code");

		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);

		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Uniquecode' textbox.", uniquecode,
				"Unique Code should be entered into 'Uniquecode' textbox and it should be displayed in a textbox.",
				"Unique Code.", "Document unique Code Textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completeAuditsearchByDropdown_AC.getValue(),
				CommonStrings.completeAuditsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocTitle, "Document Title", test);

		click2(ddAppDocTitle, "Click on Document Title option.",
				"<div><b>*</b> Document title optionshould be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");

		highLightEle(driver, txtLikeDocTitle, "Document title Textbox", test);

		sendKeys(txtLikeDocTitle, "Enter valid Document Title into 'Document title' textbox.", "checkingsubmitmain1%",
				"Document Title should be entered into'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document TitleTextbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records Count icon", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completeAuditsearchByDropdown_AC.getValue(),
				CommonStrings.completeAuditsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(initiatedbetweenlabel, "Click on InitiatedBetween option.", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initiated Between");

		highLightEle(driver, iconCalender, "Calender Icon", test);

		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");

		selectDateInitiatedBtwn(btnApplyCal);
		highLightEle(driver, btnApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completeAuditsearchByDropdown_AC.getValue(),
				CommonStrings.completeAuditsearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocUniqCode, "Doc. Unique Code Dropdown", test);

		click2(ddAppDocUniqCode, "Click on Doc. UniqueCode Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code label and Uniquecodetextbox is displayed.", "Document Unique Code");

		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);

		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Uniquecode' textbox.", uniquecode,
				"Unique Code should be entered into 'Uniquecode' textbox and it should be displayed in a textbox.",
				"Unique Code.", "Document Unique Code Textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");

		highLightEle(driver, docucodelbl, "Document Uniquecode Label", test);
		highLightEle(driver, doctitlelbl, "Document Title Label", test);
		highLightEle(driver, mulcodtypelbl, "Multy Docu Type", test);

		highLightEle(driver, slectingSecondDoc, slectingSecondDoc.getText(), test);

		click2(slectingSecondDoc, "Click on Document unique Code.",
				"<div><b>*</b> Document Unique Code should be clicked.</div><div><b>*</b> Document List screen should be displayed.</div>",
				"Document Unique Code.</div><div><b>*</b> Document List screen is displayed.</div>",
				"Document Unique Code");
		String AnnexureUniqueCode = annexureUniqueCode.getText();

		highLightEle(driver, documentlists, "Documents List", test);

		highLightEle(driver, buttonClientSearch, "Client Search button", test);
		click2(buttonClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Uniquecode.</div>", "Search this page textbox");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");

//		click2(btnAdvancedSearch, "Enter valid data in the ‘Search This Page’ text box.",
//				"Valid data should be entered into the Search this text box and Records should be displayed based on the search criteria.",
//				"entered invalid data into the Search this page text box and ’No Data Available in Table’ is displayed.");

//		click(btnAdvancedSearch, "Click on Advanced search icon");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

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

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completesearchByDropdown_AC.getValue(),
				CommonStrings.completesearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);
		highLightEle(driver, ddAppDocUniqCode2, "Doc. Unique Code Dropdown", test);
		highLightEle(driver, documentTitlelabel, "Doc. Title Dropdown", test);
//		highLightEle(driver, ddAppInitiatedBetween, "Initiated Between Dropdown", test);
		highLightEle(driver, dropdowndAppTopRecords, "Top250Records Dropdown", test);

		click2(dropdowndAppTopRecords, "Click on Top250Recordsoption.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completesearchByDropdown_AC.getValue(),
				CommonStrings.completesearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocUniqCode2, "Doc. Unique Code Dropdown", test);

		click2(ddAppDocUniqCode2, "Click on Doc. UniqueCode option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Document Unique Code");

		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);

		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Uniquecode' textbox.", uniquecode,
				"Unique Code should be entered into 'Uniquecode' textbox and it should be displayed in a textbox.",
				"Unique Code.", "Document unique Code Textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completesearchByDropdown_AC.getValue(),
				CommonStrings.completesearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, documentTitlelabel, "Document Title", test);

		click2(documentTitlelabel, "Click on Document Title option.",
				"<div><b>*</b> Document title optionshould be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");

		highLightEle(driver, documentTitletextbox, "Document title Textbox", test);

		sendKeys(documentTitletextbox, "Enter valid Document Title into 'Document title' textbox.",testData.get("documenttitle"+"%"),
				"Document Title should be entered into'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document TitleTextbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completesearchByDropdown_AC.getValue(),
				CommonStrings.completesearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocUniqCode2, "Doc. Unique Code Dropdown", test);

		click2(ddAppDocUniqCode2, "Click on Doc. UniqueCode Option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code label and Uniquecodetextbox is displayed.", "Document Unique Code");

		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);

		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Uniquecode' textbox.", uniquecode,
				"Unique Code should be entered into 'Uniquecode' textbox and it should be displayed in a textbox.",
				"Unique Code.", "Document Unique Code Textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		highLightEle(driver, slectingSecondDoc, "Click on Unique Code value.", test);
		click2(slectingSecondDoc, "Click on Unique Code value.",
				"<div><b>*</b> Unique Code value should be clicked.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
				"Unique Code Value.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Unique Code value");
		highLightEle(driver, completeauditlbl, "Complete Audit Trails - Audit Trails Label", test);
//		click(completeauditlbl, "Complete Audit Trails - Audit Trails");
		highLightEle(driver, lblPrepRequest, "lblPrepRequest", test);
		highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
		highLightEle(driver, lblRegValue, "lblRegValue", test);
		highLightEle(driver, lblDocTypeAT, "lblDocTypeAT", test);
		highLightEle(driver, valDocTypeAT, valDocTypeAT.getText(), test);
		verifyExactCaption(valDocTypeAT, testData.get("docType"),testData.get("docType") );
		highLightEle(driver, lblDeptTypeAT, "lblDeptTypeAT", test);
		highLightEle(driver, valDeptTypeAT, valDeptTypeAT.getText(), test);
		verifyExactCaption(valDeptTypeAT, testData.get("deptType"),testData.get("deptType") );
		highLightEle(driver, lblDocRepoORSEcAT, "lblDocRepoORSEcAT", test);
		highLightEle(driver, valDocRepoORSEcAT, valDocRepoORSEcAT.getText(), test);
		verifyExactCaption(valDocRepoORSEcAT, testData.get("documentRepository"),testData.get("documentRepository") );
		highLightEle(driver, lblDeptNameAT, "lblDeptNameAT", test);
		highLightEle(driver, valDeptNameAT, valDeptNameAT.getText(), test);
		verifyExactCaption(valDeptNameAT, testData.get("deptName"),testData.get("deptName") );
		highLightEle(driver, lblDocVerTypeAT, "lblDocVerTypeAT", test);
		highLightEle(driver, valDocVerTypeAT, valDocVerTypeAT.getText(), test);
		verifyExactCaption(valDocVerTypeAT, testData.get("docVersionType"),testData.get("docVersionType") );
		highLightEle(driver, lblIniDocTitleAT, "lblIniDocTitleAT", test);
		highLightEle(driver, valIniDocTitleAT, valIniDocTitleAT.getText(), test);
		verifyExactCaption(valIniDocTitleAT, testData.get("iniDocTitle"),testData.get("iniDocTitle") );
		highLightEle(driver, lblFinalDocTitleAT, "lblFinalDocTitleAT", test);
		highLightEle(driver, valFinalDocTitleAT, valFinalDocTitleAT.getText(), test);
		verifyExactCaption(valFinalDocTitleAT, testData.get("finalDocTitle"),testData.get("finalDocTitle") );
		highLightEle(driver, lblUniqCodeDefAT, "lblUniqCodeDefAT", test);
		highLightEle(driver, valUniqCodeDefAT, valUniqCodeDefAT.getText(), test);
		verifyExactCaption(valUniqCodeDefAT, testData.get("uniqCodeDef"),testData.get("uniqCodeDef") );
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", lblDocBaseCodeAT);
		highLightEle(driver, lblDocBaseCodeAT, "lblDocBaseCodeAT", test);
		highLightEle(driver, valDocBaseCodeAT, valDocBaseCodeAT.getText(), test);
		verifyExactCaption(valDocBaseCodeAT, testData.get("docBaseCode"),testData.get("docBaseCode") );
		highLightEle(driver, lbldocUniqCodeAT, "lbldocUniqCodeAT", test);
		highLightEle(driver, valdocUniqCodeAT, valdocUniqCodeAT.getText(), test);
		verifyExactCaption(valdocUniqCodeAT, testData.get("docUniqCode"),testData.get("docUniqCode") );
		highLightEle(driver, lblDocVerNumAT, "lblDocVerNumAT", test);
		highLightEle(driver, valDocVerNumAT, valDocVerNumAT.getText(), test);
		verifyExactCaption(valDocVerNumAT, testData.get("docVersionNum"),testData.get("docVersionNum") );
		highLightEle(driver, lblChangrCntrlNum, "lblChangrCntrlNum", test);
		highLightEle(driver, valChangrCntrlNum, valChangrCntrlNum.getText(), test);
		verifyExactCaption(valChangrCntrlNum, testData.get("chngCntrlNum"),testData.get("chngCntrlNum") );
		js.executeScript("arguments[0].scrollIntoView();", valapprove1assignto);

		highLightEle(driver, lblapprove1assignto, "Approver-1 Assign To", test);
		highLightEle(driver, valapprove1assignto, valapprove1assignto.getText(), test);
		verifyExactCaption(valapprove1assignto, testData.get("approveAssinedTo"),testData.get("approveAssinedTo") );
//		highLightEle(driver, fileattachment, "File Attachment(s) If Any", test);
//		highLightEle(driver, fileattachmenthyperlink, "File Attachment Hyperlink", test);
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView();", lblFinalStatusRe_initiate1);
		highLightEle(driver, lblFinalStatusRe_initiate1, "lblFinalStatusRe_initiate1", test);
		highLightEle(driver, lblEventsRe_initiate, "lblEventsRe_initiate", test);
		highLightEle(driver, lblInitiatedRe_initiate, "lblInitiatedRe_initiate", test);
		verifyExactCaption(lblInitiatedRe_initiate, testData.get("initiated"),testData.get("initiated") );
		highLightEle(driver, lblinitiatorRe_initiate, "lblinitiatorRe_initiate", test);
		verifyExactCaption(lblinitiatorRe_initiate, testData.get("initiator"),testData.get("initiator") );
		highLightEle(driver, lblDate, "lblDate", test);
		verifyExactCaption(lblinitiatorRe_initiate, testData.get("initiator"),testData.get("initiator") );
		highLightEle(driver, lblRemarks_ReasonsRe_initiate, "lblRemarks_ReasonsRe_initiate", test);
		highLightEle(driver, remarkstext, remarkstext.getText(), test);
		verifyExactCaption(remarkstext, testData.get("initiatorSugg"),testData.get("initiatorSugg") );
		highLightEle(driver, lblApproved_1, "lblApproved_1", test);
		verifyExactCaption(lblApproved_1, testData.get("approved"),testData.get("approved") );
		highLightEle(driver, lblApproved_By1, "lblApproved_By1", test);
		verifyExactCaption(lblApproved_By1, testData.get("approver"),testData.get("approver") );
		highLightEle(driver, lblTime_approved1, "lblTime_approved1", test);
		verifyExactCaption(lblTime_approved1, testData.get("approver"),testData.get("approver") );
		highLightEle(driver, lblRemarks_Approved1, "lblRemarks_Approved1", test);
		highLightEle(driver, lblsugg_approved, "lblsugg_approved", test);
		verifyExactCaption(remarkstext, testData.get("approverSugg"),testData.get("approverSugg"));
		highLightEle(driver, lblApproveStatus1, "lblApproveStatus1", test);
		verifyExactCaption(lblApproveStatus1, testData.get("approveStatus1"),testData.get("approveStatus1"));
		highLightEle(driver, lblApproveStatus2, "lblApproveStatus2", test);
		verifyExactCaption(lblApproveStatus2, testData.get("approveStatus2"),testData.get("approveStatus2"));
		highLightEle(driver, lblPreparationAuditTrails, "Preparation auditTrails", test);
		js.executeScript("arguments[0].scrollIntoView();", valuniqCodeAuditTrails);

		highLightEle(driver, lblrevisionNum, "lblrevisionNum", test);
		highLightEle(driver, lblRegistration, "lblRegistration", test);
		highLightEle(driver, lbluniqCodeAuditTrails, "lbluniqCodeAuditTrails", test);
		highLightEle(driver, valuniqCodeAuditTrails, "valuniqCodeAuditTrails", test);
		verifyExactCaption(valuniqCodeAuditTrails, testData.get("uniqCode"),testData.get("uniqCode"));
		highLightEle(driver, lblDocTitleAuditTrails, "lblDocTitleAuditTrails", test);
		highLightEle(driver, valDocTitleAuditTrails, "valDocTitleAuditTrails", test);
		verifyExactCaption(valDocTitleAuditTrails, testData.get("docTitle"),testData.get("docTitle"));
		highLightEle(driver, lblChnageControlNumAuditTrails, "lblChnageControlNumAuditTrails", test);
		highLightEle(driver, valChnageControlNumAuditTrails, "valChnageControlNumAuditTrails", test);
		verifyExactCaption(valChnageControlNumAuditTrails, testData.get("chngCntrlNum"),testData.get("chngCntrlNum"));
		highLightEle(driver, lblDistDeptAuditTrails, "lblDistDeptAuditTrails", test);
		highLightEle(driver, valDistDeptAuditTrails, "valDistDeptAuditTrails", test);
		verifyExactCaption(valDistDeptAuditTrails, testData.get("distDepartment"),testData.get("distDepartment"));
		highLightEle(driver, lblDepartment, "Department Label", test);
		highLightEle(driver, valDepartment, valDepartment.getText(), test);
		verifyExactCaption(valDepartment, testData.get("department"),testData.get("department"));
		highLightEle(driver, lblNoofcopies, "No. Of Copies Label", test);
		highLightEle(driver, valNoofcopies, valNoofcopies.getText(), test);
		verifyExactCaption(valNoofcopies, testData.get("noOfCopies"),testData.get("noOfCopies"));
		highLightEle(driver, lblAllowtoview, "Allow To View Label", test);
		highLightEle(driver, valAllowtoview, valAllowtoview.getText(), test);
		verifyExactCaption(valAllowtoview, testData.get("allowToView"),testData.get("allowToView"));
		highLightEle(driver, lblMarginsAuditTrails, "lblMarginsAuditTrails", test);
		highLightEle(driver, lblTopAuditTrails, "lblTopAuditTrails", test);
		highLightEle(driver, valTopAuditTrails, "valTopAuditTrails", test);
		verifyExactCaption(valTopAuditTrails, testData.get("top"),testData.get("top"));
		highLightEle(driver, lblBottomAuditTrails, "lblBottomAuditTrails", test);
		highLightEle(driver, valBottomAuditTrails, "valBottomAuditTrails", test);
		verifyExactCaption(valBottomAuditTrails, testData.get("bottom"),testData.get("bottom"));
		highLightEle(driver, lblLeftAuditTrails, "lblLeftAuditTrails", test);
		highLightEle(driver, valLeftAuditTrails, "valLeftAuditTrails", test);
		verifyExactCaption(valLeftAuditTrails, testData.get("left"),testData.get("left"));
		highLightEle(driver, lblRightAuditTrails, "lblRightAuditTrails", test);
		highLightEle(driver, valRightAuditTrails, "valRightAuditTrails", test);
		verifyExactCaption(valRightAuditTrails, testData.get("right"),testData.get("right"));
		highLightEle(driver, lblHeadFromTopAuditTrails, "lblHeadFromTopAuditTrails", test);
		highLightEle(driver, valHeadFromTopAuditTrails, "valHeadFromTopAuditTrails", test);
		verifyExactCaption(valHeadFromTopAuditTrails, testData.get("header"),testData.get("header"));
		js.executeScript("arguments[0].scrollIntoView();", valFooterFromBottomAuditTrails);
		highLightEle(driver, lblfooterFromBottomAuditTrails, "lblfooterFromBottomAuditTrails", test);
		highLightEle(driver, valFooterFromBottomAuditTrails, "valFooterFromBottomAuditTrails", test);
		verifyExactCaption(valFooterFromBottomAuditTrails, testData.get("footer"),testData.get("footer"));
		highLightEle(driver, lblPageSizeAuditTrails, "lblPageSizeAuditTrails", test);
		highLightEle(driver, valPazeSizeAuditTrails, "valPazeSizeAuditTrails", test);
		verifyExactCaption(valPazeSizeAuditTrails, testData.get("pageSize"),testData.get("pageSize"));
		highLightEle(driver, lblWorkFlowAuditTrails, "lblWorkFlowAuditTrails", test);
		highLightEle(driver, valWorkFlowAuditTrails, valWorkFlowAuditTrails.getText(), test);
		verifyExactCaption(valWorkFlowAuditTrails, testData.get("workFlow"),testData.get("workFlow"));
		JavascriptExecutor js0 = (JavascriptExecutor) driver;
		js0.executeScript("arguments[0].scrollIntoView();", lblApprovalAssignedTo);
		highLightEle(driver, lblApprovalAssignedTo, "lblExternalDocAuditTrails", test);
		highLightEle(driver, valApprovalAssignedTo, "valApprovalAssignedTo", test);
		highLightEle(driver, lblFormatAuditTrails, "lblFormatAuditTrails", test);
		highLightEle(driver, valFormatAuditTrails, "valFormatAuditTrails", test);
		click2(valFormatAuditTrails, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked.</div><div><b>*</b> Format Preview should be displayed.</div>",
				"Format hyperlink</div><div><b>*</b> Format Preview is displayed.</div>", "Format hyperlink");
		TimeUtil.mediumWait();
		click2(btnCloseFormat, "Click on Format Close(X) icon.",
				"<div><b>*</b> Format Close(X) icon should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.",
				"Format Close(X) icon.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
				"Format Close(X) icon");
		highLightEle(driver, lblExternalDocAuditTrails, "lblExternalDocAuditTrails", test);
		highLightEle(driver, valExternalDocAuditTrails, "valExternalDocAuditTrails", test);
		click2(valExternalDocAuditTrails, "Click on External Document View hyperlink.",
				"<div><b>*</b> External Document View hyperlink should be clicked.</div><div><b>*</b> Document preview should be displayed.</div>",
				"External Document View hyperlink.</div><div><b>*</b> Document preview is displayed.</div>",
				"External Document View hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, mainDocHyperLink, "mainDocHyperLink", test);
		click2(mainDocHyperLink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();

//		highLightEle(driver, chngHisyHyperLink, "chngHisyHyperLink", test);
//		click(chngHisyHyperLink, "chngHisyHyperLink");
		click2(chngHisyHyperLink, "Click on Change History hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Change History preview should be displayed.</div>",
				"Change History hyperlink.</div><div><b>*</b> Change History preview is displayed.</div>",
				"Change History hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingForSmallDoc();
		scrollUpMethodUsingForSmallDoc();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
				"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
				"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
				"Preview close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, lblDocumentwritertaskesigndby, "Document writer Tasks e-signed By", test);
		highLightEle(driver, valDocumentwritertaskesigndby, valDocumentwritertaskesigndby.getText(), test);
		verifyExactCaption(valDocumentwritertaskesigndby, testData.get("esignedBy"),testData.get("esignedBy"));
		highLightEle(driver, lblDocumentwritertaskesigndon, "Document writer Tasks e-signed On", test);
		highLightEle(driver, valDocumentwritertaskesigndon, valDocumentwritertaskesigndon.getText(), test);
		verifyExactCaption(valDocumentwritertaskesigndon, testData.get("signedOn"),testData.get("signedOn"));
		highLightEle(driver, lblFinalStatusRe_initiate2, "lblFinalStatusRe_initiate2", test);
		highLightEle(driver, lblEventsRe_initiate2, "lblEventsRe_initiate2", test);
		highLightEle(driver, lblInitiatedRe_initiate2, "lblInitiatedRe_initiate2", test);
		verifyExactCaption(lblInitiatedRe_initiate2, testData.get("initiated"),testData.get("initiated"));
		highLightEle(driver, lblinitiatorRe_initiate2, "lblinitiatorRe_initiate2", test);
		verifyExactCaption(lblinitiatorRe_initiate2, testData.get("initiator"),testData.get("initiator"));
		highLightEle(driver, lblDate2, "lblDate2", test);
		highLightEle(driver, lblRemarks_ReasonsRe_initiate2, "lblRemarks_ReasonsRe_initiate2", test);
		verifyExactCaption(lblinitiatorRe_initiate2, testData.get("initiatorSugg"),testData.get("initiatorSugg"));
		highLightEle(driver, lblProgressReport2, "lblProgressReport2", test);
		JavascriptExecutor js4 = (JavascriptExecutor) driver;
		js4.executeScript("arguments[0].scrollIntoView();", lblApproved_2);
		highLightEle(driver, lblApproved_2, "lblApproved_2", test);
		highLightEle(driver, valApproved_By2, "lblApproved_By2", test);
		verifyExactCaption(valApproved_By2, testData.get("approvedBy"),testData.get("approvedBy"));
		highLightEle(driver, lblTime_approved2, "lblTime_approved2", test);
		highLightEle(driver, lblRemarks_Approved2, "lblRemarks_Approved2", test);
		highLightEle(driver, lblsugg_approved2, "lblsugg_approved2", test);
		verifyExactCaption(lblsugg_approved2, testData.get("approverSugg"),testData.get("approverSugg"));
		highLightEle(driver, lblApproveStatus3, "lblApproveStatus3", test);
		verifyExactCaption(lblApproveStatus3, testData.get("approverSugg"),testData.get("approverSugg"));
		highLightEle(driver, lblApproveStatus4, "lblApproveStatus4", test);
		highLightEle(driver, lblDocPublish, "lblDocPublish", test);
		highLightEle(driver, lblrevisionNumPublish, "lblrevisionNumPublish", test);
		highLightEle(driver, lblRegistrationPublish, "lblRegistrationPublish", test);
		highLightEle(driver, lbldocType, "lbldocType", test);
		highLightEle(driver, valdoctype, "valdoctype", test);
		verifyExactCaption(valdoctype, testData.get("docType"),testData.get("docType"));
		highLightEle(driver, lbluniqcodePub, "lbluniqcodePub", test);
		highLightEle(driver, valUniqCodePub, "valUniqCodePub", test);
		verifyExactCaption(valUniqCodePub, testData.get("uniqCodePub"),testData.get("uniqCodePub"));
		highLightEle(driver, lbldocTitlePub, "lbldocTitlePub", test);
		highLightEle(driver, valdocTitlePub, "valdocTitlePub", test);
		verifyExactCaption(valdocTitlePub, testData.get("docTitlePub"),testData.get("docTitlePub"));
		highLightEle(driver, lblVersionNumPub, "lblVersionNumPub", test);
		highLightEle(driver, valVersionNumPub, "valVersionNumPub", test);
		verifyExactCaption(valVersionNumPub, testData.get("versionNum"),testData.get("versionNum"));
		js.executeScript("arguments[0].scrollIntoView();", valeffectiveFromPub);
		highLightEle(driver, lbleffectiveFromPub, "lbleffectiveFromPub", test);
		highLightEle(driver, valeffectiveFromPub, "valeffectiveFromPub", test);
		verifyExactCaption(valeffectiveFromPub, testData.get("effectiveFrom"),testData.get("effectiveFrom"));
		highLightEle(driver, lblReviewrequiredPub, "lblReviewrequiredPub", test);
		highLightEle(driver, valReviewrequiredPub, "valReviewrequiredPub", test);
		verifyExactCaption(valReviewrequiredPub, testData.get("reviewRequired"),testData.get("reviewRequired"));
		highLightEle(driver, lblReviewBfrPub, "lblReviewBfrPub", test);
		highLightEle(driver, valReviewBfrPub, "valReviewBfrPub", test);
		verifyExactCaption(valReviewBfrPub, testData.get("reviewBefore"),testData.get("reviewBefore"));
		highLightEle(driver, lblAutoPublish, "lblAutoPublish", test);
		highLightEle(driver, valAutoPublish, "valAutoPublish", test);
		verifyExactCaption(valAutoPublish, testData.get("autopublish"),testData.get("autopublish"));
		JavascriptExecutor js5 = (JavascriptExecutor) driver;
		js5.executeScript("arguments[0].scrollIntoView();", valAutoDistributionPub);
		highLightEle(driver, lblAutoDistributionPub, "lblAutoDistributionPub", test);
		highLightEle(driver, valAutoDistributionPub, "valAutoDistributionPub", test);
		verifyExactCaption(valAutoDistributionPub, testData.get("autodistribution"),testData.get("autodistribution"));
		highLightEle(driver, lblDistDeptPub, "lblDistDeptPub", test);
		highLightEle(driver, valDistDeptPub, "valDistDeptPub", test);
		verifyExactCaption(valDistDeptPub, testData.get("distDepartment"),testData.get("distDepartment"));
		highLightEle(driver, lblDepartmentAuditTrails, "lblDepartmentAuditTrails", test);
		highLightEle(driver, valDepartmentAuditTrails, "valDepartmentAuditTrails", test);
		verifyExactCaption(valDepartmentAuditTrails, testData.get("department"),testData.get("department"));
		highLightEle(driver, lblnoOfCopiesAuditTrails, "lblnoOfCopiesAuditTrails", test);
		highLightEle(driver, valnoOfCopiesAuditTrails, "valnoOfCopiesAuditTrails", test);
		verifyExactCaption(valnoOfCopiesAuditTrails, testData.get("noOfCopies"),testData.get("noOfCopies"));
		highLightEle(driver, lblAllowToViewAuditTrails, "lblAllowToViewAuditTrails", test);
		highLightEle(driver, valAllowToViewAuditTrails, "valAllowToViewAuditTrails", test);
		verifyExactCaption(valAllowToViewAuditTrails, testData.get("allowToView"),testData.get("allowToView"));
		highLightEle(driver, lblApprovalAssignedTPub, "lblApprovalAssignedTPub", test);
		highLightEle(driver, valApprovalAssignedTPub, "valApprovalAssignedTPub", test);
		verifyExactCaption(valApprovalAssignedTPub, testData.get("approveAssinedTo"),testData.get("approveAssinedTo"));
		highLightEle(driver, lblPrintReason, "lblPrintReason", test);
		highLightEle(driver, valPrintReason, "valPrintReason", test);
		verifyExactCaption(valPrintReason, testData.get("printReason"),testData.get("printReason"));
		highLightEle(driver, btnPreview, "btnPreview", test);
		click2(btnPreview, "Click on preview button.",
				"<div><b>*</b> Preview button shoould be clicked.</div><div><b>*</b> Preview should be displayed.</div>",
				"Preview button.</div><div><b>*</b> Preview is displayed.</div>", "Preview button");
		TimeUtil.mediumWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, mainDocHyperLink, "mainDocHyperLink", test);
		click2(mainDocHyperLink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		highLightEle(driver, chngHisyHyperLink, "chngHisyHyperLink", test);
		click2(chngHisyHyperLink, "Click on Change History hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Change History preview should be displayed.</div>",
				"Change History hyperlink.</div><div><b>*</b> Change History preview is displayed.</div>",
				"Change History hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingForSmallDoc();
		scrollUpMethodUsingForSmallDoc();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		highLightEle(driver, btnPreviewClose, "btnPreviewClose", test);
		click2(btnPreviewClose, "Click on preview Close(X) icon.",
				"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
				"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
				"Preview close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, lblFinalStatusRe_initiate3, "lblFinalStatusRe_initiate2", test);
		JavascriptExecutor js6 = (JavascriptExecutor) driver;
		js6.executeScript("arguments[0].scrollIntoView();", lblEventsRe_initiate3);
		highLightEle(driver, lblEventsRe_initiate3, "lblEventsRe_initiate3", test);
		highLightEle(driver, lblInitiatedRe_initiate3, "lblInitiatedRe_initiate3", test);
		highLightEle(driver, lblinitiatorRe_initiate3, "lblinitiatorRe_initiate3", test);
		verifyExactCaption(lblinitiatorRe_initiate3, testData.get("initiator"),testData.get("initiator"));
		highLightEle(driver, lblDate3, "lblDate3", test);
		verifyExactCaption(lblinitiatorRe_initiate3, testData.get("initiator"),testData.get("initiator"));
		highLightEle(driver, lblRemarks_ReasonsRe_initiate3, "Label Remarks_ReasonsRe_initiate3", test);
		highLightEle(driver, lblProgressReport3, "lblProgressReport3", test);
		verifyExactCaption(lblProgressReport3, testData.get("initiatorSugg"),testData.get(""));
		highLightEle(driver, lblApprovedpublish, "Publish Approved Label", test);
		highLightEle(driver, valApprovedpublish, valApprovedpublish.getText(), test);
		verifyExactCaption(valApprovedpublish, testData.get("approver"),testData.get("approver"));
		highLightEle(driver, lbldateApprovedpublish, lbldateApprovedpublish.getText(), test);
		verifyExactCaption(lbldateApprovedpublish, testData.get("approvedOn"),testData.get("approvedOn"));
		highLightEle(driver, lblremarksreasonspublish, "Remarks/Reasons", test);
		highLightEle(driver, valremarksreasonspublish, valremarksreasonspublish.getText(), test);
		verifyExactCaption(valremarksreasonspublish, testData.get("approverSugg"),testData.get("approverSugg"));
		js.executeScript("arguments[0].scrollIntoView();", lblApproveStatus5);
		highLightEle(driver, lblApproveStatus5, "lblApproveStatus5", test);
		highLightEle(driver, lblApproveStatus6, "lblApproveStatus6", test);
		highLightEle(driver, lblPrintRequest, "Print Request Label", test);
		highLightEle(driver, lblUniqcodePrintRequest, "Unique Code Label", test);
		highLightEle(driver, valUniqcodePrintRequest, valUniqcodePrintRequest.getText(), test);
		highLightEle(driver, lblprintType, "Print Type Label", test);
		highLightEle(driver, valprintType, valprintType.getText(), test);
		highLightEle(driver, lblAuditTrailsPub, "Audit Trails Label", test);
		highLightEle(driver, valAuditTrailsPub, valAuditTrailsPub.getText(), test);
//		click(valAuditTrailsPub, "Clicking drop Down");
//		WebElement ele1 = driver.findElement(By.xpath("//a[@title='Back']"));
//		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", ele1);
//		highLightEle(driver, ele1, "ele3", test);
//		click(ele1, "ele3");
		highLightEle(driver, lblInitiatedByPub, "Initiated By Label", test);
		highLightEle(driver, valInitiatedByPub, valInitiatedByPub.getText(), test);
		highLightEle(driver, lblInitiatedOnPub2, "Initiated On", test);
		highLightEle(driver, valInitiatedOnPub, valInitiatedOnPub.getText(), test);
		js5.executeScript("arguments[0].scrollIntoView();", valPrintLogPub);

		highLightEle(driver, lblPrintLogPub, "Print Log Label", test);
		highLightEle(driver, valPrintLogPub, valPrintLogPub.getText(), test);
		highLightEle(driver, lblreportLogpub, "Reprint Log label", test);
		highLightEle(driver, valReportLogPub, valReportLogPub.getText(), test);
		WebElement ele3 = driver.findElement(By.xpath("//a[@title='Back']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", ele3);
		highLightEle(driver, ele3, "ele3", test);
		doubleClick(driver, ele3, "ele3");
		TimeUtil.shortWait();
//		doubleClick(driver, ele3, "ele3");
//		click(ele3, "Click on Back arrow button.","<div><b>*</b> Back arrow button should be clicked.</div>","Back arrow button.</div>","Back arrow button");
		click(ele3, "Click on Back arrow button.");
		TimeUtil.shortWait();
		click2(ele3, "Click on Back arrow button.",
				"<div><b>*</b> Back arrow button should be clicked.</div><div><b>*</b> Document List screen should be displayed.</div>",
				"Back arrow button.</div> <div><b>*</b> Document List screen is displayed.", "Back arrow button");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

////.................................... Annexure1......................................................................................

		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completesearchByDropdown_AC.getValue(),
				CommonStrings.completesearchByDropdown_AR.getValue(), "Search By Dropdown");

		highLightEle(driver, ddAppDocUniqCode2, "Doc. Unique Code Dropdown", test);

		click2(ddAppDocUniqCode2, "Click on Doc. UniqueCode option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Unique Code textbox should be displayed.</div>",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Document Unique Code");

		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Uniquecode' textbox.", AnnexureUniqueCode,
				"Unique Code should be entered into 'Uniquecode' textbox and it should be displayed in a textbox.",
				"Unique Code.", "Document unique Code Textbox");

		highLightEle(driver, buttonApplyApp, "Apply button", test);

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");

		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

//		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
//		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
//
//		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completesearchByDropdown_AC.getValue(),
//				CommonStrings.completesearchByDropdown_AR.getValue(), "Search By Dropdown");
//
//		highLightEle(driver, documentTitlelabel, "Document Title", test);
//
//		click2(documentTitlelabel, "Click on Document Title option.",
//				"<div><b>*</b> Document title optionshould be clicked </div>"
//						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
//				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");
//
//		highLightEle(driver, documentTitletextbox, "Document title Textbox", test);
//
//		sendKeys(documentTitletextbox, "Enter valid Document Title into 'Document title' textbox.", annexuredoctitle,
//				"Document Title should be entered into'Document Title' textbox and it should be displayed in a textbox.",
//				"Document Title.", "Document TitleTextbox");
//
//		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//		highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//
//		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);
//
//		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				" Records Count Close icon");
//
//		highLightEle(driver, labelSearchBy, "SearchBy Label", test);
//		highLightEle(driver, ddSearchBy, "SearchBy Dropdown", test);
//
//		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.completesearchByDropdown_AC.getValue(),
//				CommonStrings.completesearchByDropdown_AR.getValue(), "Search By Dropdown");
//
//		highLightEle(driver, ddAppDocUniqCode2, "Doc. Unique Code Dropdown", test);
//
//		click2(ddAppDocUniqCode2, "Click on Doc. UniqueCode Option.",
//				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
//				"Doc. Unique code label and Uniquecodetextbox is displayed.", "Document Unique Code");
//
//		highLightEle(driver, txtBoxuniqCode, "Doc. Unique Code Textbox", test);
//
//		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Uniquecode' textbox.", annexuredoc,
//				"Unique Code should be entered into 'Uniquecode' textbox and it should be displayed in a textbox.",
//				"Unique Code.", "Document Unique Code Textbox");
//
//		highLightEle(driver, buttonApplyApp, "Apply button", test);
//
//		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//		highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records Count icon");
//
//		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
//		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);
//
//		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				" Records Count Close icon");
//		highLightEle(driver, slectingSecondDoc, "Click on Unique Code value.", test);
		click2(slectingSecondDoc, "Click on Unique Code value.",
				"<div><b>*</b> Unique Code value should be clicked.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
				"Unique Code Value.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div><div><b>*</b> Verify all the details.</div>",
				"Unique Code value");
		highLightEle(driver, completeauditlbl, "Complete Audit Trails - Audit Trails Label", test);
//		click(completeauditlbl, "Complete Audit Trails - Audit Trails");
		highLightEle(driver, lblPrepRequest, "lblPrepRequest", test);
		highLightEle(driver, lblAuditRevAT, "lblAuditRevAT", test);
		highLightEle(driver, lblRegValue, "lblRegValue", test);
		highLightEle(driver, lblDocTypeAT, "lblDocTypeAT", test);
		highLightEle(driver, valDocTypeAT, valDocTypeAT.getText(), test);
		verifyExactCaption(valDocTypeAT, testData.get("chngCntrlNum"),testData.get("chngCntrlNum") );
		highLightEle(driver, lblDeptTypeAT, "lblDeptTypeAT", test);
		highLightEle(driver, valDeptTypeAT, valDeptTypeAT.getText(), test);
		highLightEle(driver, lblDocRepoORSEcAT, "lblDocRepoORSEcAT", test);
		highLightEle(driver, valDocRepoORSEcAT, valDocRepoORSEcAT.getText(), test);
		highLightEle(driver, lblDeptNameAT, "lblDeptNameAT", test);
		highLightEle(driver, valDeptNameAT, valDeptNameAT.getText(), test);
		highLightEle(driver, lblDocVerTypeAT, "lblDocVerTypeAT", test);
		highLightEle(driver, valDocVerTypeAT, valDocVerTypeAT.getText(), test);
		highLightEle(driver, lblIniDocTitleAT, "lblIniDocTitleAT", test);
		highLightEle(driver, valIniDocTitleAT, valIniDocTitleAT.getText(), test);
		highLightEle(driver, lblFinalDocTitleAT, "lblFinalDocTitleAT", test);
		highLightEle(driver, valFinalDocTitleAT, valFinalDocTitleAT.getText(), test);
		highLightEle(driver, lblUniqCodeDefAT, "lblUniqCodeDefAT", test);
		highLightEle(driver, valUniqCodeDefAT, valUniqCodeDefAT.getText(), test);
		JavascriptExecutor js9 = (JavascriptExecutor) driver;
		js9.executeScript("arguments[0].scrollIntoView();", lblDocBaseCodeAT);
		highLightEle(driver, lblDocBaseCodeAT, "lblDocBaseCodeAT", test);
		highLightEle(driver, valDocBaseCodeAT, valDocBaseCodeAT.getText(), test);
		highLightEle(driver, lbldocUniqCodeAT, "lbldocUniqCodeAT", test);
		highLightEle(driver, valdocUniqCodeAT, valdocUniqCodeAT.getText(), test);
		highLightEle(driver, lblDocVerNumAT, "lblDocVerNumAT", test);
		highLightEle(driver, valDocVerNumAT, valDocVerNumAT.getText(), test);
//		highLightEle(driver, lblChangrCntrlNum, "lblChangrCntrlNum", test);
//		highLightEle(driver, valChangrCntrlNum, valChangrCntrlNum.getText(), test);
		js.executeScript("arguments[0].scrollIntoView();", lblEventsRe_initiate);

//		highLightEle(driver, lblapprove1assignto, "Approver-1 Assign To", test);
//		highLightEle(driver, valapprove1assignto, valapprove1assignto.getText(), test);
//		highLightEle(driver, fileattachment, "File Attachment(s) If Any", test);
//		highLightEle(driver, fileattachmenthyperlink, "File Attachment Hyperlink", test);
//		JavascriptExecutor js10 = (JavascriptExecutor) driver;
//		js10.executeScript("arguments[0].scrollIntoView();", lblFinalStatusRe_initiate1);
		highLightEle(driver, lblFinalStatusRe_initiate1, "lblFinalStatusRe_initiate1", test);
		highLightEle(driver, lblEventsRe_initiate, "lblEventsRe_initiate", test);
		highLightEle(driver, lblInitiatedRe_initiate, "lblInitiatedRe_initiate", test);
		highLightEle(driver, lblinitiatorRe_initiate, "lblinitiatorRe_initiate", test);
		highLightEle(driver, lblDate, "lblDate", test);
		highLightEle(driver, lblRemarks_ReasonsRe_initiate, "lblRemarks_ReasonsRe_initiate", test);
		highLightEle(driver, remarkstext, remarkstext.getText(), test);
//		highLightEle(driver, lblApproved_1, "lblApproved_1", test);
//		highLightEle(driver, lblApproved_By1, "lblApproved_By1", test);
//		highLightEle(driver, lblTime_approved1, "lblTime_approved1", test);
//		highLightEle(driver, lblRemarks_Approved1, "lblRemarks_Approved1", test);
//		highLightEle(driver, lblsugg_approved, "lblsugg_approved", test);
		highLightEle(driver, lblApproveStatus1, "lblApproveStatus1", test);
		highLightEle(driver, lblApproveStatus2, "lblApproveStatus2", test);
		highLightEle(driver, lblPreparationAuditTrails, "Preparation auditTrails", test);
		js.executeScript("arguments[0].scrollIntoView();", valDocTitleAuditTrails);
		highLightEle(driver, lblrevisionNum, "lblrevisionNum", test);
		highLightEle(driver, lblRegistration, "lblRegistration", test);
		highLightEle(driver, lbluniqCodeAuditTrails, "lbluniqCodeAuditTrails", test);
		highLightEle(driver, valuniqCodeAuditTrails, "valuniqCodeAuditTrails", test);
		highLightEle(driver, lblDocTitleAuditTrails, "lblDocTitleAuditTrails", test);
		highLightEle(driver, valDocTitleAuditTrails, "valDocTitleAuditTrails", test);
		JavascriptExecutor js11 = (JavascriptExecutor) driver;
		js11.executeScript("arguments[0].scrollIntoView();", valDistDeptAuditTrails);
		highLightEle(driver, lblDistDeptAuditTrails, "lblDistDeptAuditTrails", test);
		highLightEle(driver, valDistDeptAuditTrails, "valDistDeptAuditTrails", test);
		highLightEle(driver, lblDepartment, "Department Label", test);
		highLightEle(driver, valDepartment, valDepartment.getText(), test);
		highLightEle(driver, departmentlabel, "Department Label", test);
		highLightEle(driver, departmentvalue, departmentvalue.getText(), test);
		highLightEle(driver, lblNoofcopies, "No. Of Copies Label", test);
		highLightEle(driver, valNoofcopies, valNoofcopies.getText(), test);
		highLightEle(driver, lblAllowtoview, "Allow To View Label", test);
		highLightEle(driver, valAllowtoview, valAllowtoview.getText(), test);
		highLightEle(driver, lblMarginsAuditTrails, "lblMarginsAuditTrails", test);
		highLightEle(driver, lblTopAuditTrails, "lblTopAuditTrails", test);
		highLightEle(driver, valTopAuditTrails, "valTopAuditTrails", test);
		highLightEle(driver, lblBottomAuditTrails, "lblBottomAuditTrails", test);
		highLightEle(driver, valBottomAuditTrails, "valBottomAuditTrails", test);
		highLightEle(driver, lblLeftAuditTrails, "lblLeftAuditTrails", test);
		highLightEle(driver, valLeftAuditTrails, "valLeftAuditTrails", test);
		highLightEle(driver, lblRightAuditTrails, "lblRightAuditTrails", test);
		highLightEle(driver, valRightAuditTrails, "valRightAuditTrails", test);
		highLightEle(driver, lblHeadFromTopAuditTrails, "lblHeadFromTopAuditTrails", test);
		highLightEle(driver, valHeadFromTopAuditTrails, "valHeadFromTopAuditTrails", test);
		js11.executeScript("arguments[0].scrollIntoView();", valFooterFromBottomAuditTrails);

		highLightEle(driver, lblfooterFromBottomAuditTrails, "lblfooterFromBottomAuditTrails", test);
		highLightEle(driver, valFooterFromBottomAuditTrails, "valFooterFromBottomAuditTrails", test);
		js11.executeScript("arguments[0].scrollIntoView();", valPazeSizeAuditTrails);

		highLightEle(driver, lblPageSizeAuditTrails, "lblPageSizeAuditTrails", test);
		highLightEle(driver, valPazeSizeAuditTrails, "valPazeSizeAuditTrails", test);
		highLightEle(driver, lblWorkFlowAuditTrails, "lblWorkFlowAuditTrails", test);
		highLightEle(driver, valWorkFlowAuditTrails, valWorkFlowAuditTrails.getText(), test);
		JavascriptExecutor js12 = (JavascriptExecutor) driver;
		js12.executeScript("arguments[0].scrollIntoView();", lblapprove1assignto);
		highLightEle(driver, lblapprove1assignto, "lblExternalDocAuditTrails", test);
		highLightEle(driver, valapprove1assignto, "valApprovalAssignedTo", test);
		highLightEle(driver, lblFormatAuditTrails, "lblFormatAuditTrails", test);
		highLightEle(driver, valFormatAuditTrails, "valFormatAuditTrails", test);
		click2(valFormatAuditTrails, "Click on Format hyperlink.",
				"<div><b>*</b> Format hyperlink should be clicked.</div><div><b>*</b> Format Preview should be displayed.</div>",
				"Format hyperlink</div><div><b>*</b> Format Preview is displayed.</div>", "Format hyperlink");
		TimeUtil.mediumWait();
		click2(btnCloseFormat, "Click on Format Close(X) icon.",
				"<div><b>*</b> Format Close(X) icon should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.",
				"Format Close(X) icon.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
				"Format Close(X) icon");
		highLightEle(driver, lblExternalDocAuditTrails, "lblExternalDocAuditTrails", test);
		highLightEle(driver, valExternalDocAuditTrails, "valExternalDocAuditTrails", test);
		click2(valExternalDocAuditTrails, "Click on External Document View hyperlink.",
				"<div><b>*</b> External Document View hyperlink should be clicked.</div><div><b>*</b> Document preview should be displayed.</div>",
				"External Document View hyperlink.</div><div><b>*</b> Document preview is displayed.</div>",
				"External Document View hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, mainDocHyperLink, "mainDocHyperLink", test);
		click2(mainDocHyperLink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();

//		highLightEle(driver, chngHisyHyperLink, "chngHisyHyperLink", test);
//		click(chngHisyHyperLink, "chngHisyHyperLink");
		click2(chngHisyHyperLink, "Click on Change History hyperLink.",
				"<div><b>*</b> Change History hyperlink should be clicked.</div><div><b>*</b> Change History preview should be displayed.</div>",
				"Change History hyperlink.</div><div><b>*</b> Change History preview is displayed.</div>",
				"Change History hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingForSmallDoc();
		scrollUpMethodUsingForSmallDoc();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
				"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
				"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
				"Preview close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, lblDocumentwritertaskesigndby, "Document writer Tasks e-signed By", test);
		highLightEle(driver, valDocumentwritertaskesigndby, valDocumentwritertaskesigndby.getText(), test);
		highLightEle(driver, lblDocumentwritertaskesigndon, "Document writer Tasks e-signed On", test);
		highLightEle(driver, valDocumentwritertaskesigndon, valDocumentwritertaskesigndon.getText(), test);
		highLightEle(driver, lblFinalStatusRe_initiate2, "lblFinalStatusRe_initiate2", test);
		highLightEle(driver, lblEventsRe_initiate2, "lblEventsRe_initiate2", test);
		highLightEle(driver, lblInitiatedRe_initiate2, "lblInitiatedRe_initiate2", test);
		highLightEle(driver, lblinitiatorRe_initiate2, "lblinitiatorRe_initiate2", test);
		highLightEle(driver, lblDate2, "lblDate2", test);
		highLightEle(driver, lblRemarks_ReasonsRe_initiate2, "lblRemarks_ReasonsRe_initiate2", test);
		highLightEle(driver, lblProgressReport2, "lblProgressReport2", test);
		JavascriptExecutor js15 = (JavascriptExecutor) driver;
		js15.executeScript("arguments[0].scrollIntoView();", lblApproved_1);
		highLightEle(driver, lblApproved_1, "lblApproved_2", test);
		highLightEle(driver, lblApproved_By1, "lblApproved_By1", test);
		highLightEle(driver, lblTime_approved1, "lblTime_approved2", test);
		highLightEle(driver, lblRemarks_Approved1, "lblRemarks_Approved2", test);
		highLightEle(driver, lblsugg_approved, "lblsugg_approved2", test);
		js15.executeScript("arguments[0].scrollIntoView();", lblApproveStatus3);

		highLightEle(driver, lblApproveStatus3, "lblApproveStatus3", test);
		highLightEle(driver, lblApproveStatus4, "lblApproveStatus4", test);
		highLightEle(driver, lblDocPublish, "lblDocPublish", test);
		highLightEle(driver, lblrevisionNumPublish, "lblrevisionNumPublish", test);
		highLightEle(driver, lblRegistrationPublish, "lblRegistrationPublish", test);
		highLightEle(driver, lbldocType, "lbldocType", test);
		highLightEle(driver, valdoctype, "valdoctype", test);
		highLightEle(driver, lbluniqcodePub, "lbluniqcodePub", test);
		highLightEle(driver, valUniqCodePub, "valUniqCodePub", test);
		highLightEle(driver, lbldocTitlePub, "lbldocTitlePub", test);
		highLightEle(driver, valdocTitlePub, "valdocTitlePub", test);
		highLightEle(driver, lblVersionNumPub, "lblVersionNumPub", test);
		highLightEle(driver, valVersionNumPub, "valVersionNumPub", test);
		js11.executeScript("arguments[0].scrollIntoView();", valeffectiveFromPub);

		highLightEle(driver, lbleffectiveFromPub, "lbleffectiveFromPub", test);
		highLightEle(driver, valeffectiveFromPub, "valeffectiveFromPub", test);
		highLightEle(driver, lblReviewrequiredPub, "lblReviewrequiredPub", test);
		highLightEle(driver, valReviewrequiredPub, "valReviewrequiredPub", test);
		highLightEle(driver, lblReviewBfrPub, "lblReviewBfrPub", test);
		highLightEle(driver, valReviewBfrPub, "valReviewBfrPub", test);
//		highLightEle(driver, lblAutoPublish, "lblAutoPublish", test);
//		highLightEle(driver, valAutoPublish, "valAutoPublish", test);
		JavascriptExecutor js13 = (JavascriptExecutor) driver;
		js13.executeScript("arguments[0].scrollIntoView();", lblDistDeptPub);
//		highLightEle(driver, lblAutoDistributionPub, "lblAutoDistributionPub", test);
//		highLightEle(driver, valAutoDistributionPub, "valAutoDistributionPub", test);
		highLightEle(driver, lblDistDeptPub, "lblDistDeptPub", test);
		highLightEle(driver, valDistDeptPub, "valDistDeptPub", test);
		highLightEle(driver, lblDepartmentAuditTrails, "lblDepartmentAuditTrails", test);
		highLightEle(driver, valDepartmentAuditTrails, "valDepartmentAuditTrails", test);
		highLightEle(driver, lblnoOfCopiesAuditTrails, "lblnoOfCopiesAuditTrails", test);
		highLightEle(driver, valnoOfCopiesAuditTrails, "valnoOfCopiesAuditTrails", test);
		highLightEle(driver, lblAllowToViewAuditTrails, "lblAllowToViewAuditTrails", test);
		highLightEle(driver, valAllowToViewAuditTrails, "valAllowToViewAuditTrails", test);
		highLightEle(driver, approvalAssignedTPublabel, "lblApprovalAssignedTPub", test);
		highLightEle(driver, approvalAssignedTPubval, "valApprovalAssignedTPub", test);
//		highLightEle(driver, lblPrintReason, "lblPrintReason", test);
//		highLightEle(driver, valPrintReason, "valPrintReason", test);
		highLightEle(driver, btnPreview, "btnPreview", test);
		click2(btnPreview, "Click on preview button.",
				"<div><b>*</b> Preview button shoould be clicked.</div><div><b>*</b> Preview should be displayed.</div>",
				"Preview button.</div><div><b>*</b> Preview is displayed.</div>", "Preview button");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		highLightEle(driver, mainDocHyperLink, "mainDocHyperLink", test);
		click2(mainDocHyperLink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		highLightEle(driver, chngHisyHyperLink, "chngHisyHyperLink", test);
		click2(chngHisyHyperLink, "Click on Change History hyperLink.",
				"<div><b>*</b> Change History hyperlink should be clicked.</div><div><b>*</b> Change History preview should be displayed.</div>",
				"Change History hyperlink.</div><div><b>*</b> Change History preview is displayed.</div>",
				"Change History hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingForSmallDoc();
		scrollUpMethodUsingForSmallDoc();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		highLightEle(driver, btnPreviewClose, "btnPreviewClose", test);
		click2(btnPreviewClose, "Click on preview Close(X) icon.",
				"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
				"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
				"Preview close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		highLightEle(driver, lblFinalStatusRe_initiate3, "lblFinalStatusRe_initiate2", test);
		JavascriptExecutor js14 = (JavascriptExecutor) driver;
		js14.executeScript("arguments[0].scrollIntoView();", lblEventsRe_initiate3);
		highLightEle(driver, lblEventsRe_initiate3, "lblEventsRe_initiate3", test);
		highLightEle(driver, lblInitiatedRe_initiate3, "lblInitiatedRe_initiate3", test);
		highLightEle(driver, lblinitiatorRe_initiate3, "lblinitiatorRe_initiate3", test);
		highLightEle(driver, lblDate3, "lblDate3", test);
		highLightEle(driver, lblRemarks_ReasonsRe_initiate3, "Label Remarks_ReasonsRe_initiate3", test);
		highLightEle(driver, lblProgressReport3, "lblProgressReport3", test);
		highLightEle(driver, approvedpublishlabel, "Publish Approved Label", test);
		highLightEle(driver, approvedpublishvalue, approvedpublishvalue.getText(), test);
		highLightEle(driver, approvedpublishdatevalue, approvedpublishdatevalue.getText(), test);
		highLightEle(driver, approvedpublishremarksreasons, "Remarks/Reasons", test);
		highLightEle(driver, approvedpublishremarksreasonsvalue, approvedpublishremarksreasonsvalue.getText(), test);
		highLightEle(driver, lblApproveStatus5, "lblApproveStatus5", test);
		highLightEle(driver, lblApproveStatus6, "lblApproveStatus6", test);
		highLightEle(driver, lblPrintRequest, "Print Request Label", test);
		highLightEle(driver, lblUniqcodePrintRequest, "Unique Code Label", test);
		highLightEle(driver, valUniqcodePrintRequest, valUniqcodePrintRequest.getText(), test);
		highLightEle(driver, lblprintType, "Print Type Label", test);
		highLightEle(driver, valprintType, valprintType.getText(), test);
		highLightEle(driver, lblAuditTrailsPub, "Audit Trails Label", test);
		highLightEle(driver, valAuditTrailsPub, valAuditTrailsPub.getText(), test);
//		click(valAuditTrailsPub, "Clicking drop Down");
//		WebElement ele1 = driver.findElement(By.xpath("//a[@title='Back']"));
//		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", ele1);
//		highLightEle(driver, ele1, "ele3", test);
//		click(ele1, "ele3");
		highLightEle(driver, lblInitiatedByPub, "Initiated By Label", test);
		highLightEle(driver, valInitiatedByPub, valInitiatedByPub.getText(), test);
		highLightEle(driver, lblInitiatedOnPub2, "Initiated On", test);
		highLightEle(driver, valInitiatedOnPub, valInitiatedOnPub.getText(), test);
		js11.executeScript("arguments[0].scrollIntoView();", valPrintLogPub);

		highLightEle(driver, lblPrintLogPub, "Print Log Label", test);
		highLightEle(driver, valPrintLogPub, valPrintLogPub.getText(), test);
		highLightEle(driver, lblreportLogpub, "Reprint Log label", test);
		highLightEle(driver, valReportLogPub, valReportLogPub.getText(), test);
		WebElement ele4 = driver.findElement(By.xpath("//a[@title='Back']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", ele4);
		highLightEle(driver, ele4, "ele3", test);
		doubleClick(driver, ele4, "ele3");
		TimeUtil.shortWait();
//		doubleClick(driver, ele3, "ele3");
//		click(ele3, "Click on Back arrow button.","<div><b>*</b> Back arrow button should be clicked.</div>","Back arrow button.</div>","Back arrow button");
		click(ele4, "Click on Back arrow button.");
		TimeUtil.shortWait();
		click(ele4, "Click on Back arrow button.");
		click2(ele4, "Click on Back arrow button.",
				"<div><b>*</b> Back arrow button should be clicked.</div><div><b>*</b> Document List screen should be displayed.</div>",
				"Back arrow button.</div> <div><b>*</b> Document List screen is displayed.", "Back arrow button");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
	}

}
