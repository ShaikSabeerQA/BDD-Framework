package com.Automation.Pages.AllPrintFlows;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

/*
 * This class is for Document print request initiation ,return , re-initiation, drop and 
 * approval flow  with audit trails  
 */
public class DocumentPrintRequestRegistration_Initiation320 extends ActionEngine {
//	String uniquecode = DocumentPreparationRequest_Approval.mainDocUniqueCode;
	public static String initMainDocUniqueCode = "";

	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

//        System.out.println("=="+docTitleText);

	}

//	String uniquecode = DocumentPreparationRequest_Approval.mainDocUniqueCode;
	public static String initMainDocUniqueCode1 = "";

	public static String mainDocUniqueCode1;

	public static String getMainDocUniqueCode1() {// Accessor

		return initMainDocUniqueCode1;

	}

	public static void setMainDocUniqueCode1(String mainDocUniqueCode1) {// Mutator

		initMainDocUniqueCode1 = mainDocUniqueCode1;

//        System.out.println("=="+docTitleText);

	}

//	String uniquecode = DocumentPreparationRequest_Approval.mainDocUniqueCode;
	public static String initMainDocUniqueCode2 = "";

	public static String mainDocUniqueCode2;

	public static String getMainDocUniqueCode2() {// Accessor

		return initMainDocUniqueCode2;

	}

	public static void setMainDocUniqueCode2(String mainDocUniqueCode2) {// Mutator

		initMainDocUniqueCode2 = mainDocUniqueCode2;

//        System.out.println("=="+docTitleText);

	}

	JavascriptExecutor js = (JavascriptExecutor) driver;
	ESign esign = PageFactory.initElements(driver, ESign.class);
	String Currentdate = getCurrentDate("yyyy-MM-dd");

	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='Print Request']")
	WebElement subMenuprintRequest;

	@FindBy(xpath = "//td[text()='No Data Available in Table']")
	WebElement errMsg_NoDataAvailable;

	@FindBy(id = "DMSPrintRequest.PrintType-error")
	WebElement selectValErr;

	@FindBy(id = "DMSPrintRequest_PrintReason-error")
	WebElement enterValueErr;

	@FindBy(xpath = "//div[@id='loadingBar']/following-sibling::span/span/child::span/following-sibling::span/ul/li[1]")
	WebElement topRecords;

	@FindBy(xpath = "//div[@id='loadingBar']/following-sibling::span/span/child::span/following-sibling::span/ul/li[2]")
	WebElement maindocTypePrint;

	@FindBy(xpath = "//div[@id='loadingBar']/following-sibling::span/span/child::span/following-sibling::span/ul/li[3]")
	WebElement descriptionprint;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtLikeDocTitle;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtLikeMainDocType;

	// drop down by Top 250 Records
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;

	// li[text()='Top 250 Records']

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddAppDocUniqCode;

	// drop down by Doc. Title
	@FindBy(xpath = "//li[text()='Doc. Title']")
	WebElement ddAppDocTitle;

	@FindBy(xpath = "//li[text()='Document Title']")
	WebElement ddAppDocTitle2;

	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Preparation Request Initiated Between']")
	WebElement ddAppPreparationInitiatedBetween;

	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	// Apply button in calender
	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	// cancel button in calender
	@FindBy(xpath = "//button[text()='CANCEL' and @class='cancelBtn caliber-button-sm caliber-button-auto caliber-button-secondary mr-4']")
	WebElement btnCancelCal;

	// Print Flow element
	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Microsoft Print to PDF')]")
	WebElement ddSelect_Printer;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Print ID')]")
	WebElement ddSelect_Print_ID;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Print Request Unique Code')]")
	WebElement ddSelect_Print_Request_Unique_Code;

	@FindBy(xpath = "//button[@id='btnPrint']")
	WebElement btnPrint_1;

	@FindBy(xpath = "//p[text()='Print Completed Successfully']")
	WebElement printConfirmTxt;

	@FindBy(xpath = "//button[@id='OkBtn']")
	WebElement btn_OK_printConfirmTxt;

	@FindBy(xpath = "//h1[@id='cfnMsg_Message' and contains(text(),'Confirmation')]")
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = "//span[@class='confirmation_text']")
	WebElement confirmationTextApproval;

	@FindBy(xpath = "//a[@id='cfnMsg_Next' and contains(text(),'Done')]")
	WebElement btnDonePopUpApproval;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]/td[1]")
	WebElement selectingAssociate;

	@FindBy(xpath = "//span[text()=' Print Request ']/../..")
	WebElement lblMainHeading;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintReqCode']")
	WebElement lbluniqCodePrint;

	@FindBy(xpath = "//label[text()='Unique Code']/following-sibling::input")
	WebElement valuniqCodePrint;

	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement lblDocUniqCodePrint;

	@FindBy(xpath = "//label[text()='Document Unique Code']/../div")
	WebElement valDocUniqCodePrint;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement lblDocTitlePrint;

	@FindBy(xpath = "//label[text()='Document Title']/../div")
	WebElement valDocTitlePrint;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrefixTag']")
	WebElement lblIssuanceCodePrefix;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrefixTag']/../div/label")
	WebElement valIssuanceCodePrefix;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_SuffixTag']")
	WebElement lblIssuanceCodeSuffix;

	@FindBy(xpath = "//label[@id='SuffixTagLbl']")
	WebElement valIssuanceCodeSuffix;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_IssuanceCode']")
	WebElement lblIssuanceCode;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_IssuanceCode']/../div/label")
	WebElement valIssuanceCode;

	@FindBy(xpath = "//label[text()='Print Request Work Flow']")
	WebElement lblPrintRequestWorkFlow;

	@FindBy(xpath = "//button[@id='WorkFlowDetBtn']")
	WebElement valPrintRequestWorkFlow;

	@FindBy(xpath = "//span[text()='Workflow Details']")
	WebElement lblworkFlowDetails;

	@FindBy(xpath = "//button[@id='WorkFlowDetcancelBtn']")
	WebElement buttonCloseWorkFlowDetails;

	@FindBy(xpath = "//div[@id='RepDomSelDiv']/descendant::label[text()='Copy To']")
	WebElement lblCopyToApprovePage;

	@FindBy(xpath = "//div[@id='DMSPrintRequest_RepDomCodeDiv']")
	WebElement valCopyToApprovePage;

	@FindBy(xpath = "//td[text()='No. of Reviews']")
	WebElement lblNoOfReviews;

	@FindBy(xpath = "//td[text()='No. of Reviews']/following-sibling::td")
	WebElement valNoOfReviews;

	@FindBy(xpath = "//td[text()='No. of Approvals']")
	WebElement lblNoOfApprovals;

	@FindBy(xpath = "//td[text()='No. of Approvals']/following-sibling::td")
	WebElement valNoOfApprovals;

	@FindBy(xpath = "//label[contains(text(),'Approvers Group List')]")
	WebElement lblApproverGroupList;

	@FindBy(xpath = "//label[text()='User Group Code']/..")
	WebElement lblUserGroupCode;

	// label User name
	@FindBy(xpath = "//th[text()='User Name']")
	WebElement workFlowDetlblUserName;

	// label role
	@FindBy(xpath = "//th[text()='Role']")
	WebElement workFlowDetlblRole;

	// Names of approvers
	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]/preceding-sibling::tr")
	WebElement workFlowDetname1;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[2]")
	WebElement workFlowDetname2;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[3]")
	WebElement workFlowDetname3;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[4]")
	WebElement workFlowDetname4;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[5]")
	WebElement workFlowDetname5;

	@FindBy(xpath = "//thead[@class='head_heading']/following-sibling::tbody/tr[6]")
	WebElement workFlowDetname6;

	@FindBy(id = "WorkFlowDetcancelBtn")
	WebElement btnCancelWorkFlowDet;

	@FindBy(id = "Preparation_Workflow_cancelBtn")
	WebElement btn_Cancel_UserWorkFlow;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintType']")
	WebElement lblPrint;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintType']/../descendant::input[1]/following-sibling::label")
	WebElement valPrint1;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintType']/../descendant::input[2]/following-sibling::label")
	WebElement valPrint2;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintType']/../descendant::input[3]/following-sibling::label")
	WebElement valPrint3;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintType']/../descendant::input[4]/following-sibling::label")
	WebElement valPrint4;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintType']/../descendant::input[5]/following-sibling::label")
	WebElement valPrint5;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintType']/../descendant::input[6]/following-sibling::label")
	WebElement valPrint6;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintType']/../descendant::input[7]/following-sibling::label")
	WebElement valPrint7;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintType']/../descendant::input[8]/following-sibling::label")
	WebElement valPrint8;

	// Print Request User Group Flow====

	@FindBy(xpath = "//button[@id='btnModal_DMSPrintRequest_UserGroup']")
	WebElement buttonPrintRequestUserGroupAddButton;

	@FindBy(xpath = "//span[@id='pageTitle']/child::span[contains(text(),'User Group List')]")
	WebElement headingUserGroupList;

	@FindBy(xpath = "//span[@id='DMSPrintRequest_UserGroupbtnClientSearch']")
	WebElement buttonClientSearchUserGroupIcon;

	@FindBy(xpath = "//span[@id='select2-DMSPrintRequest_UserGroup_selectDdl-container']")
	WebElement searchByDropDownOptions;

	@FindBy(xpath = "//li[text()='Unique Code']")
	WebElement selectDropDownByUniqueCode;

	@FindBy(xpath = "//li[text()='Name']")
	WebElement selectDropDownByName;

	@FindBy(id = "DMSPrintRequest_UserGroup_FindTxt")
	WebElement inputFieldUserGroup;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_UserGroup_DisplayBtn']")
	WebElement buttonApplyUserGroup;

	@FindBy(xpath = "//table[@id='ListTab']/descendant::td[1]/child::input")
	WebElement radioButtonSelectedUserGroup;

	@FindBy(xpath = "//button[@id='DMSPrintRequest_UserGroup_selectBtn']")
	WebElement addButtonUserGroup;

	@FindBy(xpath = "//input[@id='LabelCopyRequired_0']/following-sibling::label")
	WebElement rdoYesLabelCopyRequired;

	@FindBy(xpath = "//input[@id='LabelCopyRequired_1']/following-sibling::label")
	WebElement rdoNoLabelCopyRequired;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_ChgHisReq']")
	WebElement lblChngHistRequires;

	@FindBy(xpath = "//label[@for='ChgHisReq_0']")
	WebElement rdoYesChngHistRequires;

	@FindBy(xpath = "//label[@for='ChgHisReq_1']")
	WebElement rdoNoChngHistRequires;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_CopyCountReq']")
	WebElement lblCopyCountReq;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_CopyCountReq']/parent::div")
	WebElement valueRequireCopyCount;

	@FindBy(xpath = "//input[@id='CopyCountReq_1']/following-sibling::label")
	WebElement rdoNoRequireCopyCount;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_RequestForCopyTo']")
	WebElement lblRequestForCopy;

	@FindBy(xpath = "//label[@for='RequestForCopyTo_0']")
	WebElement rdoYesRequestForCopy;

	@FindBy(xpath = "//label[@for='RequestForCopyTo_1']")
	WebElement rdoNoRequestForCopy;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PreDocumentId']")
	WebElement lblDocuments;

	@FindBy(xpath = "//div[@id='DMSPrintRequest_PreDocumentCodeDiv']")
	WebElement valDocuments;

	@FindBy(xpath = "//button[@id='btnModal_DMSPrintRequest_PreDocument']")
	WebElement btnAddDocuments;

	@FindBy(xpath = "//span[text()='docs-iq Documents']")
	WebElement lblDocs_iq_documents;

	@FindBy(xpath = "//button[@class='DMSPrintRequest_PreDocumentAddRemoveBtn btn btn-sm selected']")
	WebElement btnRemove_Documents;

	// Search icon
	@FindBy(xpath = "//span[@id='DMSPrintRequest_PreDocumentbtnClientSearch']")
	WebElement iconSearch;

	@FindBy(id = "DMSPrintRequest_PreDocumentbtnAdvSearch")
	WebElement btnDocuments_advanceSearch;

	@FindBy(xpath = "//span[@id='DMSPrintRequest_PreDocument_CloseBtn']")
	WebElement btn_Close_Documents_List;

	@FindBy(xpath = "//span[@id='DMSPrintRequest_PreDocument_CloseBtn2']")
	WebElement btn_Close_Documents_List2;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox d-block']")
	WebElement txtBoxDeptGlobalsearch;

	@FindBy(xpath = "//div[@id='DMSPrintRequest_PreDocument_filterpanel']/descendant::div[3]/../label")
	WebElement lblSearchBy_documents;

	@FindBy(xpath = "//span[@id='select2-DMSPrintRequest_PreDocument_selectDdl-container']/following-sibling::span")
	WebElement searchboxDD_Documents;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Unique Code')]")
	WebElement dd_UniqueCode; // drop down by Unique Code in department list

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Document Title')]")
	WebElement dd_DocumentTitle;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement txtBoxDropDown;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PreDocument_DisplayBtn']")
	WebElement btnApplyDocuments;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PreDocument_FindTxt']/../../label")
	WebElement lblFind;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PreDocument_FindTxt']")
	WebElement txtFind;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PreDocument_RecordLimit']/../label")
	WebElement lblRecordLimit;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PreDocument_RecordLimit']")
	WebElement txtRcedLimit;

	@FindBy(xpath = "//button[@class='DMSPrintRequest_PreDocumentAddRemoveBtn btn btn-sm  notselected']")
	WebElement btnAdd;

	@FindBy(xpath = "//button[@id='DMSPrintRequest_PreDocument_selectBtn']")
	WebElement btnAdd2;

	@FindBy(id = "DMSPrintRequest_PreDocument_cancelBtn")
	WebElement btnCancelButton;

	@FindBy(xpath = "(//th[text()=' Selected Items'])[1]")
	WebElement lblSelectditems;

	@FindBy(xpath = "//span[text()='Clear All']/..")
	WebElement lblClrAll;

	@FindBy(xpath = "//tbody[@id='DMSPrintRequest_PreDocument_tblSelectedItems']/tr[1]")
	WebElement doc1;

	@FindBy(xpath = "//tbody[@id='DMSPrintRequest_PreDocument_tblSelectedItems']/tr[2]")
	WebElement doc2;

	@FindBy(xpath = "//th[contains(text(),'Department(s)')]")
	WebElement lblDepartments;

	@FindBy(xpath = "//th[contains(text(),'Department Name')]")
	WebElement lblDepartmentNames;

	@FindBy(xpath = "//th[contains(text(),'Document(s)')]/../../following-sibling::tbody/tr[1]/td[1]")
	WebElement valDepartmentNames;

	@FindBy(xpath = "//th[contains(text(),'Document(s)')]")
	WebElement lblDocments;

	@FindBy(xpath = "//th[contains(text(),'Document(s)')]/../../following-sibling::tbody/tr[1]/td[2]")
	WebElement valDocments;

	@FindBy(xpath = "//th[contains(text(),'Preview')]")
	WebElement lblPreview;

	@FindBy(xpath = "//th[contains(text(),'Document(s)')]/../../following-sibling::tbody/tr[1]/td[3]/input")
	WebElement btnPreview;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_NoofCopies']")
	WebElement lblNoOfCopies;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_NoofCopies']/../div/input")
	WebElement valNoOfCopies;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PageRangeType']")
	WebElement lblPrintRange;

	@FindBy(xpath = "//input[@id='PageRangeType_0']")
	WebElement rdoAllPrintRange;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PageRangeType']/../../../descendant::input[@id='PageRangeType_1']")
	WebElement rdoPagesPrintRange;

	@FindBy(xpath = "//label[text()='Enter Page Numbers or Page Ranges like 1,3,5-10']")
	WebElement txtMesageAtPrintRange;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_Pages']")
	WebElement lblPage;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_Pages']")
	WebElement txtBoxPages;

	@FindBy(xpath = "//label[text()='Print Request Valid Upto']")
	WebElement lblPrintRequestValidUpto;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PrintValidUpto_display']")
	WebElement valCalender;

	@FindBy(xpath = "//button[@id='DMSPrintRequest_PrintValidUpto_btn']")
	WebElement btnCalender;

	@FindBy(xpath = "//td[@class='today active start-date active end-date available']")
	WebElement DateSelection;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintReason']")
	WebElement lblPrintReason;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintReason']/following-sibling::div")
	WebElement valPrintReason;

	@FindBy(xpath = "//textarea[@id='DMSPrintRequest_PrintReason']")
	WebElement txtBoxPrintReason;

	@FindBy(xpath = "(//button[@value='Submit'])[2]")
	WebElement btnSubmit1;

	// Esign Confirmation Pop_Up Message elements
	// ------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;
	// ----------------------------------------------------------------------

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocument;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[3]/td[1]")
	WebElement selectingThirdDocument;
	// ----------------copy to field--------------

	@FindBy(xpath = "//label[text()='Copy To']")
	WebElement lblCopyTo;

	@FindBy(xpath = "//button[@id='btnModal_DMSPrintRequest_RepDom']")
	WebElement btnAddCopyTo;

	@FindBy(xpath = "//span[text()='Department List']")
	WebElement titleDeptList;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Department Name')]")
	WebElement ddDepartmentname;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement hyperLinkMainDocPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[3]/td/a")
	WebElement hyperLinkAssociatePreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[4]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAuditAssociate;

	@FindBy(xpath = "//div[@style='height:520px']/../div/span")
	WebElement btnCloseCmpltAuditTrailsExternal;

	@FindBy(xpath = "//span[@id='DMSPrintRequest_RepDombtnClientSearch']")
	WebElement iconSearchCopyToField;

	@FindBy(id = "DMSPrintRequest_RepDombtnAdvSearch")
	WebElement iconAdvancedSearchCopyToField;

	@FindBy(id = "DMSPrintRequest_RepDom_CloseBtn")
	WebElement btnCrossCopyToField;

	@FindBy(xpath = "//div[@id='multipopupfilter2_filter']/label/input")
	WebElement txtBoxGlobalSrchCopyToField;

	@FindBy(xpath = "//div[@id='DMSPrintRequest_RepDom_filterpanel']/descendant::div[3]/../label")
	WebElement lblSearchByCopyToField;

	@FindBy(xpath = "//span[@id='select2-DMSPrintRequest_RepDom_selectDdl-container']/..")
	WebElement ddSearchByCopyToField;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_RepDom_FindTxt']/../../label")
	WebElement lblFindCopyToField;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_RepDom_FindTxt']")
	WebElement txtBoxCopyToField;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_RepDom_RecordLimit']/preceding-sibling::label")
	WebElement lblrecordLimitCopyToField;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_RepDom_RecordLimit']")
	WebElement txtBoxRecordLimitCopyToField;

	@FindBy(id = "DMSPrintRequest_RepDom_DisplayBtn")
	WebElement btnApplyCopyToField;

	@FindBy(xpath = "//button[@class='DMSPrintRequest_RepDomAddRemoveBtn btn btn-sm  notselected']")
	WebElement btnAddCopyToField1;

	@FindBy(xpath = "(//th[text()=' Selected Items'])[2]")
	WebElement lblSelectedItemsCopyToField;

	@FindBy(xpath = "//span[@id='DMSPrintRequest_RepDombtnRemoveAll']/..")
	WebElement lblClrAllCopyToField;

	@FindBy(xpath = "//button[@id='DMSPrintRequest_RepDom_cancelBtn']")
	WebElement btnCancelCopyToField;

	@FindBy(xpath = "//button[@id='DMSPrintRequest_RepDom_selectBtn']")
	WebElement btnAddCopyToField2;

	@FindBy(xpath = "//label[contains(text(),'Repository Department Marked in Red Color is Published Repository Department')]")
	WebElement txtMessageCopyToField;

	@FindBy(xpath = "//button[@class='DMSPrintRequest_RepDomAddRemoveBtn btn btn-sm selected']")
	WebElement btnRemoveCopyToField;

	// ---------------------------------Audit-Trails-------------------------
	@FindBy(xpath = "//span[text()='Print Request ']/..")
	WebElement lblheadingAudit;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement lblsubHeading1;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/following-sibling::span[1]")
	WebElement lblsubHeading2;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]")
	WebElement lbluniqcodeAudit;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[1]/following-sibling::span")
	WebElement valuniqcodeAudit2;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[2]")
	WebElement lbldocuniqcodeAudit;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[2]/following-sibling::span")
	WebElement valdocuniqcodeAudit2;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]")
	WebElement lblDocTitleAudit;

	@FindBy(xpath = "//label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement valDocTitleAudit2;

	@FindBy(xpath = "//label[contains(text(),'Print Request Work Flow')]")
	WebElement lblPrintRequestWorkFlowAudit;

	@FindBy(xpath = "//button[@id='WorkFlowDetBtn']")
	WebElement btnWorkFlowAudit;

	@FindBy(xpath = "//label[contains(text(),'Issuance Code Prefix')]")
	WebElement lblIssuanceCodePrefixAudit;

	@FindBy(xpath = "//label[contains(text(),'Issuance Code Prefix')]/following-sibling::div")
	WebElement valIssuanceCodePrefixAudit;

	@FindBy(xpath = "//label[contains(text(),'Issuance Code Prefix')]/following-sibling::span")
	WebElement valIssuanceCodePrefixAudit2;

	@FindBy(xpath = "//label[contains(text(),'Issuance Code Suffix')]")
	WebElement lblIssuanceCodeSuffixAudit;

	@FindBy(xpath = "//label[contains(text(),'Issuance Code Suffix')]/following-sibling::div")
	WebElement valIssuanceCodeSuffixAudit;

	@FindBy(xpath = "//label[contains(text(),'Issuance Code Suffix')]/following-sibling::span")
	WebElement valIssuanceCodeSuffixAudit2;

	@FindBy(xpath = "(//label[contains(text(),'Issuance Code')])[3]")
	WebElement lblIssuanceCodeAudit;

	@FindBy(xpath = "(//label[contains(text(),'Issuance Code')])[3]/following-sibling::div")
	WebElement valIssuanceCodeAudit;

	@FindBy(xpath = "(//label[contains(text(),'Issuance Code')])[3]/following-sibling::span")
	WebElement valIssuanceCodeAudit2;

	@FindBy(xpath = "//label[contains(text(),'Print Type')]")
	WebElement lblPrintTypeAudit;

	@FindBy(xpath = "//label[contains(text(),'Print Type')]/following-sibling::div")
	WebElement valPrintTypeAudit;

	@FindBy(xpath = "//label[contains(text(),'Print Type')]/following-sibling::span")
	WebElement valPrintTypeAudit2;

	@FindBy(xpath = "//label[contains(text(),'Change History Required')]")
	WebElement lblChngHistRequiredAudit;

	@FindBy(xpath = "//label[contains(text(),'Change History Required')]/following-sibling::div")
	WebElement valChngHistRequiredAudit2;

	@FindBy(xpath = "//label[contains(text(),'Change History Required')]/following-sibling::div")
	WebElement valChngHistRequiredAudit;

	@FindBy(xpath = "//label[contains(text(),'Required Copy Count')]")
	WebElement lblRequiredCopyCountaudit;

	@FindBy(xpath = "//label[contains(text(),'Required Copy Count')]/following-sibling::div")
	WebElement valRequiredCopyCountaudit;

	@FindBy(xpath = "//label[contains(text(),'Required Copy Count')]/following-sibling::div")
	WebElement valRequiredCopyCountaudit2;

	@FindBy(xpath = "//label[contains(text(),'Request For Copy To')]")
	WebElement lblRequestForCopyToAudit;

	@FindBy(xpath = "//label[contains(text(),'Request For Copy To')]/following-sibling::div")
	WebElement valRequestForCopyToAudit;

	@FindBy(xpath = "//label[contains(text(),'Request For Copy To')]/following-sibling::div")
	WebElement valRequestForCopyToAudit2;

	@FindBy(xpath = "(//label[contains(text(),'Copy To')])[2]")
	WebElement lblcopyToAudit;

	@FindBy(xpath = "(//label[contains(text(),'Copy To')])[2]/following-sibling::div")
	WebElement valcopyToAudit;

	@FindBy(xpath = "//th[contains(text(),'Department(s)')]")
	WebElement lblDepartmentsAudit;

	@FindBy(xpath = "//th[contains(text(),'Department Name')]")
	WebElement lblDeptNameAudit;

	@FindBy(xpath = "//th[contains(text(),'Department Name')]/../../following-sibling::tbody/tr/td[1]")
	WebElement valDeptNameAudit;

	@FindBy(xpath = "//th[contains(text(),'Document(s)')]")
	WebElement lblDocumentsAudit;

	@FindBy(xpath = "//th[contains(text(),'Document(s)')]/../../following-sibling::tbody/tr/td[2]")
	WebElement valDocumentsAudit;

	@FindBy(xpath = "//th[contains(text(),'Preview')]")
	WebElement lblPreviewAudit;

	@FindBy(xpath = "//input[@value='Preview']")
	WebElement btnPreviewAudit;

	@FindBy(xpath = "//label[contains(text(),'No. of Copies')]")
	WebElement lblNoOfCopiesRequiredAudit;

	@FindBy(xpath = "//label[contains(text(),'No. of Copies')]/following-sibling::div")
	WebElement valNoOfCopiesRequiredAudit;

	@FindBy(xpath = "//label[contains(text(),'No. of Copies')]/following-sibling::div")
	WebElement valNoOfCopiesRequiredAudit2;

	@FindBy(xpath = "//div[@class='control-column col-sm-12']/following-sibling::div/following-sibling::div/descendant::label[contains(text(),'Print Range')]")
	WebElement lblPrintRangeAudit;

	@FindBy(xpath = "//div[@class='control-column col-sm-12']/following-sibling::div/following-sibling::div/descendant::label[contains(text(),'Print Range')]/../div/span")
	WebElement valPrintRangeAudit;

	@FindBy(xpath = "//label[contains(text(),'Print Range')]/following-sibling::div")
	WebElement valPrintRangeAudit2;

	@FindBy(xpath = "//label[contains(text(),'Pages')]")
	WebElement lblPagesAudit;

	@FindBy(xpath = "//label[contains(text(),'Pages')]/following-sibling::div")
	WebElement valPagesAudit;

	@FindBy(xpath = "//label[contains(text(),'Pages')]/following-sibling::div")
	WebElement valPagesAudit2;

	@FindBy(xpath = "//label[contains(text(),'Print Request Valid Upto')]")
	WebElement lblPrintRequestValidUptoAudit;

	@FindBy(xpath = "//label[contains(text(),'Print Request Valid Upto')]/following-sibling::div")
	WebElement valPrintRequestValidUptoAudit;

	@FindBy(xpath = "//label[contains(text(),'Print Request Valid Upto')]/following-sibling::div")
	WebElement valPrintRequestValidUptoAudit2;

	@FindBy(xpath = "//label[contains(text(),'Print Reason')]")
	WebElement lblPrintreasonAudit;

	@FindBy(xpath = "//label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement valPrintreasonAudit;

	@FindBy(xpath = "//label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement valPrintreasonAudit2;

	@FindBy(xpath = "//div[@class='approve-status']/preceding-sibling::span")
	WebElement lblEventAudit;

	@FindBy(xpath = "//div[@class='approve-status']/span[1]/span[1]")
	WebElement lblApproverStatus1;

	@FindBy(xpath = "//div[@class='approve-status']/span[2]/span[1]")
	WebElement lblApproverStatus2;

	@FindBy(xpath = "//div[@class='event-div']/descendant::tbody/tr/td[1]")
	WebElement lblInitiatedAudit;

	@FindBy(xpath = "//div[@class='event-div']/descendant::tbody/tr/td[2]")
	WebElement lblInitiatorAudit;

	@FindBy(xpath = "//div[@class='event-div']/descendant::tbody/tr/td[3]")
	WebElement lblInitiatedOnAudit;

	@FindBy(xpath = "//div[@class='event-div']/descendant::tbody/tr/td[4]")
	WebElement lblInitiatorSuggAudit;

	@FindBy(xpath = "//div[@class='event-div']/descendant::tbody/tr[2]/td[1]")
	WebElement lblApprovedAudit;

	@FindBy(xpath = "//div[@class='event-div']/descendant::tbody/tr[2]/td[2]")
	WebElement lblApproverAudit;

	@FindBy(xpath = "//div[@class='event-div']/descendant::tbody/tr[2]/td[3]")
	WebElement lblApprovedOnAudit;

	@FindBy(xpath = "//div[@class='event-div']/descendant::tbody/tr[2]/td[4]")
	WebElement lblApproverSuggAudit;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']")
	WebElement btnCrossAudit;

	@FindBy(xpath = "//th[text()='User Name']/../../following-sibling::tbody/tr[1]")
	WebElement workFlownameAudit1;

	@FindBy(xpath = "//th[text()='User Name']/../../following-sibling::tbody/tr[2]")
	WebElement workFlownameAudit2;

	@FindBy(xpath = "//th[text()='User Name']/../../following-sibling::tbody/tr[3]")
	WebElement workFlownameAudit3;

	@FindBy(xpath = "//th[text()='User Name']/../../following-sibling::tbody/tr[4]")
	WebElement workFlownameAudit4;

	@FindBy(xpath = "//th[text()='User Name']/../../following-sibling::tbody/tr[5]")
	WebElement workFlownameAudit5;

	@FindBy(xpath = "//th[text()='User Name']/../../following-sibling::tbody/tr[6]")
	WebElement workFlownameAudit6;

//		@FindBy(xpath = LocatorsRepository.btnClosePreview1)
//		WebElement btnPreviewCloseAudit;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[2]/div[1]/div[1]/div[1]/span[1]\r\n")
	WebElement btnPreviewCloseAudit;

	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;

	@FindBy(xpath = "//input[@class='select2-search__field']/../following-sibling::span/ul/li[2]")
	WebElement rePrintId;

	// search by label
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	@FindBy(xpath = "//li[text()='Print Request Unique Code']")
	WebElement ddAppPrintDocUniqCode;
	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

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

	@FindBy(xpath = "//a[@class='caliber-product-dms product-icon1']")
	WebElement docsiQIcon;

	// Audit Trails Menu
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docManagerAuditTrails;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Print Request']")
	WebElement printRequestSubmenu;

	@FindBy(xpath = "//div[@class='arrow-left position-absolute']/following-sibling::a[text()='Document Manager']")
	WebElement docManagerMenu;

	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']")
	WebElement transMenu;

	@FindBy(xpath = "//span[@title='Print Request Re-Initiation']")
	WebElement printReinitiate;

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

	@FindBy(xpath = LocatorsRepository.btnCloseTotal_RecordsCount)
	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = LocatorsRepository.btnTotal_Records_Count)
	WebElement btnTotal_Records_Count;

	@FindBy(xpath = "//span[@title='Print Request Approval']")
	WebElement printRequestElement;

	// --------------------------------approvals
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement searchThispageApproval;

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement btnClientSearch;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintReqCode']")
	WebElement prinrRqstUniqcode;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintReqCode']/following-sibling::label")
	WebElement valprinrRqstUniqcode;

	@FindBy(xpath = "//span[text()='Events']")
	WebElement lblEvents;

	@FindBy(xpath = "//div[@class='approve-status float-left']/span[1]")
	WebElement approverStatus1;

	@FindBy(xpath = "//div[@class='approve-status float-left']/span[2]")
	WebElement approverStatus2;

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

	@FindBy(xpath = "//label[@for='DMSPrintRequest_Remarks']")
	WebElement lblRemarksreasons2;

	// Text Box for Reasons/Remarks
	@FindBy(id = "Remarks")
	WebElement txtResonsOrRemarks;

	@FindBy(xpath = "//textarea[@id='DMSPrintRequest_Remarks']")
	WebElement txtResonsOrRemarks2;

	// Add Hyper Link
	@FindBy(id = "btnModal_Remarks")
	WebElement linkAdd;

	@FindBy(xpath = "//a[@id='btnModal_DMSPrintRequest_Remarks']")
	WebElement linkAdd2;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement lblStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement btnSearchIcon;

	@FindBy(xpath = "//span[@id='DMSPrintRequest_RemarksbtnClientSearch']")
	WebElement btnSearchIcon2;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBox;

	// cross button in remarks
	@FindBy(id = "Remarks_CloseBtn")
	WebElement btnCloseApproval;

	// Remarks ADD button
	@FindBy(xpath = "//span[@id='DMSPrintRequest_Remarks_CloseBtn']")
	WebElement btnCloseApproval2;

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
	WebElement lblReturned;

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

	// Remarks ADD button
	@FindBy(id = "Remarks_selectBtn")
	WebElement btnAddRemarks;

	@FindBy(id = "DMSPrintRequest_Remarks_cancelBtn")
	WebElement btnRemarksCancel2;

	@FindBy(id = "DMSPrintRequest_Remarks_selectBtn")
	WebElement btnAddRemarks2;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PreReqId']/preceding-sibling::button")
	WebElement btnSubmitApproval;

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

	@FindBy(xpath = "//p[@class='status-message' and text()='Re-Initiated']")
	WebElement lblReinitiated;

	@FindBy(xpath = "//p[@class='status-message' and text()='Re-Initiated']/following-sibling::p[1]")
	WebElement lblRe_initiatedBy;

	@FindBy(xpath = "//p[@class='status-message' and text()='Re-Initiated']/following-sibling::p[2]")
	WebElement lblRe_initiatedOn;

	@FindBy(xpath = "//p[@class='status-message' and text()='Re-Initiated']/following-sibling::span")
	WebElement lblRemarksRe_initiated;

	@FindBy(xpath = "//p[@class='status-message' and text()='Re-Initiated']/following-sibling::p[3]")
	WebElement lblRe_initiatedSugg;
//---------------------------------------------------------------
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

//--------------------------------------------------------------------
	@FindBy(xpath = "//p[@class='status-message' and text()='Dropped']")
	WebElement lblDropped_auditTrails;

	@FindBy(xpath = "//p[@class='status-message' and text()='Dropped']/following-sibling::p[1]")
	WebElement dropped_By;// returned By skumar4

	@FindBy(xpath = "//p[@class='status-message' and text()='Dropped']/following-sibling::p[2]")
	WebElement dropped_Date;

	@FindBy(xpath = "//p[@class='status-message' and text()='Dropped']/following-sibling::span")
	WebElement lblDroppedRemarks;

	@FindBy(xpath = "//p[@class='status-message' and text()='Dropped']/following-sibling::p[3]")
	WebElement droppedRemarks;

	/*
	 * This Method is for Document print request initiation transaction
	 */

	public void printRequestInitiationFlow(HashMap<String, String> testData) throws Throwable {
		TimeUtil.shortWait();
//		String uniquecode = DocumentPreparationRequest_Approval.initMainDocUniqueCode;// String
		// uniquecode="25202457-00";
//		String title = DocumentPreparation_approval_AuditTrails_NewFlow.document_Title;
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
		click2(subMenuprintRequest, "Click on Print Request menu.</div>",
				"<div><b>*</b> Print Request menu shoudd be clicked.</div>"
						+ "<div><b>*</b> Print Request Main Document Type List screen should be displayed</div>.</div>"
						+ "<div><b>*</b> Print Request Main Document Type List screen is displayed.</div>",
				"Print Request menu.", "Print Request menu");
		switchToBodyFrame(driver);
		if (txtBxSearchThisPage.isDisplayed()) {
			sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.",
					testData.get("mainDocumentType"),
					"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Document type ",
					"Document type ");
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvancedSearch, btnAdvancedSearch.getText() + "btnAdvanceSearch Button", test);
		} else {
			click2(btnClientSearch, "Click on 'Search This Page' icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
					CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
			sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.",
					testData.get("mainDocumentType"),
					"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Document type ",
					"Document type ");
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvancedSearch, btnAdvancedSearch.getText() + "btnAdvanceSearch Button", test);
		}

		highLightEle(driver, lblRecordsPerPage, "label records per page", test);
		highLightEle(driver, txtBoxRecPerPage, "Textbox records per page", test);
		highLightEle(driver, lblpageNo, "Label page no", test);
		highLightEle(driver, txtBoxPageNo, "Textbox page no", test);
		highLightEle(driver, btnTotalRecord, "btnTotalRecord", test);
		highLightEle(driver, lblRecordsPerPage, "label records per page", test);
		highLightEle(driver, txtBoxRecPerPage, "Textbox records per page", test);
		highLightEle(driver, lblpageNo, "lblpageNo", test);
		highLightEle(driver, txtBoxPageNo, "txtBoxPageNo", test);
		highLightEle(driver, lblSearchBy, "Label search by", test);
		highLightEle(driver, ddSearchBy, "Search by dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, topRecords, "top 250 records", test);
		highLightEle(driver, maindocTypePrint, "Main document type", test);
		highLightEle(driver, descriptionprint, "Description", test);
		click2(topRecords, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		highLightEle(driver, lblSearchBy, "Label search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div><b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description should be displayed.</div>",
				"Search By Dropdown.</div>" + "<div><b>*</b> The options to search with Top 250 records, "
						+ "Main Document Type, Description are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, maindocTypePrint, "Main document type", test);
		click2(maindocTypePrint, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>"
						+ "<div><b>*</b>Like textbox should be displayed.</div>",
				"Main Document Type option.</div>" + "<div><b>*</b> Like textbox is displayed.</div>",
				"Main Document Type option");
		highLightEle(driver, txtLikeMainDocType, "Textbox like for main document type", test);
		sendKeys(txtLikeMainDocType, "Enter valid Main Document Type into the Like textbox.",
				testData.get("mainDocumentType") + "%",
				"Entered Main Document Type should be displayed in the Like textbox.", "Document Type.</div>",
				"Main Document Type");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		highLightEle(driver, lblSearchBy, "Label search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, "
						+ "Description should be displayed.</div>",
				"Search By Dropdown.</div>" + "<div><b>*</b> The options to search with Top 250 records, "
						+ "Main Document Type, Description are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, descriptionprint, "Description", test);
		click2(descriptionprint, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>"
						+ "<div><b>*</b> Like textbox should be displayed.</div>",
				"Description option." + "<div><b>*</b> Like textbox should be displayed.</div>", "Description option");
		highLightEle(driver, txtLikeDocTitle, txtLikeDocTitle.getText(), test);
		sendKeys(txtLikeDocTitle, "Enter valid Description into the Like textbox", testData.get("description") + "%",
				"Entered Description should be displayed in the Like textbox.", "Description.", "Description");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		click2(selectingDocument, "Click on Main Document displayed based on search criteria.",
				"<div><b>*</b> Main Document displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Print Request Main Document(s) List screen should be displayed.</div>",
				"Main Document displayed based on search criteria."
						+ "<div><b>*</b> Print Request Main Document(s) List screen is displayed.</div>",
				"Main Document appeared based on search criteria");
		TimeUtil.shortWait();
		highLightEle(driver, txtBxSearchThisPage, "Textbox global search", test);
		highLightEle(driver, btnClientSearch, "client search button", test);
		highLightEle(driver, btnAdvancedSearch, "Advanced search button", test);
		highLightEle(driver, btnTotalRecord, "Total records count button", test);
		// click(btnAdvancedSearch, "clicking advanced search button");
		highLightEle(driver, lblRecordsPerPage, "Label records per page", test);
		highLightEle(driver, txtBoxRecPerPage, "Textbox records per page", test);
		highLightEle(driver, lblpageNo, "Label page no", test);
		highLightEle(driver, txtBoxPageNo, "Textbox pageno", test);
		highLightEle(driver, lblSearchBy, "Label search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title, "
						+ "and Preparation Request Initiated Between should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title,"
						+ " and Preparation Request Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppTopRec, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		highLightEle(driver, lblSearchBy, "Label search by", test);
		highLightEle(driver, ddSearchBy, "Dropdown search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title, "
						+ "and Preparation Request Initiated Between should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title,"
						+ " and Preparation Request Initiated Between are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, ddAppDocTitle, "Document title", test);
		click2(ddAppDocTitle, "Click on Doc. Title option",
				"<div><b>*</b> Doc. Title option should be clicked.</div>"
						+ "<div><b>*</b> Like textbox should be displayed.</div>",
				"Doc. Title option." + "<div><b>*</b> Like textbox is displayed.", "Doc. Title option");
		sendKeys(txtLikeDocTitle, "Enter valid Doc. Title into the Like textbox.", testData.get("docTitle") + "%",
				"Entered Doc. Title should be displayed in the Like textbox.", "Doc. Title", "Doc. Title");
		click2(btnApplyApp, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		highLightEle(driver, btnTotalRecord, "Total records count button", test);
		click(btnTotalRecord, "Total records count button");
		highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
		highLightEle(driver, btnRcrdsCountCls, "Records count close button", test);
		click(btnRcrdsCountCls, "records count close button");
		highLightEle(driver, lblSearchBy, "Label search by", test);
		highLightEle(driver, ddSearchBy, "Dropdown search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title, "
						+ "and Preparation Request Initiated Between should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title,"
						+ " and Preparation Request Initiated Between are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppPreparationInitiatedBetween, "Click on Preparation Request Initiated Between option.",
				"<div><b>*</b> Preparation Request Initiated Between option should be clicked."
						+ "<div><b>*</b> Calender icon should be displayed.</div>",
				"<div><b>*</b> Preparation Request Initiated Between option is clicked."
						+ "<div><b>*</b> Calender icon is displayed.</div>",
				"Preparation Request Initated Between option");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(btnApplyApp, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		highLightEle(driver, lblSearchBy, "Label search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title, "
						+ "and Preparation Request Initiated Between should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title,"
						+ " and Preparation Request Initiated Between are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, ddAppDocUniqCode, "Document unique code", test);
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option." + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
		highLightEle(driver, txtBoxuniqCode, "Textbox like unique code", test);
//		String uniquecode = DocummentRevision_PreparationRequestRegistration.mainDocUniqueCode;
//		String unique_Code = uniquecode.substring(0, uniquecode.length() - 4);
//		String unique_Code = DocumentCorrection_DocPreparationRequestReg.mainDocUniqueCode;
//		The below teo lines code is for revision
//		String unique_Code = DocummentRevision_PreparationRequestRegistration.mainDocUniqueCode;
//		String uniquecode = unique_Code.substring(0, unique_Code.length() - 4);

		sendKeys(txtBoxuniqCode, "Enter valid Doc.Unique code into the textbox.",
				testData.get("documentUniqueCode").trim(),
				"Entered Doc.Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		click2(selectingDocument, "Click on the Record displayed based on search criteria.",

				"<div><b>*</b> Record displayed based on search criteria should be clicked."
						+ "<div><b>*</b> Print Request Document List screen should be displayed.",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Print Request Document List screen is displayed.",

				"Record displayed based on search criteria");
//		click2(selectingDocument, "Click on Main Document.",
//				"<div><b>*</b> Main Document should be clicked.</div>"
//						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
//				"Main Document." + "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
//				"Main Document");
//		highLightEle(driver, lblMainHeading, "MainHeading", test);
//		highLightEle(driver, lbluniqCodePrint, "label unique code", test);
//		highLightEle(driver, valuniqCodePrint, "Value unique code", test);
//		highLightEle(driver, lblDocUniqCodePrint, "label unique code", test);
//		highLightEle(driver, valDocUniqCodePrint, "Value unique code", test);
//		highLightEle(driver, lblDocTitlePrint, "label document Title", test);
//		highLightEle(driver, valDocTitlePrint, "Value document Title", test);
//		highLightEle(driver, lblPrintRequestWorkFlow, "label print request workflow", test);
//		click2(valPrintRequestWorkFlow, "Click on work flow hyperlink.",
//
//				"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
//						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
//				"Work Flow hyperlink."
//						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
//				"work flow hyperlink");
//		highLightEle(driver, lblworkFlowDetails, "label work flow details", test);
//		highLightEle(driver, btncrossWorkFlowDetails, "cross button ", test);
//		highLightEle(driver, lblNoOfReviews, "label no of reviews", test);
//		highLightEle(driver, valNoOfReviews, "value no of reviews", test);
//		highLightEle(driver, lblNoOfApprovals, "label no of approvals", test);
//		highLightEle(driver, valNoOfApprovals, "value no of approvals", test);
//		highLightEle(driver, lblApproverGroupList, "label approver group list", test);
//		highLightEle(driver, lblUserGroupCode, "label user group code", test);
//		highLightEle(driver, workFlowDetlblUserName, "workFlowDetlblUserName", test);
//		highLightEle(driver, workFlowDetlblRole, "workFlowDetlblRole", test);
//		highLightEle(driver, workFlowDetname1, "workFlowDetname1", test);
//		highLightEle(driver, workFlowDetname2, "workFlowDetname2", test);
//		highLightEle(driver, workFlowDetname3, "workFlowDetname3", test);
//		highLightEle(driver, workFlowDetname4, "workFlowDetname4", test);
//		highLightEle(driver, workFlowDetname5, "workFlowDetname5", test);
//		highLightEle(driver, workFlowDetname6, "workFlowDetname6", test);
//		highLightEle(driver, btnCancelWorkFlowDet, "btnCancelWorkFlowDet", test);
//		click2(btncrossWorkFlowDetails, "Click on Close icon.",
//				"<div><b>*</b> Close icon should be clicked.</div>"
//						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
//						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
//				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
//						+ "<div><b>*</b> Workflow List window is displayed.</div>",
//				"Close icon");
//		highLightEle(driver, lblPrint, "lblPrint", test);
//		highLightEle(driver, valPrint1, "valPrint1", test);
//		highLightEle(driver, valPrint2, "valPrint2", test);
//		highLightEle(driver, valPrint3, "valPrint3", test);
//		highLightEle(driver, valPrint4, "valPrint4", test);
//		click2(valPrint1, "Click on Controlled Copy radio button.",
//				"<div><b>*</b> Controlled copy radio button should be clicked.</div>"
//						+ "<div><b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables should be displayed if configured.",
//				"Controlled copy radio button."
//						+ "<div><b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables are displayed",
//				"Controlled copy radio button");
//		TimeUtil.shortWait();
////		js.executeScript("arguments[0].scrollIntoView();", lblIssuanceCodePrefix);
//
//		highLightEle(driver, lblIssuanceCodePrefix, "lblIssuanceCodePrefix", test);
//		highLightEle(driver, valIssuanceCodePrefix, "valIssuanceCodePrefix", test);
//		highLightEle(driver, lblIssuanceCodeSuffix, "lblIssuanceCodeSuffix", test);
//		// highLightEle(driver, valIssuanceCodeSuffix);
//		highLightEle(driver, lblIssuanceCode, "lblIssuanceCode", test);
//		highLightEle(driver, lblIssuanceCode, "lblIssuanceCode", test);
//		highLightEle(driver, valIssuanceCode, "valIssuanceCode", test);
//		click2(valPrint2, "Click on Un Controlled Copy radio button.",
//				"<div><b>*</b> Un Controlled copy radio button should be clicked.</div>"
//						+ "<div><b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables should be displayed if configured.",
//				"Un Controlled copy radio button."
//						+ "<div><b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables are displayed",
//				"Un Controlled copy radio button");
//		TimeUtil.shortWait();
//		js.executeScript("arguments[0].scrollIntoView();", lblIssuanceCodePrefix);
//
//		highLightEle(driver, lblIssuanceCodePrefix, "lblIssuanceCodePrefix", test);
//		highLightEle(driver, valIssuanceCodePrefix, "valIssuanceCodePrefix", test);
//		highLightEle(driver, lblIssuanceCodeSuffix, "lblIssuanceCodeSuffix", test);
//		highLightEle(driver, valIssuanceCodeSuffix, "valIssuanceCodeSuffix", test);
//		highLightEle(driver, lblIssuanceCode, "lblIssuanceCode", test);
//		highLightEle(driver, valIssuanceCode, "valIssuanceCode", test);
//		click2(valPrint3, "Click on Training copy radio button.",
//				"<div><b>*</b> Training copy radio button should be clicked.</div>"
//						+ "<div><b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables should be displayed if configured.",
//				"Training copy radio button."
//						+ "<div><b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables are displayed",
//				"Training copy radio button");
//		TimeUtil.shortWait();
////		js.executeScript("arguments[0].scrollIntoView();", lblIssuanceCodePrefix);
//
//		highLightEle(driver, lblIssuanceCodePrefix, "lblIssuanceCodePrefix", test);
//		highLightEle(driver, valIssuanceCodePrefix, "valIssuanceCodePrefix", test);
//		highLightEle(driver, lblIssuanceCodeSuffix, "lblIssuanceCodeSuffix", test);
//		highLightEle(driver, valIssuanceCodeSuffix, "valIssuanceCodeSuffix", test);
//		highLightEle(driver, lblIssuanceCode, "lblIssuanceCode", test);
//		highLightEle(driver, valIssuanceCode, "valIssuanceCode", test);
//		click2(valPrint4, "Click on Display copy radio button.",
//				"<div><b>*</b> Display copy radio button should be clicked.</div>"
//						+ "<div><b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables should be displayed if configured.",
//				"Display copy radio button."
//						+ "<div><b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables are displayed",
//				"Display copy radio button");
//		TimeUtil.shortWait();
//		js.executeScript("arguments[0].scrollIntoView();", lblIssuanceCodePrefix);
//
//		highLightEle(driver, lblIssuanceCodePrefix, "lblIssuanceCodePrefix", test);
//		highLightEle(driver, valIssuanceCodePrefix, "valIssuanceCodePrefix", test);
//		highLightEle(driver, lblIssuanceCodeSuffix, "lblIssuanceCodeSuffix", test);
//		highLightEle(driver, valIssuanceCodeSuffix, "valIssuanceCodeSuffix", test);
//		highLightEle(driver, lblIssuanceCode, "lblIssuanceCode", test);
//		highLightEle(driver, valIssuanceCode, "valIssuanceCode", test);
//		highLightEle(driver, lblChngHistRequires, "lblChngHistRequires", test);
//		highLightEle(driver, rdoYesChngHistRequires, "rdoYesChngHistRequires", test);
//		highLightEle(driver, rdoNoChngHistRequires, "rdoNoChngHistRequires", test);
//		click2(rdoYesChngHistRequires, "Click Yes radio button of Change History Required.",
//				"Yes radio button of 'Change History Required' should be clicked",
//				"Yes radio button of 'Change History Required'.", "Yes radio button of 'Change History Required'");
//		highLightEle(driver, lblCopyCountReq, "lblCopyCountReq", test);
//		highLightEle(driver, rdoYesRequireCopyCount, "rdoYesRequireCopyCount", test);
//		highLightEle(driver, rdoNoRequireCopyCount, "rdoNoRequireCopyCount", test);
//		highLightEle(driver, lblRequestForCopy, "lblRequestForCopy", test);
//		highLightEle(driver, rdoYesRequestForCopy, "rdoYesRequestForCopy", test);
//		highLightEle(driver, rdoNoRequestForCopy, "rdoNoRequestForCopy", test);
//		highLightEle(driver, lblDocuments, "lblDocuments", test);
//		highLightEle(driver, valDocuments, "valDocuments", test);
//		highLightEle(driver, btnAddDocuments, "btnAddDocuments", test);
//		click2(btnAddDocuments, "Click on Add Item button of Document(s).",
//				"<div><b>*</b> Add Item button of Document(s) should be clicked.</div>"
//						+ "<div><b>*</b> Docs-iq Documents window should be displayed.</div>",
//				"<div><b>*</b> Add Item button of Document(s).</div>"
//						+ "<div><b>*</b> Docs-iq Documents window is displayed.</div>",
//				"Add Item button of Document(s)");
//		highLightEle(driver, lblDocs_iq_documents, "lblDocs_iq_documents", test);
//		highLightEle(driver, btnRemove_Documents, "btnRemove_Documents", test);
//		highLightEle(driver, iconSearch, "iconSearch", test);
//		highLightEle(driver, btnDocuments_advanceSearch, "btnDocuments_advanceSearch", test);
//		highLightEle(driver, btn_Close_Documents_List, "btn_Close_Documents_List", test);
//		// highLightEle(driver, txtBoxDeptGlobalsearch);
//		click2(btnRemove_Documents, "Click on Remove button.",
//				"<div><b>*</b> Remove button should be clicked.</div>"
//						+ "<div><b>*</b> Add button should be displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns should be disappeared.</div>"
//						+ "<div><b>*</b> Add button should be disabled.</div>",
//				"Revove button.</div>" + "<div><b>*</b> Add button is displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns are disappeared.</div>"
//						+ "<div><b>*</b> Add button is disabled.</div>",
//				"Revove button");
//		highLightEle(driver, iconSearch, "iconSearch", test);
//		highLightEle(driver, btnDocuments_advanceSearch, "btnDocuments_advanceSearch", test);
//		highLightEle(driver, btn_Close_Documents_List, "btn_Close_Documents_List", test);
//		highLightEle(driver, iconSearch, "iconSearch", test);
//		click2(iconSearch, "Click on Search This Page icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
//				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
//		sendKeys(txtBoxDeptGlobalsearch, "Enter valid data into the ‘Search This Page’ search textbox.", unique_Code,
//				"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
//				"Unique Code");
//		TimeUtil.shortWait();
//		try {
//
//			if (driver.findElement(By.xpath("//select[@id='DMSPrintRequest_PreDocument_selectDdl']")).isDisplayed()) {
//				highLightEle(driver, lblSearchBy_documents, "lblSearchBy_documents", test);
//				click2(searchboxDD_Documents, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search By Dropdown should be clicked."
//								+ "<div><b>*</b> The options to search with Unique Code and Document Title should be displayed.",
//						"Search By Dropdown."
//								+ "<div><b>*</b> The options to search with Unique Code and Document Title are displayed.",
//						"Search By Dropdown");
//			} else {
//				click(btnDocuments_advanceSearch, "addvanced search button");
//				highLightEle(driver, lblSearchBy_documents, "lblSearchBy_documents", test);
//				click(searchboxDD_Documents, "dropDown search By");
//			}
//		} catch (Exception e) {
//
//		}
//
//		highLightEle(driver, dd_UniqueCode, "dd_UniqueCode", test);
//		highLightEle(driver, dd_DocumentTitle, "dd_DocumentTitle", test);
//		click2(dd_UniqueCode, "Click on Unique Code option.", "Unique Code option should be clicked.",
//				"Unique Code option.", "Unique Code option");
//		highLightEle(driver, lblFind, "lblFind", test);
//		highLightEle(driver, txtFind, "txtFind", test);
//		sendKeys(txtFind, "Enter valid data into the Find  textbox.", unique_Code,
//				"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//		highLightEle(driver, lblRecordLimit, "lblRecordLimit", test);
//		highLightEle(driver, txtRcedLimit, "txtRcedLimit", test);
//		highLightEle(driver, btnApplyDocuments, "btnApplyDocuments", test);
//		click2(btnApplyDocuments, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		click2(searchboxDD_Documents, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search By Dropdown should be clicked."
//						+ "<div><b>*</b> The options to search with Unique Code and Document Title should be displayed.",
//				"Search By Dropdown."
//						+ "<div><b>*</b> The options to search with Unique Code and Document Title are displayed.",
//				"Search By Dropdown");
//		click2(dd_DocumentTitle, "Click on Document Title option.", "Document Title option should be clicked.",
//				"Document Title option.", "Document Title option");
//		highLightEle(driver, lblFind, "lblFind", test);
//		highLightEle(driver, txtFind, "txtFind", test);
//		sendKeys(txtFind, "Enter valid data into the Find textbox.", docTitle,
//				"Entered data should be displayed in the Find textbox.", "Document Title", "Document Title");
//		highLightEle(driver, lblRecordLimit, "lblRecordLimit", test);
//		highLightEle(driver, txtRcedLimit, "txtRcedLimit", test);
//		highLightEle(driver, btnApplyDocuments, "btnApplyDocuments", test);
//		click2(btnApplyDocuments, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		highLightEle(driver, btnAdd, "btnAdd", test);
//		click2(btnAdd, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div>"
//						+ "<div><b>*</b> Remove button should be displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns should be appeared.</div>"
//						+ "<div><b>*</b> Add button should be enabled.</div>",
//				"Add button.</div>" + "<div><b>*</b> Remove button is displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns are appeared.</div>"
//						+ "<div><b>*</b> Add button is enabled.</div>",
//				"Add button");
//		highLightEle(driver, btnRemove_Documents, "btnRemove_Documents", test);
//		highLightEle(driver, lblSelectditems, "lblSelectditems", test);
//		highLightEle(driver, lblClrAll, "lblClrAll", test);
//		highLightEle(driver, btnAdd2, "btnAdd2", test);
//		highLightEle(driver, btnCancelButton, "btnCancelButton", test);
//		click2(btnAdd2, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div>"
//						+ "<div><b>*</b> docs-iq Documents window should be closed"
//						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
//				"Add button." + "<div><b>*</b> docs-iq Documents window is closed", "Add button");
//		js.executeScript("arguments[0].scrollIntoView();", lblDepartments);
//
//		highLightEle(driver, lblDepartments, "lblDepartments", test);
//		highLightEle(driver, lblDepartmentNames, "lblDepartmentNames", test);
//		highLightEle(driver, valDepartmentNames, "valDepartmentNames", test);
//		highLightEle(driver, lblDocments, "lblDocments", test);
//		highLightEle(driver, valDocments, "valDocments", test);
//		highLightEle(driver, lblPreview, "lblPreview", test);
//		highLightEle(driver, btnPreview, "btnPreview", test);
//		click2(btnPreview, "Click on Preview button.",
//				"<div><b>*</b> Preview button should be clicked.</div>"
//						+ "<div><b>*</b> Document preview should be displayed.</div>",
//				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
//		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		TimeUtil.shortWait();
//		waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);
//		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
//				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Main document preview should be displayed.",
//				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
//				"Main document hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Change history hyperlink.",
//				"<div><b>*</b> Change history hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Change history preview should be displayed.",
//				"Change history hyperlink." + "<div><b>*</b> Change history preview is displayed.",
//				"Change history hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		TimeUtil.mediumWait();
//		click2(btnCloseCmpltAuditTrailsExternal, "Click on Preview close icon.",
//				"<div><b>*</b> Preview close icon should be clicked.</div>"
//						+ "<div><b>*</b> Document preview should be closed.</div>",
//				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		highLightEle(driver, lblChngHistRequires, "lblChngHistRequires", test);
//		highLightEle(driver, rdoYesChngHistRequires, "rdoYesChngHistRequires", test);
//		highLightEle(driver, rdoNoChngHistRequires, "rdoNoChngHistRequires", test);
//		highLightEle(driver, lblCopyCountReq, "lblCopyCountReq", test);
//		highLightEle(driver, rdoYesRequireCopyCount, "rdoYesRequireCopyCount", test);
//		highLightEle(driver, rdoNoRequireCopyCount, "rdoNoRequireCopyCount", test);
//		click2(rdoYesRequireCopyCount, "Click Yes radio button of 'Required Copy Count'.",
//				"Yes radio button of 'Required Copy Count' should be clicked",
//				"Yes radio button of 'Required Copy Count'.", "Yes radio button of 'Required Copy Count'");
//		highLightEle(driver, lblRequestForCopy, "lblRequestForCopy", test);
//		highLightEle(driver, rdoYesRequestForCopy, "rdoYesRequestForCopy", test);
//		highLightEle(driver, rdoNoRequestForCopy, "rdoNoRequestForCopy", test);
//		click2(rdoYesRequestForCopy, "Click Yes radio button of 'Request For Copy To'.",
//				"<div><b>*</b> Yes radio button of 'Request For Copy To' should be clicked."
//						+ "<div><b>*</b> Copy To field along with Add Item button should be displayed.",
//				"Yes radio button of 'Request For Copy To'."
//						+ "<div><b>*</b> Copy To field along with Add Item button is displayed.",
//				"Yes radio button of 'Request For Copy To'");
//		highLightEle(driver, lblCopyTo, "lblCopyTo", test);
//		highLightEle(driver, btnAddCopyTo, "btnAddCopyTo", test);
//		click2(btnAddCopyTo, "Click on Add Item button of 'Copy To'.",
//				"<div><b>*</b> Add Item button of 'Copy To' should be clicked"
//						+ "<div><b>*</b> Department List window should be dispplayed.</div>",
//				"<div><b>*</b> Add Item button of 'Request For Copy To'."
//						+ "<div><b>*</b> Department List window is dispplayed.</div>",
//				"Add Item button of 'Request For Copy To'");
//		highLightEle(driver, titleDeptList, "titleDeptList", test);
//		highLightEle(driver, iconSearchCopyToField, "iconSearchCopyToField", test);
//		highLightEle(driver, iconAdvancedSearchCopyToField, "iconAdvancedSearchCopyToField", test);
//		highLightEle(driver, btnCrossCopyToField, "btnCrossCopyToField", test);
//		// click(iconAdvancedSearchCopyToField, "iconAdvancedSearchCopyToField");
//		click2(iconSearchCopyToField, "Click on Search This Page icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
//				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
//		sendKeys(txtBoxGlobalSrchCopyToField, "Enter valid data into the ‘Search This Page’ search textbox.",
//				txtFindbox3, "Entered data should be displayed in the ‘Search This Page’ search textbox.",
//				"Unique Code", "Unique Code");
//		TimeUtil.shortWait();
//		try {
//
//			if (driver
//					.findElement(
//							By.xpath("//div[@id='DMSPrintRequest_RepDom_filterpanel']/descendant::div[3]/../label"))
//					.isDisplayed()) {
//				highLightEle(driver, lblSearchByCopyToField, "lblSearchByCopyToField", test);
//				click2(ddSearchByCopyToField, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search By Dropdown should be clicked."
//								+ "<div><b>*</b> The options to search with Unique Code and Department Name should be displayed.",
//						"Search By Dropdown."
//								+ "<div><b>*</b> The options to search with Unique Code and Department Name are displayed.",
//						"Search By Dropdown");
//			} else {
//				click(iconAdvancedSearchCopyToField, "addvanced search button");
//				highLightEle(driver, lblSearchByCopyToField, "lblSearchByCopyToField", test);
//				click(ddSearchByCopyToField, "dropDown search By");
//			}
//		} catch (Exception e) {
//
//		}
//
//		highLightEle(driver, dd_UniqueCode, "dd_UniqueCode", test);
//		highLightEle(driver, ddDepartmentname, "ddDepartmentname", test);
//		click2(dd_UniqueCode, "Click on Unique Code option.", "Unique Code option should be clicked.",
//				"Unique Code option.", "Unique Code option");
//		highLightEle(driver, lblFindCopyToField, "lblFindCopyToField", test);
//		highLightEle(driver, txtBoxCopyToField, "txtBoxCopyToField", test);
//		sendKeys(txtBoxCopyToField, "Enter valid data into the Find  textbox.", txtFindbox3,
//				"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//		highLightEle(driver, lblrecordLimitCopyToField, "lblrecordLimitCopyToField", test);
//		highLightEle(driver, txtBoxRecordLimitCopyToField, "txtBoxRecordLimitCopyToField", test);
//		highLightEle(driver, btnApplyCopyToField, "btnApplyCopyToField", test);
//		click2(btnApplyCopyToField, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		highLightEle(driver, lblSearchByCopyToField, "lblSearchByCopyToField", test);
//		click2(ddSearchByCopyToField, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search By Dropdown should be clicked."
//						+ "<div><b>*</b> The options to search with Unique Code and Department Name should be displayed.",
//				"Search By Dropdown."
//						+ "<div><b>*</b> The options to search with Unique Code and Department Name are displayed.",
//				"Search By Dropdown");
//		click2(ddDepartmentname, "Click on Document title option.", "Document title option should be clicked.",
//				"Document title option.", "Document title option");
//		highLightEle(driver, lblFindCopyToField, "lblFindCopyToField", test);
//		highLightEle(driver, txtBoxCopyToField, "txtBoxCopyToField", test);
//		sendKeys(txtBoxCopyToField, "Enter valid data into the Find  textbox.", txtFindbox4,
//				"Entered data should be displayed in the Find textbox.", "Department Name", "Department Name");
//		highLightEle(driver, lblrecordLimitCopyToField, "lblrecordLimitCopyToField", test);
//		highLightEle(driver, txtBoxRecordLimitCopyToField, "txtBoxRecordLimitCopyToField", test);
//		highLightEle(driver, btnApplyCopyToField, "btnApplyCopyToField", test);
//		click2(btnApplyCopyToField, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		waitForElementVisibile(btnAddCopyToField1);
//		highLightEle(driver, btnAddCopyToField1, "btnAddCopyToField1", test);
//		click2(btnAddCopyToField1, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div>"
//						+ "<div><b>*</b> Remove button should be displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns should be appeared.</div>"
//						+ "<div><b>*</b> Add button should be enabled.</div>",
//				"Add button.</div>" + "<div><b>*</b> Remove button is displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns are appeared.</div>"
//						+ "<div><b>*</b> Add button is enabled.</div>",
//				"Add button");
//		highLightEle(driver, btnRemoveCopyToField, "btnRemoveCopyToField", test);
//		highLightEle(driver, lblSelectedItemsCopyToField, "lblSelectedItemsCopyToField", test);
//		highLightEle(driver, lblClrAllCopyToField, "lblClrAllCopyToField", test);
//		highLightEle(driver, txtMessageCopyToField, "txtMessageCopyToField", test);
//		highLightEle(driver, btnCancelCopyToField, "btnCancelCopyToField", test);
//		highLightEle(driver, btnAddCopyToField2, "btnAddCopyToField2", test);
//		click2(btnAddCopyToField2, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div>"
//						+ "<div><b>*</b> Department List window should be closed"
//						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
//				"Add button." + "<div><b>*</b> Department List window is closed", "Add button");
//		js.executeScript("arguments[0].scrollIntoView();", lblNoOfCopies);
//		highLightEle(driver, lblNoOfCopies, "lblNoOfCopies", test);
//		highLightEle(driver, valNoOfCopies, "valNoOfCopies", test);
//		highLightEle(driver, lblPrintRange, "lblPrintRange", test);
//		highLightEle(driver, rdoAllPrintRange, "rdoAllPrintRange", test);
//		TimeUtil.shortWait();
////		highLightEle(driver, rdoPagesPrintRange, "rdoPagesPrintRange", test);
//		TimeUtil.shortWait();
//		waitForElementVisibile(rdoPagesPrintRange);
////		click2(rdoPagesPrintRange, "Click on Pages radio button of Print Range.",
////				"<div><b>*</b> Pages radio button of Print Range should be clicked.</div>"
////						+ "<div><b>*</b> Pages field along with textbox should be displayed.</div>",
////				"Pages radio button of Print Range."
////						+ "<div><b>*</b> Pages field along with textbox is displayed.</div>",
////				"Pages radio button of Print Range");
////		highLightEle(driver, lblPage, "lblPage", test);
////		highLightEle(driver, txtBoxPages, "txtMesageAtPrintRange", test);
////		highLightEle(driver, txtMesageAtPrintRange, "txtMesageAtPrintRange", test);
////		sendKeys(txtBoxPages, "Enter valid data into the Pages textbox.", txtboxPages,
////				"Entered data should be displayed in the Pages textbox.", "Page Numbers or Page Ranges",
////				"Page Numbers or Page Ranges")
//		highLightEle(driver, lblPrintRequestValidUpto, "lblPrintRequestValidUpto", test);
//		highLightEle(driver, valCalender, "valCalender", test);
//		highLightEle(driver, btnCalender, "btnCalender", test);
//		highLightEle(driver, lblPrintReason, "lblPrintReason", test);
//		highLightEle(driver, txtBoxPrintReason, "txtBoxPrintReason", test);
//		sendKeys(txtBoxPrintReason, "Enter valid data into the Print Reason textbox.", printReason,
//				"Entered data should be displayed in the Print Reason textbox.", "Print Reason", "Print Reason");
//		highLightEle(driver, btnSubmit1, "btnSubmit1", test);
//		click2(btnSubmit1, "Click on submit button.",
//				"<div><b>*</b> Submit button should be clicked.</div>"
//						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
//				"Submit button" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
//		TimeUtil.mediumWait();
//		esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_YD"),
//				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code} "
//						+ "should be displayed as confirmation message.</div>",
//				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code}"
//						+ " is displayed as confirmation message.</div>");
//		TimeUtil.mediumWait();
//		TimeUtil.shortWait();
//		// String mainDocUniqueCode;
//		// save unique code of confirmation text
//		saveUniqueCode(driver, confirmationTextApproval);
//		mainDocUniqueCode1 = ActionEngine.uniqueCode;
//		System.out.println("main Document value data=" + mainDocUniqueCode1);
//		setMainDocUniqueCode(initMainDocUniqueCode1 = mainDocUniqueCode1);
//		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode1);
//		highLightEle(driver, confirmationHeadingApproval, "Confirmation Heading Approval.", test);
//		highLightEle(driver, confirmationTextApproval, "Confirmation Text Approval.", test);
////				highLightEle(driver, btnDonePopUpRevision, "Done button.", test);
//		click2(btnDonePopUpApproval, "Click on Done button.",
//				"<div><b>*</b> Done button should be clicked.</div>"
//						+ "<div><b>*</b> Print Request Document List screen should be displayed.</div>",
//				"Done button.</div>" + "<div><b>*</b> Print Request Document List screen is displayed</div>",
//				"Done button");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		String uniquecode2 = selectingAssociate.getText();
//
////--------------------------------Second-------------------------------------------
//
//		click2(selectingAssociate, "Click on Associate Document.",
//				"<div><b>*</b> Associate Document should be clicked.</div>"
//						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
//				"Associate Document."
//						+ "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
//				"Associate Document");
//		highLightEle(driver, lblMainHeading, lblMainHeading.getText(), test);
//		highLightEle(driver, lbluniqCodePrint, "label unique code", test);
//		highLightEle(driver, valuniqCodePrint, "value unique code", test);
//		highLightEle(driver, lblDocUniqCodePrint, "label document unique code", test);
//		highLightEle(driver, valDocUniqCodePrint, "value document unique code", test);
//		highLightEle(driver, lblDocTitlePrint, "label document title", test);
//		highLightEle(driver, valDocTitlePrint, "value document title", test);
//		String documentTitle = valDocTitlePrint.getText();
//		highLightEle(driver, lblPrintRequestWorkFlow, "label print request work flow", test);
//		highLightEle(driver, valPrintRequestWorkFlow, "value print request work flow", test);
//		click2(valPrintRequestWorkFlow, "Click on work flow hyperlink.",
//				"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
//						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
//				"Work Flow hyperlink."
//						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
//				"work flow hyperlink");
//		highLightEle(driver, lblworkFlowDetails, "label work flow details", test);
//		highLightEle(driver, btncrossWorkFlowDetails, "cross button ", test);
//		highLightEle(driver, lblNoOfReviews, "label no of reviews", test);
//		highLightEle(driver, valNoOfReviews, "value no of reviews", test);
//		highLightEle(driver, lblNoOfApprovals, "label no of approvals", test);
//		highLightEle(driver, valNoOfApprovals, "value no of approvals", test);
//		highLightEle(driver, lblApproverGroupList, " Approvers Group List", test);
//		highLightEle(driver, lblUserGroupCode, "User Group Code", test);
//		highLightEle(driver, workFlowDetlblUserName, "User Name", test);
//		highLightEle(driver, workFlowDetlblRole, "Role", test);
//		highLightEle(driver, workFlowDetname1, "User Name1", test);
//		highLightEle(driver, workFlowDetname2, "User Name2", test);
//		highLightEle(driver, workFlowDetname3, "User Name3", test);
//		highLightEle(driver, workFlowDetname4, "User Name4", test);
//		highLightEle(driver, workFlowDetname5, "User Name5", test);
//		highLightEle(driver, workFlowDetname6, "User Name6", test);
//		highLightEle(driver, btnCancelWorkFlowDet, "WorkFlow Department Close Button", test);
//		click2(btncrossWorkFlowDetails, "Click on Close icon.",
//				"<div><b>*</b> Close icon should be clicked.</div>"
//						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
//						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
//				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
//						+ "<div><b>*</b> Workflow List window is displayed.</div>",
//				"Close icon");
//		highLightEle(driver, lblPrint, "Print Type", test);
//		highLightEle(driver, valPrint1, "Controlled Copy", test);
//		click2(valPrint1, "Click on Controlled Copy radio button.",
//				"Controlled copy radio button should be clicked.</div>", "Controlled copy radio button.",
//				"Controlled copy radio button");
//		highLightEle(driver, lblChngHistRequires, "Change History Required", test);
//		highLightEle(driver, rdoYesChngHistRequires, "radio button yes", test);
//		highLightEle(driver, rdoNoChngHistRequires, "radio button no", test);
//		click2(rdoYesChngHistRequires, "Click Yes radio button of Change History Required.",
//				"Yes radio button of 'Change History Required' should be clicked",
//				"Yes radio button of 'Change History Required'.", "Yes radio button of 'Change History Required'");
//		highLightEle(driver, lblCopyCountReq, "Required Copy Count", test);
//		highLightEle(driver, rdoYesRequireCopyCount, "radio button yes", test);
//		highLightEle(driver, rdoNoRequireCopyCount, "radio button no", test);
//		highLightEle(driver, lblRequestForCopy, "Request For Copy To", test);
//		highLightEle(driver, rdoYesRequestForCopy, "radio button yes", test);
//		highLightEle(driver, rdoNoRequestForCopy, "radio button no", test);
//		highLightEle(driver, lblDocuments, "label documents", test);
//		highLightEle(driver, valDocuments, "value documents", test);
//		highLightEle(driver, btnAddDocuments, "Add button", test);
//		click2(btnAddDocuments, "Click on Add Item button of Document(s).",
//				"<div><b>*</b> Add Item button of Document(s) should be clicked.</div>"
//						+ "<div><b>*</b> Docs-iq Documents window should be displayed.</div>",
//				"<div><b>*</b> Add Item button of Document(s).</div>"
//						+ "<div><b>*</b> Docs-iq Documents window is displayed.</div>",
//				"Add Item button of Document(s)");
//		highLightEle(driver, lblDocs_iq_documents, "pageTitle:- docs-iq Documents", test);
//		highLightEle(driver, btnRemove_Documents, "documents remove button", test);
//		highLightEle(driver, iconSearch, "documents search button", test);
//		highLightEle(driver, btnDocuments_advanceSearch, "documents advanced search button", test);
//		highLightEle(driver, btn_Close_Documents_List, "documents close button", test);
//		click2(btnRemove_Documents, "Click on Remove button.",
//				"<div><b>*</b> Remove button should be clicked.</div>"
//						+ "<div><b>*</b> Add button should be displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns should be disappeared.</div>"
//						+ "<div><b>*</b> Add button should be disabled.</div>",
//				"Revove button.</div>" + "<div><b>*</b> Add button is displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns are disappeared.</div>"
//						+ "<div><b>*</b> Add button is disabled.</div>",
//				"Revove button");
//		highLightEle(driver, iconSearch, "documents search button", test);
//		click2(iconSearch, "Click on Search This Page icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
//				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
////		click(btnDocuments_advanceSearch, "documents advanced searcgh button");
//		sendKeys(txtBoxDeptGlobalsearch, "Enter valid data into the ‘Search This Page’ search textbox.", uniquecode2,
//				"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
//				"Unique Code");
//		TimeUtil.shortWait();
//		try {
//
//			if (driver
//					.findElement(By
//							.xpath("//div[@id='DMSPrintRequest_PreDocument_filterpanel']/descendant::div[3]/../label"))
//					.isDisplayed()) {
//				click2(searchboxDD_Documents, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search By Dropdown should be clicked."
//								+ "<div><b>*</b> The options to search with Unique Code and Document Title should be displayed.",
//						"Search By Dropdown."
//								+ "<div><b>*</b> The options to search with Unique Code and Document Title are displayed.",
//						"Search By Dropdown");
//			} else {
//				click(btnDocuments_advanceSearch, "advanced search button");
//				highLightEle(driver, lblSearchBy_documents, "search by label documents", test);
//				click(searchboxDD_Documents, "dropDown search By");
//			}
//		} catch (Exception e) {
//
//		}
//
//		highLightEle(driver, dd_UniqueCode, "Dropdown Unique Code", test);
//		highLightEle(driver, dd_DocumentTitle, "Dropdown DocumentTitle", test);
//		click2(dd_UniqueCode, "Click on Unique Code option.", "Unique Code option should be clicked.",
//				"Unique Code option.", "Unique Code option");
//		highLightEle(driver, lblFind, "Label find", test);
//		highLightEle(driver, txtFind, "Find textBox", test);
//		sendKeys(txtFind, "Enter valid data into the Find  textbox.", uniquecode2,
//				"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//		highLightEle(driver, lblRecordLimit, "Label Records Limit", test);
//		highLightEle(driver, txtRcedLimit, "text box Records Limit", test);
//		highLightEle(driver, btnApplyDocuments, "Apply button", test);
//		click2(btnApplyDocuments, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		highLightEle(driver, lblSearchBy_documents, "search by label documents", test);
//		click2(searchboxDD_Documents, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search By Dropdown should be clicked."
//						+ "<div><b>*</b> The options to search with Unique Code and Document Title should be displayed.",
//				"Search By Dropdown."
//						+ "<div><b>*</b> The options to search with Unique Code and Document Title are displayed.",
//				"Search By Dropdown");
//		click(dd_DocumentTitle, "  document title drop down");
//		highLightEle(driver, lblFind, "Label find", test);
//		highLightEle(driver, txtFind, "Find textBox", test);
//		sendKeys(txtFind, "Enter valid data into the Find  textbox.", documentTitle,
//				"Entered data should be displayed in the Find textbox.", "Document Title", "Document Title");
//		highLightEle(driver, lblRecordLimit, "Label Records Limit", test);
//		highLightEle(driver, txtRcedLimit, "text box Records Limit", test);
//		highLightEle(driver, btnApplyDocuments, "Apply button", test);
//		click2(btnApplyDocuments, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		highLightEle(driver, btnAdd, "Add button", test);
//		click2(btnAdd, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div>"
//						+ "<div><b>*</b> Remove button should be displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns should be appeared.</div>"
//						+ "<div><b>*</b> Add button should be enabled.</div>",
//				"Add button.</div>" + "<div><b>*</b> Remove button is displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns are appeared.</div>"
//						+ "<div><b>*</b> Add button is enabled.</div>",
//				"Add button");
//		highLightEle(driver, btnRemove_Documents, "Remove button", test);
//		highLightEle(driver, lblSelectditems, "Label selected items", test);
//		highLightEle(driver, lblClrAll, "Label clear all", test);
//		highLightEle(driver, btnAdd2, "select button", test);
//		highLightEle(driver, btnCancelButton, "cancel button", test);
//		click2(btnAdd2, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div>"
//						+ "<div><b>*</b> docs-iq Documents window should be closed"
//						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
//				"Add button." + "<div><b>*</b> docs-iq Documents window is closed", "Add button");
//		js.executeScript("arguments[0].scrollIntoView();", lblDepartments);
//
//		highLightEle(driver, lblDepartments, "label departments", test);
//		highLightEle(driver, lblDepartmentNames, "Label department names", test);
//		highLightEle(driver, valDepartmentNames, "Value department names", test);
//		highLightEle(driver, lblDocments, "Label documents", test);
//		highLightEle(driver, valDocments, "Value documents", test);
//		highLightEle(driver, lblPreview, "Label preview", test);
//		highLightEle(driver, btnPreview, "Preview button", test);
//		click2(btnPreview, "Click on Preview button.",
//				"<div><b>*</b> Preview button should be clicked.</div>"
//						+ "<div><b>*</b> Document preview should be displayed.</div>",
//				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
//		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		TimeUtil.shortWait();
//		waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);
//		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Associate document hyperlink.",
//				"<div><b>*</b> Associate document hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Associate document preview should be displayed.",
//				"Associate document hyperlink." + "<div><b>*</b> Associate document preview is displayed.",
//				"Associate document hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Change history hyperlink.",
//				"<div><b>*</b> Change history hyperlink should be clicked.</div>"
//						+ "<div><b>*</b> Change history preview should be displayed.",
//				"Change history hyperlink." + "<div><b>*</b> Change history preview is displayed.",
//				"Change history hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		TimeUtil.mediumWait();
//		click2(btnCloseCmpltAuditTrailsExternal, "Click on Preview close icon.",
//				"<div><b>*</b> Preview close icon should be clicked.</div>"
//						+ "<div><b>*</b> Document preview should be closed.</div>",
//				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		highLightEle(driver, lblChngHistRequires, "Change History Required", test);
//		highLightEle(driver, rdoYesChngHistRequires, "radio button yes", test);
//		highLightEle(driver, rdoNoChngHistRequires, "radio button no", test);
////		click2(rdoYesChngHistRequires, "Click Yes radio button of Change History Required.",
////				"Yes radio button of 'Change History Required' should be clicked",
////				"Yes radio button of 'Change History Required'.", "Yes radio button of 'Change History Required'");
//		highLightEle(driver, lblCopyCountReq, "Required Copy Count", test);
//		highLightEle(driver, rdoYesRequireCopyCount, "radio button yes", test);
//		highLightEle(driver, rdoNoRequireCopyCount, "radio button no", test);
//		click2(rdoYesRequireCopyCount, "Click Yes radio button of Change History Required.",
//				"Yes radio button of 'Change History Required' should be clicked",
//				"Yes radio button of 'Change History Required'.", "Yes radio button of 'Change History Required'");
//		highLightEle(driver, lblRequestForCopy, "Request For Copy To", test);
//		highLightEle(driver, rdoYesRequestForCopy, "radio button yes", test);
//		highLightEle(driver, rdoNoRequestForCopy, "radio button no", test);
//		click2(rdoYesRequestForCopy, "Click Yes radio button of 'Request For Copy To'.",
//				"<div><b>*</b> Yes radio button of 'Request For Copy To' should be clicked."
//						+ "<div><b>*</b> Copy To field along with Add Item button should be displayed.",
//				"Yes radio button of 'Request For Copy To'."
//						+ "<div><b>*</b> Copy To field along with Add Item button is displayed.",
//				"Yes radio button of 'Request For Copy To'");
//		highLightEle(driver, lblCopyTo, "Label copy to", test);
//		highLightEle(driver, btnAddCopyTo, "Add button", test);
//		click2(btnAddCopyTo, "Click on Add Item button of 'Request For Copy To'.",
//				"<div><b>*</b> Add Item button of 'Request For Copy To' should be clicked"
//						+ "<div><b>*</b> Department List window should be dispplayed.</div>",
//				"<div><b>*</b> Add Item button of 'Request For Copy To'."
//						+ "<div><b>*</b> Department List window is dispplayed.</div>",
//				"Add Item button of 'Request For Copy To'");
//		highLightEle(driver, titleDeptList, "PageTitle :-Department List", test);
//		highLightEle(driver, iconSearchCopyToField, "Search button ", test);
//		highLightEle(driver, iconAdvancedSearchCopyToField, "Advanced search button", test);
//		highLightEle(driver, btnCrossCopyToField, "Cross button", test);
//		click2(iconSearchCopyToField, "Click on Search This Page icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
//				CommonStrings.SearchThisPageIcon_AR.getValue(), "Search This Page icon");
//		sendKeys(txtBoxGlobalSrchCopyToField, "Enter valid data into the ‘Search This Page’ search textbox.",
//				txtFindbox4, "Entered data should be displayed in the ‘Search This Page’ search textbox.",
//				"Unique Code", "Unique Code");
//		TimeUtil.shortWait();
//		try {
//
//			if (driver
//					.findElement(
//							By.xpath("//div[@id='DMSPrintRequest_RepDom_filterpanel']/descendant::div[3]/../label"))
//					.isDisplayed()) {
//				highLightEle(driver, lblSearchByCopyToField, "label dearch by", test);
//				click2(ddSearchByCopyToField, "Click on Search By Dropdown.",
//						"<div><b>*</b> Search By Dropdown should be clicked."
//								+ "<div><b>*</b> The options to search with Unique Code and Department Name should be displayed.",
//						"Search By Dropdown."
//								+ "<div><b>*</b> The options to search with Unique Code and Department Name are displayed.",
//						"Search By Dropdown");
//			} else {
//				click(iconAdvancedSearchCopyToField, "addvanced search button");
//				highLightEle(driver, lblSearchByCopyToField, "Label dearch  by", test);
//				click(ddSearchByCopyToField, "dropDown search By");
//			}
//		} catch (Exception e) {
//
//		}
//
//		highLightEle(driver, dd_UniqueCode, "Dropdown unique code", test);
//		highLightEle(driver, ddDepartmentname, "Dropdown department name", test);
//		click2(dd_UniqueCode, "Click on Unique Code option.", "Unique Code option should be clicked.",
//				"Unique Code option.", "Unique Code option");
//		highLightEle(driver, lblFindCopyToField, "Label find", test);
//		highLightEle(driver, txtBoxCopyToField, "Text box find", test);
//		sendKeys(txtBoxCopyToField, "Enter valid data into the Find  textbox.", txtFindbox3,
//				"Entered data should be displayed in the Find textbox.", "Unique Code", "Unique Code");
//		highLightEle(driver, lblrecordLimitCopyToField, "label record limit", test);
//		highLightEle(driver, txtBoxRecordLimitCopyToField, "text box record limit", test);
//		highLightEle(driver, btnApplyCopyToField, "Apply button", test);
//		click2(btnApplyCopyToField, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		highLightEle(driver, lblSearchByCopyToField, "lblSearchByCopyToField", test);
//		click2(ddSearchByCopyToField, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search By Dropdown should be clicked."
//						+ "<div><b>*</b> The options to search with Unique Code and Department Name should be displayed.",
//				"Search By Dropdown."
//						+ "<div><b>*</b> The options to search with Unique Code and Department Name are displayed.",
//				"Search By Dropdown");
//		click2(ddDepartmentname, "Click on Document title option.", "Document title option should be clicked.",
//				"Document title option.", "Document title option");
//		highLightEle(driver, lblFindCopyToField, "Label find", test);
//		highLightEle(driver, txtBoxCopyToField, "Text box find", test);
//		sendKeys(txtBoxCopyToField, "Enter valid data into the Find  textbox.", txtFindbox4,
//				"Entered data should be displayed in the Find textbox.", "Department Name", "Department Name");
//		highLightEle(driver, lblrecordLimitCopyToField, "Label record limit", test);
//		highLightEle(driver, txtBoxRecordLimitCopyToField, "Text box record limit", test);
//		TimeUtil.shortWait();
//		waitForElementVisibile(btnApplyCopyToField);
//		highLightEle(driver, btnApplyCopyToField, "Apply button", test);
//		click2(btnApplyCopyToField, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		TimeUtil.shortWait();
//		waitForElementVisibile(btnAddCopyToField1);
//		highLightEle(driver, btnAddCopyToField1, "Add button", test);
//		click2(btnAddCopyToField1, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div>"
//						+ "<div><b>*</b> Remove button should be displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns should be appeared.</div>"
//						+ "<div><b>*</b> Add button should be enabled.</div>",
//				"Add button.</div>" + "<div><b>*</b> Remove button is displayed.</div>"
//						+ "<div><b>*</b> Selected Items and Clear All coloumns are appeared.</div>"
//						+ "<div><b>*</b> Add button is enabled.</div>",
//				"Add button");
//		highLightEle(driver, btnRemoveCopyToField, "Remove button", test);
//		highLightEle(driver, lblSelectedItemsCopyToField, "Label selected items", test);
//		highLightEle(driver, lblClrAllCopyToField, "Label clear all", test);
//		highLightEle(driver, txtMessageCopyToField, "Selected item", test);
//		highLightEle(driver, btnCancelCopyToField, "Cancel button", test);
//		highLightEle(driver, btnAddCopyToField2, "Add button", test);
//		click2(btnAddCopyToField2, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div>"
//						+ "<div><b>*</b> Department List window should be closed"
//						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
//				"Add button." + "<div><b>*</b> Department List window is closed", "Add button");
//		js.executeScript("arguments[0].scrollIntoView();", lblNoOfCopies);
//		highLightEle(driver, lblNoOfCopies, "Label No of copies", test);
//		highLightEle(driver, valNoOfCopies, "Value no of copies", test);
//		highLightEle(driver, lblPrintRange, "Label print range", test);
//		highLightEle(driver, rdoAllPrintRange, "Radio button for All", test);
//		TimeUtil.shortWait();
////		highLightEle(driver, rdoPagesPrintRange, "Radio button for pages", test);
////		TimeUtil.shortWait();
////		waitForElementVisibile(rdoPagesPrintRange);
////		click2(rdoPagesPrintRange, "Click on Pages radio button of Print Range.",
////				"<div><b>*</b> Pages radio button of Print Range should be clicked.</div>"
////						+ "<div><b>*</b> Pages field along with textbox should be displayed.</div>",
////				"Pages radio button of Print Range."
////						+ "<div><b>*</b> Pages field along with textbox is displayed.</div>",
////				"Pages radio button of Print Range");
////		highLightEle(driver, lblPage, "Label pages", test);
////		highLightEle(driver, txtBoxPages, "Text box for pages", test);
////		highLightEle(driver, txtMesageAtPrintRange, "Enter Page Numbers or Page Ranges like 1,3,5-10", test);
////		sendKeys(txtBoxPages, "Enter valid data into the Pages textbox.", txtboxPages,
////				"Entered data should be displayed in the Pages textbox.", "Page Numbers or Page Ranges",
////				"Page Numbers or Page Ranges");
//		highLightEle(driver, lblPrintRequestValidUpto, "Print request valid upto", test);
//		highLightEle(driver, valCalender, "Calender button", test);
//		highLightEle(driver, lblPrintReason, "Label print reason", test);
//		highLightEle(driver, txtBoxPrintReason, "Text box print reason", test);
//		sendKeys(txtBoxPrintReason, "Enter valid data into the Print Reason textbox.", printReason,
//				"Entered data should be displayed in the Print Reason textbox.", "Print Reason", "Print Reason");
//		highLightEle(driver, btnSubmit1, "btnSubmit1", test);
//		click2(btnSubmit1, "Click on submit button.",
//				"<div><b>*</b> Submit button should be clicked.</div>"
//						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
//				"Submit button" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
//		TimeUtil.mediumWait();
//		esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_YD"),
//				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code} "
//						+ "should be displayed as confirmation message.</div>",
//				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code}"
//						+ " is displayed as confirmation message.</div>");
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		TimeUtil.shortWait();
//		// String mainDocUniqueCode;
//		// save unique code of confirmation text
//		saveUniqueCode(driver, confirmationTextApproval);
//		mainDocUniqueCode2 = ActionEngine.uniqueCode;
//		System.out.println("main Document value data=" + mainDocUniqueCode2);
//		setMainDocUniqueCode(initMainDocUniqueCode2 = mainDocUniqueCode2);
//		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode2);
//		highLightEle(driver, confirmationHeadingApproval, "Confirmation Heading Approval.", test);
//		highLightEle(driver, confirmationTextApproval, "Confirmation Text Approval.", test);
////				highLightEle(driver, btnDonePopUpRevision, "Done button.", test);
//		click2(btnDonePopUpApproval, "Click on Done button.",
//				"<div><b>*</b> Done button should be clicked.</div>"
//						+ "<div><b>*</b> Print Request Document List screen should be displayed.</div>",
//				"Done button.</div>" + "<div><b>*</b> Print Request Document List screen is displayed</div>",
//				"Done button");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
		// ----------------------All Documents---------------

		click2(selectingThirdDocument, "Click on Document UniqueCode of 'All Documents'.",

				"<div><b>*</b> Document UniqueCode of 'All Documents' should be clicked.</div>"
						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",

				"Document UniqueCode of 'All Documents'."
						+ "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
				"Document UniqueCode of 'All Documents'");

//		highLightEle(driver, lbluniqCodePrint, "Label unique code", test);
		highLightEle(driver, valuniqCodePrint, "Value unique code", test);
//		highLightEle(driver, lblDocUniqCodePrint, "Label document unique code", test);
		highLightEle(driver, valDocUniqCodePrint, "Value document unique code", test);
//		highLightEle(driver, lblDocTitlePrint, "Label document title", test);
		highLightEle(driver, valDocTitlePrint, "Value document title", test);
//		highLightEle(driver, lblPrintRequestWorkFlow, "Label print request Work Flow", test);
		click2(valPrintRequestWorkFlow, "Click on work flow hyperlink.",
				"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"work flow hyperlink");
		highLightEle(driver, lblworkFlowDetails, "label work flow detailsss", test);
		highLightEle(driver, lblNoOfReviews, "Label no of reviews", test);
		highLightEle(driver, valNoOfReviews, "Value no of reviews", test);
		highLightEle(driver, lblNoOfApprovals, "Label no of approvals", test);
		highLightEle(driver, valNoOfApprovals, "Value no of approvals", test);
		highLightEle(driver, lblApproverGroupList, " Approvers Group List", test);
		highLightEle(driver, lblUserGroupCode, "User Group Code", test);
		highLightEle(driver, workFlowDetlblUserName, "User Name", test);
		highLightEle(driver, workFlowDetlblRole, "Role", test);
		click2(buttonCloseWorkFlowDetails, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
						+ "<div><b>*</b> Workflow List window is displayed.</div>",
				"Close icon");
//		highLightEle(driver, lblPrint, "Label Print", test);
		highLightEle(driver, valPrint1, "Controlled Copy", test);
//		highLightEle(driver, valPrint2, "Un Controlled Copy", test);
//		highLightEle(driver, valPrint3, "Training Copy", test);
//		highLightEle(driver, valPrint4, "Display Copy", test);
		click2(valPrint1, "Click on Controlled Copy radio button.",
				"<div><b>*</b> Controlled copy radio button should be clicked.</div>"
						+ "<div><b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables should be displayed if configured.",
				"Controlled copy radio button."
						+ "<div><b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables are displayed",
				"Controlled copy radio button");

		// ----User group flow--------
		click4(buttonPrintRequestUserGroupAddButton, "<div><b>*</b> " + "User Group window should be displayed",
				"<div><b>*</b> " + "User Group window is displayed", "'User Group' add item button");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightEle(driver, headingUserGroupList, headingUserGroupList.getText(), test);

		click4(buttonClientSearchUserGroupIcon, "<div><b>*</b> Client Search UserGroup Icon button should be enabled.",
				"<div><b>*</b> Client Search UserGroup Icon button is enabled.", "Client Search UserGroup Icon");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click4(searchByDropDownOptions, "<div><b>*</b> DropDown button should be enabled.",
				"<div><b>*</b> DropDown button is enabled.", "Search By DropDown");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click4(selectDropDownByUniqueCode, "<div><b>*</b> DropDown button should be selected by Unique Code.",
				"<div><b>*</b> DropDown button is selected by Unique Code.", "Unique Code Option");
		sendKeys(inputFieldUserGroup, "Enter valid User Group", testData.get("UserGroupUniqueCode"),
				"valid User Group should enter", "valid 'User Group'", "User Group ");
		click4(buttonApplyUserGroup, "<div><b>*</b> Apply button should be enabled.",
				"<div><b>*</b> Apply button is enabled.", "Apply Button");

		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click4(searchByDropDownOptions, "<div><b>*</b> DropDown button should be enabled.",
				"<div><b>*</b> DropDown button is enabled.", "Search By DropDown");
		click4(selectDropDownByName, "<div><b>*</b> DropDown button should be selected by Name.",
				"<div><b>*</b> DropDown button is selected by Name.", "Name Option");
		sendKeys(inputFieldUserGroup, "Enter valid User Group", testData.get("UserGroupName"),
				"valid User Group should enter", "valid 'User Group'", "User Group ");
		click4(buttonApplyUserGroup, "<div><b>*</b> Apply button should be enabled.",
				"<div><b>*</b> Apply button is enabled.", "Apply Button");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click4(radioButtonSelectedUserGroup, "<div><b>*</b> radio button should be enabled.",
				"<div><b>*</b> radio button is enabled.", "radio Group Add Button");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click4(addButtonUserGroup, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", "User Group Add Button");
		// ===================================================
		click2(rdoNoChngHistRequires, "Click No radio button of Change History Required.",
				"No radio button of 'Change History Required' should be clicked",
				"No radio button of 'Change History Required'.", "No radio button of 'Change History Required'");
		click2(rdoYesChngHistRequires, "Click Yes radio button of Change History Required.",
				"Yes radio button of 'Change History Required' should be clicked",
				"Yes radio button of 'Change History Required'.", "Yes radio button of 'Change History Required'");
		TimeUtil.shortWait();
		highLightEle(driver, valueRequireCopyCount, "radio button yes", test);
//		highLightEle(driver, rdoNoRequireCopyCount, "radio button no", test);
//		highLightEle(driver, lblRequestForCopy, "Request For Copy To", test);
		highLightEle(driver, rdoYesRequestForCopy, "radio button yes", test);
		highLightEle(driver, rdoNoRequestForCopy, "radio button no", test);
//		highLightEle(driver, lblDocuments, "label documents", test);
		highLightEle(driver, valDocuments, "value documents", test);
		js.executeScript("arguments[0].scrollIntoView();", lblDepartments);

		highLightEle(driver, lblDepartments, "Label departments", test);
		highLightEle(driver, lblDepartmentNames, "Label department names", test);
		highLightEle(driver, valDepartmentNames, valDepartmentNames.getText(), test);
		highLightEle(driver, lblDocments, "Label documents  ", test);
		highLightEle(driver, valDocments, valDocments.getText(), test);
		highLightEle(driver, lblPreview, "Label preview", test);
		highLightEle(driver, btnPreview, "preview button", test);
		click2(btnPreview, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.</div>",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main document hyperlink.",
				"<div><b>*</b> Main document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document preview should be displayed.",
				"Main document hyperlink." + "<div><b>*</b> Main document preview is displayed.",
				"Main document hyperlink");

		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();

		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
				"Main document change history hyperlink."
						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
				"Main document change history hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingForSmallDoc();
		scrollUpMethodUsingForSmallDoc();
		TimeUtil.shortWait();
		highLightEle(driver, hyperLinkAssociatePreviewApprovalAudit, "Hyper link for associate preview", test);
		click2(hyperLinkAssociatePreviewApprovalAudit, "Click on Associate document hyperlink.",
				"<div><b>*</b> Associate document hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Associate document preview should be displayed.",
				"Associate document hyperlink." + "<div><b>*</b> Associate document preview is displayed.",
				"Associate document hyperlink");
		TimeUtil.shortWait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		click2(hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
				"Click on Associate document change history hyperlink.",
				"<div><b>*</b> Associate document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Associate document change history preview should be displayed.</div>",
				"Associate document change history hyperlink."
						+ "<div><b>*</b> Associate document change history preview is displayed.</div>",
				"Associate document change history hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseCmpltAuditTrailsExternal, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		js.executeScript("arguments[0].scrollIntoView();", lblNoOfCopies);
//		highLightEle(driver, lblNoOfCopies, "Label no of copies", test);
		highLightEle(driver, valNoOfCopies, "Value no of copies", test);
//		highLightEle(driver, lblPrintRange, "Label print range", test);
//		highLightEle(driver, lblPrintRequestValidUpto, "Label print request valid upto", test);
		highLightEle(driver, valCalender, "Calender", test);
//		highLightEle(driver, lblPrintReason, "Label print reason", test);
//		highLightEle(driver, txtBoxPrintReason, "Text box Print reason", test);
		sendKeys(txtBoxPrintReason, "Enter valid data into the Print Reason textbox.", testData.get("printReason"),
				"Entered data should be displayed in the Print Reason textbox.", "Print Reason", "Print Reason");

//		TimeUtil.mediumWait();
//		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("applicationUrl"))) {
//			esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_YD"),
//					"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code} "
//							+ "should be displayed as confirmation message.</div>",
//					"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code}"
//							+ " is displayed as confirmation message.</div>");
//		} else {
//			esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_320_YD"),
//					"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code} "
//							+ "should be displayed as confirmation message.</div>",
//					"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code}"
//							+ " is displayed as confirmation message.</div>");
//		}
		click3(btnSubmit1, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD"));
		TimeUtil.shortWait();

		saveUniqueCode(driver, confirmationTextApproval);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();

	}

}
