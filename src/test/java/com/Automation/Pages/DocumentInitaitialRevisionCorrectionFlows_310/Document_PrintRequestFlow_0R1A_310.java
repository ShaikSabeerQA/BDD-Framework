package com.Automation.Pages.DocumentInitaitialRevisionCorrectionFlows_310;

import java.awt.AWTException;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Base.TestEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

/*
 * This class is for Document print request initiation ,return , re-initiation,  and
 * approval flow  with audit trails  
 */
public class Document_PrintRequestFlow_0R1A_310 extends ActionEngine {

	public static String PrintidUniqueCode = "";

	public static String initMainDocUniqueCode1 = "";

	public static String mainDocUniqueCode1;

	public static String getMainDocUniqueCode1() {// Accessor

		return initMainDocUniqueCode1;

	}

	public static void setMainDocUniqueCode1(String mainDocUniqueCode1) {// Mutator

		initMainDocUniqueCode1 = mainDocUniqueCode1;

	}

	public static String initMainDocUniqueCode2 = "";

	public static String mainDocUniqueCode2;

	public static String getMainDocUniqueCode2() {// Accessor

		return initMainDocUniqueCode2;

	}

	public static void setMainDocUniqueCode2(String mainDocUniqueCode2) {// Mutator

		initMainDocUniqueCode2 = mainDocUniqueCode2;

	}

	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='Print Request']")
	WebElement subMenuprintRequest;

	@FindBy(id = "select2-SearchType-container")
	WebElement searchBy_Dropdown;

	@FindBy(xpath = "//div[@id='loadingBar']/following-sibling::span/span/child::span/following-sibling::span/ul/li[2]")
	WebElement option_Main_Document_Type;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement like_Textbox_MainDocumentType;

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement apply_Button;

	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement dropdown_UniqueCode;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[2]")
	WebElement dropDown_PrintUniqCode_Reinitiation;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement docUniqueCode_TextBox;// Document Unique Code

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
	WebElement printRequestWorkFlow_HyperLink;

	@FindBy(xpath = "//button[@id='WorkFlowDetcancelBtn']")
	WebElement closeButton_printRequestWorkFlow_HyperLink;
    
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

	@FindBy(xpath = "//button[@id='DMSPrintRequest_UserGroup_selectBtn']")
	WebElement btnAdd_PrintUserGroup;

	@FindBy(xpath = "//button[@id='DMSPrintRequest_PreDocument_selectBtn']")
	WebElement btnAdd2;

	@FindBy(id = "DMSPrintRequest_PreDocument_cancelBtn")
	WebElement btnCancelButton;

	@FindBy(xpath = "(//th[text()=' Selected Items'])[1]")
	WebElement lblSelectditems;

	@FindBy(xpath = "//span[text()='Clear All']/..")
	WebElement lblClrAll;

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
	
	@FindBy(xpath = "//span[@id = 'DMSPrintRequest_DocumentPrintTypes_0__PrintType-error']")
	WebElement errorMessagePrintrequestinitiationMainDocument;
	@FindBy(xpath = "//span[@id = 'DMSPrintRequest_DocumentPrintTypes_1__PrintType-error']")
	WebElement errorMessagePrintrequestinitiationAssocDocument;
	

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
	
	//label[text() = 'Print Request Unique Code']/following::label[1]
	@FindBy(xpath = "//label[text() = 'Print Request Unique Code']/following::label[1]")
	WebElement printRequestUniqueCodeapproval;
	//label[text() = 'Document Unique Code']/following::label[1]
	@FindBy(xpath = "//label[text() = 'Document Unique Code']/following::label[1]")
	WebElement documentuniuecode;
	//label[text() = 'Document Title']/following::label[1]
	@FindBy(xpath = "//label[text() = 'Document Title']/following::label[1]")
	WebElement documentTitle;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::tr/child::td[contains(text(),'All Documents')]")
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

	@FindBy(xpath = "//input[@class='select2-search__field']/../following-sibling::span/ul/li[text()='Print Request Unique Code']")
	WebElement printRequestUniqueCode;

	// search by label
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	@FindBy(xpath = "//li[text()='Print Request Unique Code']")
	WebElement ddAppPrintDocUniqCode;
	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;
	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocAT;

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

	@FindBy(xpath = "//span[@title='Print Request Re-Initiation']")
	WebElement printRe_initiation_Dashboard;

	@FindBy(xpath = "//div[@class='arrow-left position-absolute']/following-sibling::a[text()='Document Manager']")
	WebElement docManagerMenu;
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docPrepReviAuditTrails;
	// popup button Audit trails
		@FindBy(className = "popup-close-button")
		WebElement btnPopupAT;
	
	
	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0132")
	WebElement docPrintrequestSubMenu;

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
	@FindBy(id = "WorkFlowDetCloseBtn")
	WebElement btncrossWorkFlowDetails;

	@FindBy(xpath = "//button[@id='WorkFlowDetBtn']")
	WebElement valPrintRequestWorkFlow;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement printRequest_UniqueCode_Textbox;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;
	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[text()='Document Unique Code']")
	WebElement label_DocumentUniquecode;
	//ul[@id='select2-SearchType-results']/li[text()='Print Request Unique Code']
	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[text()='Print Request Unique Code']")
	WebElement label_printrequestDocumentUniquecode;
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

	// Approved radio button
	@FindBy(xpath = "//div[@id='ListTabStd_wrapper']/descendant::tbody/tr[1]/td/input")
	WebElement remarksReasons_RadioButton;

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

	@FindBy(xpath = "//span[@id='select2-DMSPrintRequest_DocumentPrintTypes_0__PrintType-container']")
	WebElement maindocument_printtype;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement maindocument_printtypetextbox;

	@FindBy(xpath = "//input[@class='select2-search__field']/parent::span/following-sibling::span/child::ul/child::li[1]")
	WebElement PrintType;

	@FindBy(xpath = "//span[@id='select2-DMSPrintRequest_DocumentPrintTypes_1__PrintType-container']")
	WebElement ass_printtype;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement ass_printtypetextbox;

	@FindBy(xpath = "//input[@class='select2-search__field']/parent::span/following-sibling::span/child::ul/child::li[1]")
	WebElement ass_selectprinttype;

	@FindBy(xpath = "//label[text()='User Group']")
	WebElement lblusergroup;

	@FindBy(id = "btnModal_DMSPrintRequest_UserGroup")
	WebElement usergroupaddbtn;

	@FindBy(xpath = "//span[text()='User Group List']")
	WebElement usergrouplistlbl;

	@FindBy(xpath = "//div[@class='popup-search-div']/div/label")
	WebElement lblsearchby1;

	@FindBy(id = "select2-DMSPrintRequest_UserGroup_selectDdl-container")
	WebElement searchbytxtbox;

	@FindBy(xpath = "//div[@class='col-sm-6']/label[text()='Find']")
	WebElement lblfind1;

	@FindBy(id = "DMSPrintRequest_UserGroup_FindTxt")
	WebElement findtxtbox;

	@FindBy(xpath = "//div[@id='DMSPrintRequest_UserGroupCodeDiv']")
	WebElement usergrpval1;

	@FindBy(xpath = "//div[@class='col-sm-6']/label[text()='Records Limit']")
	WebElement lblrcrd1;

	@FindBy(id = "DMSPrintRequest_UserGroup_RecordLimit")
	WebElement rcrdtxtbox;

	@FindBy(id = "DMSPrintRequest_UserGroup_DisplayBtn")
	WebElement btnapply;

	@FindBy(xpath = "//button[@id='UserGrpDetBtn_0']")
	WebElement usergrpval;

	@FindBy(xpath = "//button[@id='UserGrpDetBtn_0']/../child::input")
	WebElement radiobtn;

	@FindBy(xpath = "//ul[@id='select2-DMSPrintRequest_UserGroup_selectDdl-results']/li")
	WebElement dducode;

	@FindBy(xpath = "//ul[@id='select2-DMSPrintRequest_UserGroup_selectDdl-results']/li[@class='select2-results__option select2-results__option--highlighted']")
	WebElement ddname1;

	@FindBy(xpath = "//div[@class='form-group']/label")
	WebElement prUcode;

	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement lbldocucode;

	@FindBy(xpath = "//label[text()='Document Unique Code']/following-sibling::div/child::label")
	WebElement docucodeval;

	// ----------------------Print----------------------------------
	@FindBy(xpath = "//span[text()='Print']//parent::li")
	WebElement printMenu;

	@FindBy(xpath = "//a[text()='Print']")
	WebElement printhyperlink;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/td[6]/child::a")
	WebElement printicon;

	@FindBy(id = "select2-PrinterSelList-container")
	WebElement printdropdown;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement printdrivertetbox;

	@FindBy(xpath = "//button[text()='OK']")
	WebElement printOk;

	@FindBy(xpath = "//input[@id='fileInput']/following-sibling::span/descendant::li")
	WebElement printdiverval;

	@FindBy(id = "btnPrint")
	WebElement printbutton;

	@FindBy(xpath = "//button[@id='OkBtn']")
	WebElement okButton;

	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement document_Tasks;
	@FindBy(xpath = "//input[@id='PrintType_0']")
	WebElement radioButton_PrintType;
	
	@FindBy(xpath = "//input[@value= '< System Generated >']")
	WebElement printrequestUniqucodeSystemGenerated;
	
	@FindBy(xpath = "//input[@value= '< System Generated >']")
	WebElement printrequestUniqucodereintiation;;
	
	@FindBy(xpath = "//label[@for = 'DMSPrintRequest_DocumentuCode']/following::label[1]")
	WebElement printrequestuniquecodelabel;
	
	
	
	@FindBy(xpath = "//label[@for = 'DMSPrintRequest_PrintReqDesc']/following::label[1]")
	WebElement printrequestDocumenttitle;
	
	  //div[@class = 'table-responsive DocTble']/descendant::label[6]
	
	@FindBy(xpath = "//div[@class = 'table-responsive DocTble']/descendant::label[6]")
	WebElement printRequestMainDocumentUniqueCode;
	@FindBy(xpath = "//div[@class = 'table-responsive DocTble']/descendant::label[7]")
	WebElement printRequestMainDocumentUniqueCodeissuancecodeprefix;
	@FindBy(xpath = "//div[@class = 'table-responsive DocTble']/descendant::label[8]")
	WebElement printRequestMainDocumentUniqueCodeissuancecodesuffix;
	@FindBy(xpath = "//div[@class = 'table-responsive DocTble']/descendant::label[9]")
	WebElement printRequestMainDocumentUniqueCodeissuancecode;
	//div[@class = 'table-responsive DocTble']/descendant::label[10]
	@FindBy(xpath = "//div[@class = 'table-responsive DocTble']/descendant::label[10]")
	WebElement printRequestAssoDocumentUniqueCode;
	

	@FindBy(xpath = "//div[@class = 'table-responsive DocTble']/descendant::label[11]")
	WebElement printRequestAssDocumentUniqueCodeissuancecodeprefix;
	@FindBy(xpath = "//div[@class = 'table-responsive DocTble']/descendant::label[12]")
	WebElement printRequestAssDocumentUniqueCodeissuancecodesuffix;
	@FindBy(xpath = "//div[@class = 'table-responsive DocTble']/descendant::label[13]")
	WebElement issuancecodeAss;
	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0132']")
	WebElement PrintrequestAuditTrails;
	

	//label[normalize-space()='Unique Code']/following::span[1]
	@FindBy(xpath = "//label[normalize-space()='Unique Code']/following::span[1]")
	WebElement UniquecodeauditTrails;


	//label[normalize-space()='Document Unique Code']/following::span[1]

	@FindBy(xpath = "//label[normalize-space()='Document Unique Code']/following::span[1]")
	WebElement DocUniquecodeauditTrails;

	//label[normalize-space()='Document Title']/following::span[1]
	@FindBy(xpath = "//label[normalize-space()='Document Title']/following::span[1]")
	WebElement DocumentTitleaudittrails;
	
	//label[normalize-space()='Documents']/following::label[5]
	@FindBy(xpath = "//label[normalize-space()='Documents']/following::label[5]")
	WebElement Documentsaudittrails;

	@FindBy(xpath = "//*[@id=\"CompareTRN\"]/div[2]/div/div[5]/div/div/div/table/tbody/tr[1]/td[3]/span")
	WebElement printTypeaudittrails;
	
	
	
	//label[@id = 'IssPrefix_42399']
	
	@FindBy(xpath = "//div[@class='table-responsive printtypeTblrel  my-3']//table//tr[1]/td[4]/label")
	WebElement issuancecodePrefix;
	//WorkFlowDetBtn


	//span[@id = 'WorkFlowDetCloseBtn']
	
	/*
	 * 
	 * This Method is for Document print request initiation transaction
	 */

	public void PrintRequest_Registration_Initiation_310_withoutprinttype(HashMap<String, String> testData) throws Throwable {

		 String uniquecode1 = "2025320QualiSection114-000";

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
		TimeUtil.longwait();
		click2(subMenuprintRequest, "Click on Print Request menu.</div>",
				"<div><b>*</b> Print Request menu shoudd be clicked.</div>"
						+ "<div><b>*</b> Print Request Main Document Type List screen should be displayed</div>.</div>"
						+ "<div><b>*</b> Print Request Main Document Type List screen is displayed.</div>",
				"Print Request menu.", "Print Request menu");
		switchToBodyFrame(driver);
//
	//Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		TimeUtil.longwait();
	//	TimeUtil.longwait();
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description are displayed.</div>",
				"Search By Dropdown");

		click2(option_Main_Document_Type, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>"
						+ "<div><b>*</b>Like textbox should be displayed.</div>",
				"Main Document Type option.</div>" + "<div><b>*</b> Like textbox is displayed.</div>",
				"Main Document Type option");

		sendKeys(like_Textbox_MainDocumentType, "Enter valid Main Document Type into the Like textbox.",
				testData.get("mainDocType") + "%",
				"Entered Main Document Type should be displayed in the Like textbox.", "Document Type.</div>",
				"Main Document Type");

		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.mediumWait();

		click2(selectingDocument, "Click on Main Document displayed based on search criteria.",
				"<div><b>*</b> Main Document displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Print Request Main Document(s) List screen should be displayed.</div>",
				"Main Document displayed based on search criteria."
						+ "<div><b>*</b> Print Request Main Document(s) List screen is displayed.</div>",
				"Main Document appeared based on search criteria");

		TimeUtil.longwait();

		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title, "
						+ "and Preparation Request Initiated Between should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title,"
						+ " and Preparation Request Initiated Between are displayed.</div>",
				"Search By Dropdown");

		click2(dropdown_UniqueCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option." + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
//String uniqueCode="1822025SPPD34-000";
		sendKeys(docUniqueCode_TextBox, "Enter valid Doc.Unique code into the textbox.", uniquecode1,
				"Entered Doc.Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");

		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on the Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked."
						+ "<div><b>*</b> Print Request Document List screen should be displayed.",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Print Request Document List screen is displayed.",
				"Record displayed based on search criteria");

//		// ----------------------Print Initiation For All Documents---------------
		TimeUtil.mediumWait();
		click2(selectingThirdDocument, "Click on Document UniqueCode of 'All Documents'.",
				"<div><b>*</b> Document UniqueCode of 'All Documents' should be clicked.</div>"
						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
				"Document UniqueCode of 'All Documents'."
						+ "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
				"Document UniqueCode of 'All Documents'");
		// ----------------------Print Initiation For main  Document---------------
		TimeUtil.mediumWait();
//		click2(selectingDocument, "Click on Document UniqueCode of 'All Documents'.",
//				"<div><b>*</b> Document UniqueCode of 'All Documents' should be clicked.</div>"
//						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
//				"Document UniqueCode of 'All Documents'."
//						+ "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
//				"Document UniqueCode of 'All Documents'");
		
		TimeUtil.shortWait();
		
	highLightEle(driver, printrequestUniqucodeSystemGenerated, "printrequestUniqucodeSystemGenerated.", test);
		
        WebElement inputElement = driver.findElement(By.id("DMSPrintRequest_PrintReqCode"));
//        // Get the value of the input element
        String value = inputElement.getAttribute("value");
//
//        // Print the value to verify
//        System.out.println("Value of the input element: " + value);
		highLightEle(driver,printrequestuniquecodelabel, "printrequestUniqucodeSystemGenerated.", test);
//		
//		
		highLightEle(driver,printrequestDocumenttitle, "printrequestDocumenttitle", test);
		
		
		String text = printrequestuniquecodelabel.getText();
		System.out.println("document unique code" +text);
		
		
		click2(printRequestWorkFlow_HyperLink, "Click on work flow hyperlink.",
				"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"work flow hyperlink");

		click2(closeButton_printRequestWorkFlow_HyperLink, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
						+ "<div><b>*</b> Workflow List window is displayed.</div>",
				"Close icon");
		
		
		
		
		highLightEle(driver,printRequestMainDocumentUniqueCode, "printRequestMainDocumentUniqueCode", test);
		
		verifyExactCaption(printRequestMainDocumentUniqueCode,printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
		
		
		checkIsElemetPresent(maindocument_printtype);
		if (isElemetPresent) {

			click2(maindocument_printtype, "Click on Main document print Type dropdown.",
					"<div><b>*</b> Main document print Type dropdown should be clicked."
							+ "<div><b>*</b> Print Type options should be displayed.</div>",
					"Main document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
					"Main document print Type dropdown");
			TimeUtil.shortWait();
			
			sendKeys(maindocument_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
					CommonStrings.printType1.getValue(),
					"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
					"Print Type textbox");
			TimeUtil.shortWait();
			
			click2(PrintType, "Click on appeared print type based on search critera.",
					"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
					"Print Type option");
			TimeUtil.shortWait();
			
		}
//		TimeUtil.shortWait();
//		
//	   highLightEle(driver,printRequestMainDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//		String expectedvalue = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+value;
//		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecodeprefix,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCode");
//		TimeUtil.shortWait();
//		
//		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecode,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode")+"<Print Running No>" ,"printRequestMainDocumentUniqueCode");
//		
//////		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecodesuffix,testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCodesuffix");
////            String actual = (printRequestMainDocumentUniqueCodeissuancecode.getText());
////            System.out.println(actual+ " " + "actual");
////            String expected = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+"<Print Running No>"+value+testData.get("mainDocType")+"000"+testData.get("Plantcode");
////           // System.out.println(expected+ " " + "expected");
////		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecode,expected,"printRequestMainDocumentUniqueCode");
////
////		//Document_PreparationFlow_2R1A_310.getUniqueCode();
////		//incrementLastNumber
//	String text1 = printRequestMainDocumentUniqueCode.getText();
//	String updatedText = incrementLastNumber(text1);
//		verifyExactCaption( printRequestAssoDocumentUniqueCode,updatedText,"printRequestMainDocumentUniqueCode");
//
//			
			click2(ass_printtype, "Click on Associate document print Type dropdown.",
					"<div><b>*</b> Associate document print Type dropdown should be clicked."
							+ "<div><b>*</b> Print Type options should be displayed.</div>",
					"Associate document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
					"Associate document print Type dropdown");
			sendKeys(ass_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
					CommonStrings.printType1.getValue(),
					"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
					"Print Type textbox");
			click2(ass_selectprinttype, "Click on appeared print type based on search critera.",
					"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
					"Print Type option");
//			
//			TimeUtil.shortWait();
//			 String text2 = printRequestAssoDocumentUniqueCode.getText();
//			 highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//				String sec ="Section1";
//			
	// verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodeprefix,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode"),"printRequestMainDocumentUniqueCode");

	 
	 //
//		 
//		 TimeUtil.shortWait();
//		highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//		 TimeUtil.shortWait();
//		String ass = "Associate-Annexture000";
//		
//			verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodesuffix,value+ass,"printRequestMainDocumentUniqueCode");
//			 TimeUtil.shortWait();
//		highLightEle(driver, issuancecodeAss, "printRequestMainDocumentUniqueCode", test);
//		 TimeUtil.shortWait();
//	verifyExactCaption( issuancecodeAss,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode")+"<Print Running No>","printRequestMainDocumentUniqueCode");
//
//			
//			
//		
//		
		
//------------------------------------------------------------		
		
//		click2(usergroupaddbtn, "Click on Add Item button for User Group.",
//				"<div><b>*</b> Add Item button for User Group should be clicked.</div><div><b>*</b> User Group List window should be displayed.</div>",
//				"Add Item button for User Group.</div><div><b>*</b> User Group List window is displayed.</div>",
//				"Add Item button for User Group");
//		TimeUtil.mediumWait();
//		click2(searchbytxtbox, "Click on Serach By Dropdown",
//				"<div><b>*</b> Search by Dropdown should be clicked.</div><div><b>*</b> Options to select 'Unique Code' and 'Name' should be displayed.</div>",
//				"Search by Dropdown,</div><div><b>*</b> Options to select 'Unique Code' and 'Name' is displayed.</div>",
//				"Search by Dropdown");
//		highLightEle(driver, dducode, "Search By Dropdown Uniquecode", test);
//		click2(dducode, "Click on Unique Code option.", "<div><b>*</b> Unique Code option should be clicked.</div>",
//				"Unique Code option.", "Unique Code Option");
//		sendKeys(findtxtbox, "Enter valid Unique Code into Find textbox.", testData.get("userGroup"),
//				"Unique Code should be entered and displayed in the Find textbox.", "Unique Code", "Unique Code");
//		highLightEle(driver, btnapply, "Apply button", test);
//		click2(btnapply, "Click on Apply button.",
//				"<div><b>*</b> Apply button should be clicked.</div><div><b>*</b> Records should be displayed based on the seacrh criteria.</div>",
//				"Apply button.</div><div><b>*</b> Records are displayed based on the seacrh criteria.</div>",
//				"Apply button");
//		TimeUtil.mediumWait();
//		highLightEle(driver, usergrpval, usergrpval.getText(), test);
//		click2(radiobtn, "Click on Radio btton.",
//				"<div><b>*</b> Radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
//				"Radio button.<div><div><b>*</b> Add button is enabled.</div>", "Radio button");
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		click2(btnAdd_PrintUserGroup, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Print Request Registration Initiation screen should be displyed.</div>",
//				"Add button.</div><div><b>*</b> Print Request Registration Initiation screen is displyed.</div>",
//				"Add button");

//		TimeUtil.shortWait();
//		TimeUtil.mediumWait();
		
//
		
//		----------------------------------------------------------------------------
		scrollToViewElement(lblNoOfCopies);
		
		

		sendKeys(txtBoxPrintReason, "Enter valid data into the Print Reason textbox.", testData.get("printReason"),
				"Entered data should be displayed in the Print Reason textbox.", "Print Reason", "Print Reason");

		click2(btnSubmit1, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");

		
		highLightEle(driver,errorMessagePrintrequestinitiationMainDocument, "Search By Dropdown Uniquecode", test);
//		//negative sceanrio validation without entering print type
//		
		verifyExactCaption(errorMessagePrintrequestinitiationMainDocument,testData.get("error message print Request initiation"), "The PrintType field is required error message.");
//     
		highLightEle(driver,errorMessagePrintrequestinitiationAssocDocument, "Search By Dropdown Uniquecode", test);
		verifyExactCaption(errorMessagePrintrequestinitiationAssocDocument,testData.get("error message print Request initiation"), "The PrintType field is required error message.");

//	
	}
	/*
	 * 
	 * This Method is for Document print request initiation transaction
	 */

	public void PrintRequest_Registration_Initiation_withUserGroup(HashMap<String, String> testData) throws Throwable {

		 //String uniquecode1 = "2025320QualiSection114-000";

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
		TimeUtil.longwait();
		click2(subMenuprintRequest, "Click on Print Request menu.</div>",
				"<div><b>*</b> Print Request menu shoudd be clicked.</div>"
						+ "<div><b>*</b> Print Request Main Document Type List screen should be displayed</div>.</div>"
						+ "<div><b>*</b> Print Request Main Document Type List screen is displayed.</div>",
				"Print Request menu.", "Print Request menu");
		switchToBodyFrame(driver);
//
	//Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		TimeUtil.longwait();
	//	TimeUtil.longwait();
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description are displayed.</div>",
				"Search By Dropdown");

		click2(option_Main_Document_Type, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>"
						+ "<div><b>*</b>Like textbox should be displayed.</div>",
				"Main Document Type option.</div>" + "<div><b>*</b> Like textbox is displayed.</div>",
				"Main Document Type option");

		sendKeys(like_Textbox_MainDocumentType, "Enter valid Main Document Type into the Like textbox.",
				testData.get("mainDocType") + "%",
				"Entered Main Document Type should be displayed in the Like textbox.", "Document Type.</div>",
				"Main Document Type");

		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.mediumWait();

		click2(selectingDocument, "Click on Main Document displayed based on search criteria.",
				"<div><b>*</b> Main Document displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Print Request Main Document(s) List screen should be displayed.</div>",
				"Main Document displayed based on search criteria."
						+ "<div><b>*</b> Print Request Main Document(s) List screen is displayed.</div>",
				"Main Document appeared based on search criteria");

		TimeUtil.longwait();

		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title, "
						+ "and Preparation Request Initiated Between should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title,"
						+ " and Preparation Request Initiated Between are displayed.</div>",
				"Search By Dropdown");

		click2(dropdown_UniqueCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option." + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
String uniquecode="1822025SPPD34-000";
		sendKeys(docUniqueCode_TextBox, "Enter valid Doc.Unique code into the textbox.", uniquecode,
				"Entered Doc.Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");

		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on the Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked."
						+ "<div><b>*</b> Print Request Document List screen should be displayed.",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Print Request Document List screen is displayed.",
				"Record displayed based on search criteria");

//		// ----------------------Print Initiation For All Documents---------------
		TimeUtil.mediumWait();
		click2(selectingThirdDocument, "Click on Document UniqueCode of 'All Documents'.",
				"<div><b>*</b> Document UniqueCode of 'All Documents' should be clicked.</div>"
						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
				"Document UniqueCode of 'All Documents'."
						+ "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
				"Document UniqueCode of 'All Documents'");
		// ----------------------Print Initiation For main  Document---------------
		TimeUtil.mediumWait();
//		click2(selectingDocument, "Click on Document UniqueCode of 'All Documents'.",
//				"<div><b>*</b> Document UniqueCode of 'All Documents' should be clicked.</div>"
//						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
//				"Document UniqueCode of 'All Documents'."
//						+ "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
//				"Document UniqueCode of 'All Documents'");
		
		TimeUtil.shortWait();
		
	highLightEle(driver, printrequestUniqucodeSystemGenerated, "printrequestUniqucodeSystemGenerated.", test);
		
        WebElement inputElement = driver.findElement(By.id("DMSPrintRequest_PrintReqCode"));
//        // Get the value of the input element
        String value = inputElement.getAttribute("value");
//
//        // Print the value to verify
//        System.out.println("Value of the input element: " + value);
		highLightEle(driver,printrequestuniquecodelabel, "printrequestUniqucodeSystemGenerated.", test);
//		
//		
		highLightEle(driver,printrequestDocumenttitle, "printrequestDocumenttitle", test);
		
		
		String text = printrequestuniquecodelabel.getText();
		System.out.println("document unique code" +text);
		
		
		click2(printRequestWorkFlow_HyperLink, "Click on work flow hyperlink.",
				"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"work flow hyperlink");

		click2(closeButton_printRequestWorkFlow_HyperLink, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
						+ "<div><b>*</b> Workflow List window is displayed.</div>",
				"Close icon");
		
		
		
		
		highLightEle(driver,printRequestMainDocumentUniqueCode, "printRequestMainDocumentUniqueCode", test);
		
		verifyExactCaption(printRequestMainDocumentUniqueCode,printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
		
		
		checkIsElemetPresent(maindocument_printtype);
		if (isElemetPresent) {

			click2(maindocument_printtype, "Click on Main document print Type dropdown.",
					"<div><b>*</b> Main document print Type dropdown should be clicked."
							+ "<div><b>*</b> Print Type options should be displayed.</div>",
					"Main document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
					"Main document print Type dropdown");
			TimeUtil.shortWait();
			
			sendKeys(maindocument_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
					CommonStrings.printType1.getValue(),
					"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
					"Print Type textbox");
			TimeUtil.shortWait();
			
			click2(PrintType, "Click on appeared print type based on search critera.",
					"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
					"Print Type option");
			TimeUtil.shortWait();
			
		}
		TimeUtil.shortWait();
		
	   highLightEle(driver,printRequestMainDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
		String expectedvalue = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+value;
		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecodeprefix,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCode");
		TimeUtil.shortWait();
		
		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecode,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode")+"<Print Running No>" ,"printRequestMainDocumentUniqueCode");
		
//		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecodesuffix,testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCodesuffix");
//            String actual = (printRequestMainDocumentUniqueCodeissuancecode.getText());
//            System.out.println(actual+ " " + "actual");
//            String expected = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+"<Print Running No>"+value+testData.get("mainDocType")+"000"+testData.get("Plantcode");
//           // System.out.println(expected+ " " + "expected");
//		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecode,expected,"printRequestMainDocumentUniqueCode");

		//Document_PreparationFlow_2R1A_310.getUniqueCode();
		//incrementLastNumber
//	String text1 = printRequestMainDocumentUniqueCode.getText();
//	String updatedText = incrementLastNumber(text1);
//		verifyExactCaption( printRequestAssoDocumentUniqueCode,updatedText,"printRequestMainDocumentUniqueCode");

			
			click2(ass_printtype, "Click on Associate document print Type dropdown.",
					"<div><b>*</b> Associate document print Type dropdown should be clicked."
							+ "<div><b>*</b> Print Type options should be displayed.</div>",
					"Associate document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
					"Associate document print Type dropdown");
			sendKeys(ass_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
					CommonStrings.printType1.getValue(),
					"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
					"Print Type textbox");
			click2(ass_selectprinttype, "Click on appeared print type based on search critera.",
					"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
					"Print Type option");
			
			TimeUtil.shortWait();
			 String text2 = printRequestAssoDocumentUniqueCode.getText();
			 highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
				String sec ="Section1";
//			
	 verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodeprefix,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode"),"printRequestMainDocumentUniqueCode");

	 
	 //
//		 
//		 TimeUtil.shortWait();
//		highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//		 TimeUtil.shortWait();
//		String ass = "Associate-Annexture000";
//		
//			verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodesuffix,value+ass,"printRequestMainDocumentUniqueCode");
//			 TimeUtil.shortWait();
//		highLightEle(driver, issuancecodeAss, "printRequestMainDocumentUniqueCode", test);
//		 TimeUtil.shortWait();
	verifyExactCaption( issuancecodeAss,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode")+"<Print Running No>","printRequestMainDocumentUniqueCode");
//
//			
//			
//		
//		
		
//------------------------------------------------------------		
		
		click2(usergroupaddbtn, "Click on Add Item button for User Group.",
				"<div><b>*</b> Add Item button for User Group should be clicked.</div><div><b>*</b> User Group List window should be displayed.</div>",
				"Add Item button for User Group.</div><div><b>*</b> User Group List window is displayed.</div>",
				"Add Item button for User Group");
		TimeUtil.mediumWait();
		click2(searchbytxtbox, "Click on Serach By Dropdown",
				"<div><b>*</b> Search by Dropdown should be clicked.</div><div><b>*</b> Options to select 'Unique Code' and 'Name' should be displayed.</div>",
				"Search by Dropdown,</div><div><b>*</b> Options to select 'Unique Code' and 'Name' is displayed.</div>",
				"Search by Dropdown");
		highLightEle(driver, dducode, "Search By Dropdown Uniquecode", test);
		click2(dducode, "Click on Unique Code option.", "<div><b>*</b> Unique Code option should be clicked.</div>",
				"Unique Code option.", "Unique Code Option");
		sendKeys(findtxtbox, "Enter valid Unique Code into Find textbox.", testData.get("userGroup"),
				"Unique Code should be entered and displayed in the Find textbox.", "Unique Code", "Unique Code");
		highLightEle(driver, btnapply, "Apply button", test);
		click2(btnapply, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div><div><b>*</b> Records should be displayed based on the seacrh criteria.</div>",
				"Apply button.</div><div><b>*</b> Records are displayed based on the seacrh criteria.</div>",
				"Apply button");
		TimeUtil.mediumWait();
		highLightEle(driver, usergrpval, usergrpval.getText(), test);
		click2(radiobtn, "Click on Radio btton.",
				"<div><b>*</b> Radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Radio button.<div><div><b>*</b> Add button is enabled.</div>", "Radio button");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		click2(btnAdd_PrintUserGroup, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Print Request Registration Initiation screen should be displyed.</div>",
				"Add button.</div><div><b>*</b> Print Request Registration Initiation screen is displyed.</div>",
				"Add button");

		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		
//
		
//		----------------------------------------------------------------------------
		scrollToViewElement(lblNoOfCopies);
		
		

		sendKeys(txtBoxPrintReason, "Enter valid data into the Print Reason textbox.", testData.get("printReason"),
				"Entered data should be displayed in the Print Reason textbox.", "Print Reason", "Print Reason");

		click2(btnSubmit1, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");

		
	//	highLightEle(driver,errorMessagePrintrequestinitiationMainDocument, "Search By Dropdown Uniquecode", test);
//		//negative sceanrio validation without entering print type
//		
//		verifyExactCaption(errorMessagePrintrequestinitiationMainDocument,testData.get("error message print Request initiation"), "The PrintType field is required error message.");
//     
	/*
	 * highLightEle(driver,errorMessagePrintrequestinitiationAssocDocument,
	 * "Search By Dropdown Uniquecode", test);
	 * verifyExactCaption(errorMessagePrintrequestinitiationAssocDocument,testData.
	 * get("error message print Request initiation"),
	 * "The PrintType field is required error message.");
	 */
//		--------------
		TimeUtil.mediumWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code} "
						+ "should be displayed as confirmation message.</div>",
				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code}"
						+ " is displayed as confirmation message.</div>");

		TimeUtil.longwait();

		saveUniqueCode(driver, confirmationTextApproval);
		click2(btnDonePopUp, "Click on done button.",
				"<div><b>*</b> Done button should be clicked."
						+ "<div><b>*</b> Print Request Initiation Tasks screen should be displayed.",
				"Done button" + "<div><b>*</b> Print Request Initiation Tasks screen is displayed.", "done button");

	}
	public void PrintRequest_Registration_Initiation_withprinttype(HashMap<String, String> testData) throws Throwable {

		 //String uniquecode1 = "2025320QualiSection114-000";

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
		TimeUtil.longwait();
		click2(subMenuprintRequest, "Click on Print Request menu.</div>",
				"<div><b>*</b> Print Request menu shoudd be clicked.</div>"
						+ "<div><b>*</b> Print Request Main Document Type List screen should be displayed</div>.</div>"
						+ "<div><b>*</b> Print Request Main Document Type List screen is displayed.</div>",
				"Print Request menu.", "Print Request menu");
		switchToBodyFrame(driver);
//
	//Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		TimeUtil.longwait();
	//	TimeUtil.longwait();
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description are displayed.</div>",
				"Search By Dropdown");

		click2(option_Main_Document_Type, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>"
						+ "<div><b>*</b>Like textbox should be displayed.</div>",
				"Main Document Type option.</div>" + "<div><b>*</b> Like textbox is displayed.</div>",
				"Main Document Type option");

		sendKeys(like_Textbox_MainDocumentType, "Enter valid Main Document Type into the Like textbox.",
				testData.get("mainDocType") + "%",
				"Entered Main Document Type should be displayed in the Like textbox.", "Document Type.</div>",
				"Main Document Type");

		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.mediumWait();

		click2(selectingDocument, "Click on Main Document displayed based on search criteria.",
				"<div><b>*</b> Main Document displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Print Request Main Document(s) List screen should be displayed.</div>",
				"Main Document displayed based on search criteria."
						+ "<div><b>*</b> Print Request Main Document(s) List screen is displayed.</div>",
				"Main Document appeared based on search criteria");

		TimeUtil.longwait();

		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title, "
						+ "and Preparation Request Initiated Between should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title,"
						+ " and Preparation Request Initiated Between are displayed.</div>",
				"Search By Dropdown");

		click2(dropdown_UniqueCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option." + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
        String uniquecode="1822025SPPD34-000";
		sendKeys(docUniqueCode_TextBox, "Enter valid Doc.Unique code into the textbox.", uniquecode,
				"Entered Doc.Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");

		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on the Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked."
						+ "<div><b>*</b> Print Request Document List screen should be displayed.",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Print Request Document List screen is displayed.",
				"Record displayed based on search criteria");

//		// ----------------------Print Initiation For All Documents---------------
		TimeUtil.mediumWait();
		click2(selectingThirdDocument, "Click on Document UniqueCode of 'All Documents'.",
				"<div><b>*</b> Document UniqueCode of 'All Documents' should be clicked.</div>"
						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
				"Document UniqueCode of 'All Documents'."
						+ "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
				"Document UniqueCode of 'All Documents'");
		// ----------------------Print Initiation For main  Document---------------
		TimeUtil.mediumWait();
//		click2(selectingDocument, "Click on Document UniqueCode of 'All Documents'.",
//				"<div><b>*</b> Document UniqueCode of 'All Documents' should be clicked.</div>"
//						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
//				"Document UniqueCode of 'All Documents'."
//						+ "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
//				"Document UniqueCode of 'All Documents'");
		
		TimeUtil.shortWait();
		
	highLightEle(driver, printrequestUniqucodeSystemGenerated, "printrequestUniqucodeSystemGenerated.", test);
		
       WebElement inputElement = driver.findElement(By.id("DMSPrintRequest_PrintReqCode"));
//       // Get the value of the input element
       String value = inputElement.getAttribute("value");
//
//       // Print the value to verify
//       System.out.println("Value of the input element: " + value);
		highLightEle(driver,printrequestuniquecodelabel, "printrequestUniqucodeSystemGenerated.", test);
//		
//		
		highLightEle(driver,printrequestDocumenttitle, "printrequestDocumenttitle", test);
		
		
		String text = printrequestuniquecodelabel.getText();
		System.out.println("document unique code" +text);
		
		
		click2(printRequestWorkFlow_HyperLink, "Click on work flow hyperlink.",
				"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"work flow hyperlink");

		click2(closeButton_printRequestWorkFlow_HyperLink, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
						+ "<div><b>*</b> Workflow List window is displayed.</div>",
				"Close icon");
		
		
		
		
		highLightEle(driver,printRequestMainDocumentUniqueCode, "printRequestMainDocumentUniqueCode", test);
		
		verifyExactCaption(printRequestMainDocumentUniqueCode,printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
		
		
		checkIsElemetPresent(maindocument_printtype);
		if (isElemetPresent) {

			click2(maindocument_printtype, "Click on Main document print Type dropdown.",
					"<div><b>*</b> Main document print Type dropdown should be clicked."
							+ "<div><b>*</b> Print Type options should be displayed.</div>",
					"Main document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
					"Main document print Type dropdown");
			TimeUtil.shortWait();
			
			sendKeys(maindocument_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
					CommonStrings.printType1.getValue(),
					"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
					"Print Type textbox");
			TimeUtil.shortWait();
			
			click2(PrintType, "Click on appeared print type based on search critera.",
					"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
					"Print Type option");
			TimeUtil.shortWait();
			
		}
		TimeUtil.shortWait();
		
	   highLightEle(driver,printRequestMainDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
		String expectedvalue = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+value;
		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecodeprefix,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCode");
		TimeUtil.shortWait();
		
		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecode,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode")+"<Print Running No>" ,"printRequestMainDocumentUniqueCode");
		
//		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecodesuffix,testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCodesuffix");
//           String actual = (printRequestMainDocumentUniqueCodeissuancecode.getText());
//           System.out.println(actual+ " " + "actual");
//           String expected = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+"<Print Running No>"+value+testData.get("mainDocType")+"000"+testData.get("Plantcode");
//          // System.out.println(expected+ " " + "expected");
//		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecode,expected,"printRequestMainDocumentUniqueCode");

		//Document_PreparationFlow_2R1A_310.getUniqueCode();
		//incrementLastNumber
//	String text1 = printRequestMainDocumentUniqueCode.getText();
//	String updatedText = incrementLastNumber(text1);
//		verifyExactCaption( printRequestAssoDocumentUniqueCode,updatedText,"printRequestMainDocumentUniqueCode");

			
			click2(ass_printtype, "Click on Associate document print Type dropdown.",
					"<div><b>*</b> Associate document print Type dropdown should be clicked."
							+ "<div><b>*</b> Print Type options should be displayed.</div>",
					"Associate document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
					"Associate document print Type dropdown");
			sendKeys(ass_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
					CommonStrings.printType1.getValue(),
					"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
					"Print Type textbox");
			click2(ass_selectprinttype, "Click on appeared print type based on search critera.",
					"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
					"Print Type option");
			
			TimeUtil.shortWait();
			 String text2 = printRequestAssoDocumentUniqueCode.getText();
			 highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
				String sec ="Section1";
//			
	 verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodeprefix,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode"),"printRequestMainDocumentUniqueCode");

	 
	 //
//		 
//		 TimeUtil.shortWait();
//		highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//		 TimeUtil.shortWait();
//		String ass = "Associate-Annexture000";
//		
//			verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodesuffix,value+ass,"printRequestMainDocumentUniqueCode");
//			 TimeUtil.shortWait();
//		highLightEle(driver, issuancecodeAss, "printRequestMainDocumentUniqueCode", test);
//		 TimeUtil.shortWait();
	verifyExactCaption( issuancecodeAss,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode")+"<Print Running No>","printRequestMainDocumentUniqueCode");
//
//			
//			
//		
//		
		
//------------------------------------------------------------		
		
//		click2(usergroupaddbtn, "Click on Add Item button for User Group.",
//				"<div><b>*</b> Add Item button for User Group should be clicked.</div><div><b>*</b> User Group List window should be displayed.</div>",
//				"Add Item button for User Group.</div><div><b>*</b> User Group List window is displayed.</div>",
//				"Add Item button for User Group");
//		TimeUtil.mediumWait();
//		click2(searchbytxtbox, "Click on Serach By Dropdown",
//				"<div><b>*</b> Search by Dropdown should be clicked.</div><div><b>*</b> Options to select 'Unique Code' and 'Name' should be displayed.</div>",
//				"Search by Dropdown,</div><div><b>*</b> Options to select 'Unique Code' and 'Name' is displayed.</div>",
//				"Search by Dropdown");
//		highLightEle(driver, dducode, "Search By Dropdown Uniquecode", test);
//		click2(dducode, "Click on Unique Code option.", "<div><b>*</b> Unique Code option should be clicked.</div>",
//				"Unique Code option.", "Unique Code Option");
//		sendKeys(findtxtbox, "Enter valid Unique Code into Find textbox.", testData.get("userGroup"),
//				"Unique Code should be entered and displayed in the Find textbox.", "Unique Code", "Unique Code");
//		highLightEle(driver, btnapply, "Apply button", test);
//		click2(btnapply, "Click on Apply button.",
//				"<div><b>*</b> Apply button should be clicked.</div><div><b>*</b> Records should be displayed based on the seacrh criteria.</div>",
//				"Apply button.</div><div><b>*</b> Records are displayed based on the seacrh criteria.</div>",
//				"Apply button");
//		TimeUtil.mediumWait();
//		highLightEle(driver, usergrpval, usergrpval.getText(), test);
//		click2(radiobtn, "Click on Radio btton.",
//				"<div><b>*</b> Radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
//				"Radio button.<div><div><b>*</b> Add button is enabled.</div>", "Radio button");
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		click2(btnAdd_PrintUserGroup, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Print Request Registration Initiation screen should be displyed.</div>",
//				"Add button.</div><div><b>*</b> Print Request Registration Initiation screen is displyed.</div>",
//				"Add button");

//		TimeUtil.shortWait();
//		TimeUtil.mediumWait();
		
//
		
//		----------------------------------------------------------------------------
		scrollToViewElement(lblNoOfCopies);
		
		

		sendKeys(txtBoxPrintReason, "Enter valid data into the Print Reason textbox.", testData.get("printReason"),
				"Entered data should be displayed in the Print Reason textbox.", "Print Reason", "Print Reason");

		click2(btnSubmit1, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");

		
	//	highLightEle(driver,errorMessagePrintrequestinitiationMainDocument, "Search By Dropdown Uniquecode", test);
//		//negative sceanrio validation without entering print type
//		
//		verifyExactCaption(errorMessagePrintrequestinitiationMainDocument,testData.get("error message print Request initiation"), "The PrintType field is required error message.");
//    
	/*
	 * highLightEle(driver,errorMessagePrintrequestinitiationAssocDocument,
	 * "Search By Dropdown Uniquecode", test);
	 * verifyExactCaption(errorMessagePrintrequestinitiationAssocDocument,testData.
	 * get("error message print Request initiation"),
	 * "The PrintType field is required error message.");
	 */
//		--------------
		TimeUtil.mediumWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code} "
						+ "should be displayed as confirmation message.</div>",
				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code}"
						+ " is displayed as confirmation message.</div>");

		TimeUtil.longwait();

		saveUniqueCode(driver, confirmationTextApproval);
		click2(btnDonePopUp, "Click on done button.",
				"<div><b>*</b> Done button should be clicked."
						+ "<div><b>*</b> Print Request Initiation Tasks screen should be displayed.",
				"Done button" + "<div><b>*</b> Print Request Initiation Tasks screen is displayed.", "done button");

	}

	public void printRequest_Registration_Initiation_withoutissunacecode(HashMap<String, String> testData) throws Throwable {

		 //String uniquecode1 = "2025320QualiSection114-000";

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
		TimeUtil.longwait();
		click2(subMenuprintRequest, "Click on Print Request menu.</div>",
				"<div><b>*</b> Print Request menu shoudd be clicked.</div>"
						+ "<div><b>*</b> Print Request Main Document Type List screen should be displayed</div>.</div>"
						+ "<div><b>*</b> Print Request Main Document Type List screen is displayed.</div>",
				"Print Request menu.", "Print Request menu");
		switchToBodyFrame(driver);
//
	//Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		TimeUtil.longwait();
	//	TimeUtil.longwait();
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Main Document Type, Description are displayed.</div>",
				"Search By Dropdown");

		click2(option_Main_Document_Type, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>"
						+ "<div><b>*</b>Like textbox should be displayed.</div>",
				"Main Document Type option.</div>" + "<div><b>*</b> Like textbox is displayed.</div>",
				"Main Document Type option");

		sendKeys(like_Textbox_MainDocumentType, "Enter valid Main Document Type into the Like textbox.",
				testData.get("mainDocType") + "%",
				"Entered Main Document Type should be displayed in the Like textbox.", "Document Type.</div>",
				"Main Document Type");

		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.mediumWait();

		click2(selectingDocument, "Click on Main Document displayed based on search criteria.",
				"<div><b>*</b> Main Document displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Print Request Main Document(s) List screen should be displayed.</div>",
				"Main Document displayed based on search criteria."
						+ "<div><b>*</b> Print Request Main Document(s) List screen is displayed.</div>",
				"Main Document appeared based on search criteria");

		TimeUtil.longwait();

		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title, "
						+ "and Preparation Request Initiated Between should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title,"
						+ " and Preparation Request Initiated Between are displayed.</div>",
				"Search By Dropdown");

		click2(dropdown_UniqueCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option." + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
        String uniquecode="1822025SPPD34-000";
		sendKeys(docUniqueCode_TextBox, "Enter valid Doc.Unique code into the textbox.", uniquecode,
				"Entered Doc.Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");

		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.mediumWait();
		click2(selectingDocument, "Click on the Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked."
						+ "<div><b>*</b> Print Request Document List screen should be displayed.",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Print Request Document List screen is displayed.",
				"Record displayed based on search criteria");

//		// ----------------------Print Initiation For All Documents---------------
		TimeUtil.mediumWait();
		click2(selectingThirdDocument, "Click on Document UniqueCode of 'All Documents'.",
				"<div><b>*</b> Document UniqueCode of 'All Documents' should be clicked.</div>"
						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
				"Document UniqueCode of 'All Documents'."
						+ "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
				"Document UniqueCode of 'All Documents'");
		// ----------------------Print Initiation For main  Document---------------
		TimeUtil.mediumWait();
//		click2(selectingDocument, "Click on Document UniqueCode of 'All Documents'.",
//				"<div><b>*</b> Document UniqueCode of 'All Documents' should be clicked.</div>"
//						+ "<div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
//				"Document UniqueCode of 'All Documents'."
//						+ "<div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
//				"Document UniqueCode of 'All Documents'");
		
		TimeUtil.shortWait();
//		
//	highLightEle(driver, printrequestUniqucodeSystemGenerated, "printrequestUniqucodeSystemGenerated.", test);
//		
//      WebElement inputElement = driver.findElement(By.id("DMSPrintRequest_PrintReqCode"));
////      // Get the value of the input element
//      String value = inputElement.getAttribute("value");
////
////      // Print the value to verify
////      System.out.println("Value of the input element: " + value);
//		highLightEle(driver,printrequestuniquecodelabel, "printrequestUniqucodeSystemGenerated.", test);
////		
////		
//		highLightEle(driver,printrequestDocumenttitle, "printrequestDocumenttitle", test);
//		
//		
//		String text = printrequestuniquecodelabel.getText();
//		System.out.println("document unique code" +text);
//		
		
		click2(printRequestWorkFlow_HyperLink, "Click on work flow hyperlink.",
				"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"work flow hyperlink");

		click2(closeButton_printRequestWorkFlow_HyperLink, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
						+ "<div><b>*</b> Workflow List window is displayed.</div>",
				"Close icon");
		
		
		
		
//		highLightEle(driver,printRequestMainDocumentUniqueCode, "printRequestMainDocumentUniqueCode", test);
//		
//		verifyExactCaption(printRequestMainDocumentUniqueCode,printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
//		
		
		checkIsElemetPresent(maindocument_printtype);
		if (isElemetPresent) {

			click2(maindocument_printtype, "Click on Main document print Type dropdown.",
					"<div><b>*</b> Main document print Type dropdown should be clicked."
							+ "<div><b>*</b> Print Type options should be displayed.</div>",
					"Main document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
					"Main document print Type dropdown");
			TimeUtil.shortWait();
			
			sendKeys(maindocument_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
					CommonStrings.printType3.getValue(),
					"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
					"Print Type textbox");
			TimeUtil.shortWait();
			
			click2(PrintType, "Click on appeared print type based on search critera.",
					"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
					"Print Type option");
			TimeUtil.shortWait();
			
		}
		TimeUtil.shortWait();
		
//	   highLightEle(driver,printRequestMainDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//		String expectedvalue = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+value;
//		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecodeprefix,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCode");
//		TimeUtil.shortWait();
//		
//		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecode,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode")+"<Print Running No>" ,"printRequestMainDocumentUniqueCode");
//		
//		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecodesuffix,testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCodesuffix");
//          String actual = (printRequestMainDocumentUniqueCodeissuancecode.getText());
//          System.out.println(actual+ " " + "actual");
//          String expected = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+"<Print Running No>"+value+testData.get("mainDocType")+"000"+testData.get("Plantcode");
//         // System.out.println(expected+ " " + "expected");
//		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecode,expected,"printRequestMainDocumentUniqueCode");

		//Document_PreparationFlow_2R1A_310.getUniqueCode();
		//incrementLastNumber
//	String text1 = printRequestMainDocumentUniqueCode.getText();
//	String updatedText = incrementLastNumber(text1);
//		verifyExactCaption( printRequestAssoDocumentUniqueCode,updatedText,"printRequestMainDocumentUniqueCode");

			
			click2(ass_printtype, "Click on Associate document print Type dropdown.",
					"<div><b>*</b> Associate document print Type dropdown should be clicked."
							+ "<div><b>*</b> Print Type options should be displayed.</div>",
					"Associate document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
					"Associate document print Type dropdown");
			sendKeys(ass_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
					CommonStrings.printType3.getValue(),
					"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
					"Print Type textbox");
			click2(ass_selectprinttype, "Click on appeared print type based on search critera.",
					"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
					"Print Type option");
			
			TimeUtil.shortWait();
			 String text2 = printRequestAssoDocumentUniqueCode.getText();
			 highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
				String sec ="Section1";
//			
//	 verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodeprefix,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode"),"printRequestMainDocumentUniqueCode");

	 
	 //
//		 
//		 TimeUtil.shortWait();
//		highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//		 TimeUtil.shortWait();
//		String ass = "Associate-Annexture000";
//		
//			verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodesuffix,value+ass,"printRequestMainDocumentUniqueCode");
//			 TimeUtil.shortWait();
//		highLightEle(driver, issuancecodeAss, "printRequestMainDocumentUniqueCode", test);
//		 TimeUtil.shortWait();
//	verifyExactCaption( issuancecodeAss,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode")+"<Print Running No>","printRequestMainDocumentUniqueCode");
//
//			
//			
//		
//		
		
//------------------------------------------------------------		
		
//		click2(usergroupaddbtn, "Click on Add Item button for User Group.",
//				"<div><b>*</b> Add Item button for User Group should be clicked.</div><div><b>*</b> User Group List window should be displayed.</div>",
//				"Add Item button for User Group.</div><div><b>*</b> User Group List window is displayed.</div>",
//				"Add Item button for User Group");
//		TimeUtil.mediumWait();
//		click2(searchbytxtbox, "Click on Serach By Dropdown",
//				"<div><b>*</b> Search by Dropdown should be clicked.</div><div><b>*</b> Options to select 'Unique Code' and 'Name' should be displayed.</div>",
//				"Search by Dropdown,</div><div><b>*</b> Options to select 'Unique Code' and 'Name' is displayed.</div>",
//				"Search by Dropdown");
//		highLightEle(driver, dducode, "Search By Dropdown Uniquecode", test);
//		click2(dducode, "Click on Unique Code option.", "<div><b>*</b> Unique Code option should be clicked.</div>",
//				"Unique Code option.", "Unique Code Option");
//		sendKeys(findtxtbox, "Enter valid Unique Code into Find textbox.", testData.get("userGroup"),
//				"Unique Code should be entered and displayed in the Find textbox.", "Unique Code", "Unique Code");
//		highLightEle(driver, btnapply, "Apply button", test);
//		click2(btnapply, "Click on Apply button.",
//				"<div><b>*</b> Apply button should be clicked.</div><div><b>*</b> Records should be displayed based on the seacrh criteria.</div>",
//				"Apply button.</div><div><b>*</b> Records are displayed based on the seacrh criteria.</div>",
//				"Apply button");
//		TimeUtil.mediumWait();
//		highLightEle(driver, usergrpval, usergrpval.getText(), test);
//		click2(radiobtn, "Click on Radio btton.",
//				"<div><b>*</b> Radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
//				"Radio button.<div><div><b>*</b> Add button is enabled.</div>", "Radio button");
//		TimeUtil.mediumWait();
//		TimeUtil.mediumWait();
//		click2(btnAdd_PrintUserGroup, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Print Request Registration Initiation screen should be displyed.</div>",
//				"Add button.</div><div><b>*</b> Print Request Registration Initiation screen is displyed.</div>",
//				"Add button");

//		TimeUtil.shortWait();
//		TimeUtil.mediumWait();
		
//
		
//		----------------------------------------------------------------------------
		scrollToViewElement(lblNoOfCopies);
		
		

		sendKeys(txtBoxPrintReason, "Enter valid data into the Print Reason textbox.", testData.get("printReason"),
				"Entered data should be displayed in the Print Reason textbox.", "Print Reason", "Print Reason");

		click2(btnSubmit1, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");

		
	//	highLightEle(driver,errorMessagePrintrequestinitiationMainDocument, "Search By Dropdown Uniquecode", test);
//		//negative sceanrio validation without entering print type
//		
//		verifyExactCaption(errorMessagePrintrequestinitiationMainDocument,testData.get("error message print Request initiation"), "The PrintType field is required error message.");
//   
	/*
	 * highLightEle(driver,errorMessagePrintrequestinitiationAssocDocument,
	 * "Search By Dropdown Uniquecode", test);
	 * verifyExactCaption(errorMessagePrintrequestinitiationAssocDocument,testData.
	 * get("error message print Request initiation"),
	 * "The PrintType field is required error message.");
	 */
//		--------------
		TimeUtil.mediumWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code} "
						+ "should be displayed as confirmation message.</div>",
				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code}"
						+ " is displayed as confirmation message.</div>");

		TimeUtil.longwait();

		saveUniqueCode(driver, confirmationTextApproval);
		click2(btnDonePopUp, "Click on done button.",
				"<div><b>*</b> Done button should be clicked."
						+ "<div><b>*</b> Print Request Initiation Tasks screen should be displayed.",
				"Done button" + "<div><b>*</b> Print Request Initiation Tasks screen is displayed.", "done button");

	}
	/*
	 * This Method is for Document print request initiation approval
	 */
	public void print_Request_Approval_310(HashMap<String, String> testData) throws Throwable {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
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
	//	switchToBodyFrame(driver);
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(printRequestElement, "click on Print Request Approval menu.",
				"<div><b>*</b> Print Request Approval menu should be clicked.</div>"
						+ "<div><b>*</b> Print Request Approval Tasks screen should be displayed.</div>",
				"Print Request Approval menu."
						+ "<div><b>*</b> Print Request Approval Tasks screen is displayed.</div>",
				"Print Request Approval Tasks");

		click2(ddSearchBy, "Click Search By Dropdown.",
				CommonStrings.searchByDropdown_AR.getValue()
						+ "<div><b>*</b> The options to search with Top 250 Records, Print Request Unique Code,"
						+ "Document Title and Initiated Between" + " should be displayed.</div>",
				"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, "
						+ "Print Request Unique Code, Document Title and Initiated Between" + " are displayed.</div>",
				"Search By Dropdown");
		TimeUtil.longwait();
		click2(rePrintId, "Click on Print Request Unique Code.",
				"<div><b>*</b> Print Request Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Print Request Unique Code textbox should be displayed.</div>",
				"Print Request Unique Code option."
						+ "<div><b>*</b> Print Request Unique Code textbox is displayed.</div>",
				"Print Request Unique Code option");
		
     //String uniquecode1 = "2025320QualiSection114-000/PR2";
		sendKeys(txtBoxuniqCode, "Enter valid Print Request Unique Code into the textbox.",uniqueCode,
				"Entered Print Request Unique Code should be displayed in the textbox.", "Print Request Unique Code",
				"Print Request Unique Code");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.longwait();
		TimeUtil.longwait();

		click2(selectingDocument, "Click on Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
						+ "<div><b>*</b> Print Request Document List screen should be displayed.</div>",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Print Request Document List screen is displayed.</div>",
				"Record appeared based on search criteria");
		TimeUtil.longwait();
	
		highLightEle(driver,printRequestUniqueCodeapproval, "printrequestUniqucodeSystemGenerated.", test);
		TimeUtil.shortWait();
		highLightEle(driver,documentuniuecode, "printrequestUniqucodeSystemGenerated.", test);
		TimeUtil.shortWait();
		highLightEle(driver,documentTitle, "printrequestUniqucodeSystemGenerated.", test);
		
		TimeUtil.longwait();

		click2(btnPreview, "Click on Preview button.",
				"<div><b>*</b> Preview button should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be displayed.</div>",
				"Preview button." + "<div><b>*</b> Document preview is displayed.", "Preview button");
		TimeUtil.shortWait();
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
		TimeUtil.shortWait();
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		waitForElementVisibile(hyperLinkChangeHistoryPreviewApprovalAudit);
		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Associate document hyperlink.",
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
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseCmpltAuditTrailsExternal, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>", "Preview close icon");

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		scrollToViewElement(rdoApprove);

		String methodName = TestEngine.getTestMethodName().toLowerCase();
		System.out.println(methodName);
		// Fetch the appropriate data based on the method name
		String actionData = "";
		if (methodName.contains("return")) {
			actionData = CommonStrings.RETURN_ACTION_LBL.getValue();
			click2(rdoReturn, "Click on Return Radio button.", CommonStrings.ReturnRadiobutton_AC.getValue(),
					CommonStrings.ReturnRadiobutton_AR.getValue(), "Approve Radio button");
		} else if (methodName.contains("approve")) {
			actionData = CommonStrings.approvedSugg.getValue();
			click2(rdoApprove, "Click on Approve Radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
					CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		}

		click2(linkAdd, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		TimeUtil.mediumWait();

		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.", actionData,

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			TimeUtil.mediumWait();
			click2(btnSearchIcon, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.", actionData,

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}
		click2(remarksReasons_RadioButton, "Click on the appeared remarks reasons based on search criteria.",
				"<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				actionData + " Radio button");
		click2(btnAddRemarks, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
				+ "<div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>"
				+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");
		click4(btnSubmitApproval, "<div><b>*</b> Document Tasks Document List Screen should be displayed.",
				"<div><b>*</b> Document Tasks Document List Screen is displayed.", "Submit button");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		if (methodName.contains("return")) {
			E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
					"<div><b>*</b> Print Request Registration Returned for Re-initiation Unique Code:{Unique Code} "
							+ "should be displayed as confirmation message.</div>",
					"<div><b>*</b> Print Request Registration Returned for Re-initiation Unique Code:{Unique Code}"
							+ " is displayed as confirmation message.</div>");
		} else if (methodName.contains("approve")) {
			E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
					"<div><b>*</b> Print Request Registration Approved Unique Code:{Unique Code} "
							+ "should be displayed as confirmation message.</div>",
					"<div><b>*</b> Print Request Registration Approved Unique Code:{Unique Code}"
							+ " is displayed as confirmation message.</div>");
		}
		saveUniqueCode(driver, confirmationTextApproval);
		click2(btnDonePopUp, "Click on done button.",
				"<div><b>*</b> Done button should be clicked."
						+ "<div><b>*</b> Print Request Re-initiation Tasks screen should be displayed.",
				"Done button" + "<div><b>*</b> Print Request Re-initiation Tasks screen is displayed.", "done button");
		TimeUtil.shortWait();

		switchToDefaultContent(driver);
		
////--------------------------------------------------------
////print request audit trails
//		waitForElementVisibile(docsiQIcon);
//		highLightEle(driver, docsiQIcon, "docsiQIcon.", test);
//		click2(docsiQIcon, "Click on docs-iq Icon.",
//				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//		click2(docManagerMenu, "Click on Document Manager Menu.",
//				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>"
//						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
//				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
//						+ "<div><b>*</b> Transactions menu is displayed.</div>",
//				"Document Manager Menu");
//		
//		click2(docPrepReviAuditTrails, "Click on Audit Trails Menu.",
//				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>"
//						+ "<div><b>*</b> Document Preparation Request Menu should be displayed.",
//				"Audit Trails menu" + "<div><b>*</b> List of menus are displayed.</div>"
//						+ "<div><b>*</b> Document Preparation Request Menu is displayed.",
//				"Audit Trails Menu");
//		click2(docPrintrequestSubMenu, "Click on Document Print request menu under Audit Trails menu.",
//				"<div><b>*</b> Document Preparation Request menu should be clicked.</div> "
//						+ "<div><b>*</b> Document Print Request Audit Trails screen should be displayed.</div>",
//				"print request Request menu."
//						+ "<div><b>*</b> Document Print Request Audit Trails screen is displayed.</div>",
//				"Document Preparation Request menu");
//		switchToBodyFrame(driver);
//		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
//				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
//		click2(label_printrequestDocumentUniquecode, "Click on Doc. Unique Code option.",
//				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
//				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
//				"Doc. Unique Code option");
//		String uniqueCode1 = "2025320QualiSection18-000/PR3";
//		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniqueCode1,
//				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
//				"Unique Code", "Doc. Unique Code Textbox");
//		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//		TimeUtil.mediumWait();
//		click2(selectingDocAT, "Click on Unique Code.",
//				"<div><b>*</b> Unique code of the document should be clicked.</div>"
//						+ "<div><b>*</b> Document Print Request-Audit Trails screen should be displayed along with all the details.</div>",
//				"Unique Code of the document."
//						+ "<div><b>*</b> Document Print Request-Audit Trails screen is displayed along with all the details.</div>",
//				"Unique Code");
//		
//		TimeUtil.longwait();
//		driver.switchTo().frame(0);
//		//TimeUtil.shortWait();
//		
//		//highLightEle(driver,UniquecodeauditTrails, "printRequestMainDocumentUniqueCode", test);
//		TimeUtil.shortWait();
//		
//		verifyExactCaption(UniquecodeauditTrails,uniqueCode ,"printRequestMainDocumentUniqueCode");
//		TimeUtil.shortWait();
//		
//		//highLightEle(driver,DocUniquecodeauditTrails,"Document unique code", test);
//		TimeUtil.shortWait();
//		verifyExactCaption(DocUniquecodeauditTrails,printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
//		//highLightEle(driver,DocumentTitleaudittrails,"Document title", test);
//		
//		
//		verifyExactCaption(DocumentTitleaudittrails,testData.get("documenttitle") ,"printRequestMainDocumentUniqueCode");
//		
////		scrollToViewElement(btnPopupAT);
////		click2(btnPopupAT, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked.</div>"
////				+ "<div><b>*</b> Screen should redirect to Document Preparation Request Audit Trails screen.</div>",
////				"Close icon."
////						+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
////				"Close icon");
////		
////		verifyExactCaption(printRequestMainDocumentUniqueCode,printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
////		
		
		

	}
	
	public void PrintRequestaudittrails(HashMap<String, String> testData) throws	Throwable {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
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
		click2(docPrintrequestSubMenu, "Click on Document Print request menu under Audit Trails menu.",
				"<div><b>*</b> Document Preparation Request menu should be clicked.</div> "
						+ "<div><b>*</b> Document Print Request Audit Trails screen should be displayed.</div>",
				"print request Request menu."
						+ "<div><b>*</b> Document Print Request Audit Trails screen is displayed.</div>",
				"Document Preparation Request menu");
		switchToBodyFrame(driver);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(label_printrequestDocumentUniquecode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Doc. Unique Code option");
		//String uniqueCode1 = "2025320QualiSection114-000/PR4";
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.",uniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		click2(selectingDocAT, "Click on Unique Code.",
				"<div><b>*</b> Unique code of the document should be clicked.</div>"
						+ "<div><b>*</b> Document Print Request-Audit Trails screen should be displayed along with all the details.</div>",
				"Unique Code of the document."
						+ "<div><b>*</b> Document Print Request-Audit Trails screen is displayed along with all the details.</div>",
				"Unique Code");
		
		TimeUtil.longwait();
		driver.switchTo().frame(0);
		//TimeUtil.shortWait();
		
		//highLightEle(driver,UniquecodeauditTrails, "printRequestMainDocumentUniqueCode", test);
		TimeUtil.shortWait();
		
		verifyExactCaption(UniquecodeauditTrails,uniqueCode ,"printRequestMainDocumentUniqueCode");
		TimeUtil.shortWait();
		
		
		highLightEle(driver,DocUniquecodeauditTrails, "documentuniquecode", test);
		TimeUtil.shortWait();

		highLightEle(driver,DocumentTitleaudittrails, "documenttitleaudittrails", test);
		TimeUtil.shortWait();
		
		
		verifyExactCaption(Documentsaudittrails,DocUniquecodeauditTrails.getText(),"printRequestMainDocumentUniqueCode");
		TimeUtil.shortWait();
		
		verifyExactCaption(Documentsaudittrails,DocUniquecodeauditTrails.getText(),"printRequestMainDocumentUniqueCode");
		//CommonStrings printtype1 = CommonStrings.printType1;
		
		//String printType = "Issued Copy";
		String printType = "Controlled Copy";
		verifyExactCaption(printTypeaudittrails,printType,"printtypeudit");
		
		
		scrollToViewElement(printTypeaudittrails);
		
		 highLightEle(driver,issuancecodePrefix, "printRequestMainDocumentUniqueCode", test);
         
		 
		 
		 
		 
		   
		//verifyExactCaption(issuancecodePrefix,testData.get("mainDocType")+"000"+testData.get("Plantcode")+"<Print Running No>" ,"printRequestMainDocumentUniqueCode");
		
//		String text1 = printRequestMainDocumentUniqueCode.getText();
//		String updatedText = incrementLastNumber(text1);
		
//			verifyExactCaption( printRequestAssoDocumentUniqueCode,updatedText,"printRequestMainDocumentUniqueCode");

		
		
		
		
	//	verifyExactCaption(UniquecodeauditTrails,uniqueCode ,"printRequestMainDocumentUniqueCode");
	
		
	}
	

	/*
	 * This Method is for Document print request Re-initiation transaction
	 */
	public void PrintRequest_Registration_ReInitiation_310(HashMap<String, String> testData) throws Throwable {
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
	//	Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(printRe_initiation_Dashboard, "click on print Request Re-Initiation dashboard.",
				"<div><b>*</b> Print Request Re-Initiation dashboard should be clicked.</div>"
						+ "<div><b>*</b> Print Request Re-initiation Tasks screen should be displayed.</div>",
				"Print Request Re-Initiation dashboard."
						+ "<div><b>*</b> Print Request Re-initiation Tasks screen is displayed.</div>",
				"Print Request Re-Initiation dashboard");
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title, "
						+ "and Preparation Request Initiated Between should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title,"
						+ " and Preparation Request Initiated Between are displayed.</div>",
				"Search By Dropdown");

		click2(dropDown_PrintUniqCode_Reinitiation, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option." + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
		String uniqueCode1 = "2025320QualiSection114-000/PR4";

//		sendKeys(docUniqueCode_TextBox, "Enter valid Doc.Unique code into the textbox.", uniqueCode.trim(),
//				"Entered Doc.Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");

		sendKeys(docUniqueCode_TextBox, "Enter valid Doc.Unique code into the textbox.",uniqueCode1,
			"Entered Doc.Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");

		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.longwait();
		TimeUtil.longwait();
		click2(selectingDocument, "Click on the Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked."
						+ "<div><b>*</b> Print Request Document List screen should be displayed.",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Print Request Document List screen is displayed.",
				"Record displayed based on search criteria");
		TimeUtil.longwait();
		

		// ----------------------Print Request Registration ReInitiation for All
		// Documents---------------

		
//        TimeUtil.longwait();
//		
//		highLightEle(driver, printrequestUniqucodeSystemGenerated, "printrequestUniqucodeSystemGenerated.", test);
//		
//        WebElement inputElement = driver.findElement(By.id("DMSPrintRequest_PrintReqCode"));
//
//        // Get the value of the input element
//        String value = inputElement.getAttribute("value");
//
//        // Print the value to verify
//      //  System.out.println("Value of the input element: " + value);
//
//	highLightEle(driver,printrequestuniquecodelabel, "printrequestUniqucodeSystemGenerated.", test);
////		
////		
//	highLightEle(driver,printrequestDocumenttitle, "printrequestDocumenttitle", test);
		
		
//		String text = printrequestuniquecodelabel.getText();
//		System.out.println("document unique code" +text);
		
		
		
		
		click2(printRequestWorkFlow_HyperLink, "Click on work flow hyperlink.",
				"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"work flow hyperlink");

		click2(closeButton_printRequestWorkFlow_HyperLink, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
						+ "<div><b>*</b> Workflow List window is displayed.</div>",
				"Close icon");

		highLightEle(driver,printRequestMainDocumentUniqueCode, "printRequestMainDocumentUniqueCode", test);
		
		//verifyExactCaption(printRequestMainDocumentUniqueCode,printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
	
//		click2(usergroupaddbtn, "Click on Add Item button for User Group.",
//				"<div><b>*</b> Add Item button for User Group should be clicked.</div><div><b>*</b> User Group List window should be displayed.</div>",
//				"Add Item button for User Group.</div><div><b>*</b> User Group List window is displayed.</div>",
//				"Add Item button for User Group");
//		click2(searchbytxtbox, "Click on Serach By Dropdown",
//				"<div><b>*</b> Search by Dropdown should be clicked.</div><div><b>*</b> Options to select 'Unique Code' and 'Name' should be displayed.</div>",
//				"Search by Dropdown,</div><div><b>*</b> Options to select 'Unique Code' and 'Name' is displayed.</div>",
//				"Search by Dropdown");
//		highLightEle(driver, dducode, "Search By Dropdown Uniquecode", test);
//		click2(dducode, "Click on Unique Code option.", "<div><b>*</b> Unique Code option should be clicked.</div>",
//				"Unique Code option.", "Unique Code Option");
//		sendKeys(findtxtbox, "Enter valid Unique Code into Find textbox.", testData.get("userGroup"),
//				"Unique Code should be entered and displayed in the Find textbox.", "Unique Code", "Unique Code");
//		TimeUtil.shortWait();
//		click2(btnapply, "Click on Apply button.",
//				"<div><b>*</b> Apply button should be clicked.</div><div><b>*</b> Records should be displayed based on the seacrh criteria.</div>",
//				"Apply button.</div><div><b>*</b> Records are displayed based on the seacrh criteria.</div>",
//				"Apply button");
//		TimeUtil.mediumWait();
//		click2(radiobtn, "Click on Radio btton.",
//				"<div><b>*</b> Radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
//				"Radio button.<div><div><b>*</b> Add button is enabled.</div>", "Radio button");
//		TimeUtil.mediumWait();
//		click2(btnAdd_PrintUserGroup, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Print Request Registration Initiation screen should be displyed.</div>",
//				"Add button.</div><div><b>*</b> Print Request Registration Initiation screen is displyed.</div>",
//				"Add button");
//
//click2(printRequestWorkFlow_HyperLink, "Click on work flow hyperlink.",
//		"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
//				+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
//		"Work Flow hyperlink."
//				+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
//		"work flow hyperlink");
//
//click2(closeButton_printRequestWorkFlow_HyperLink, "Click on Close icon.",
//		"<div><b>*</b> Close icon should be clicked.</div>"
//				+ "<div><b>*</b> Workflow Details window should be closed.</div>"
//				+ "<div><b>*</b> Workflow List window should be displayed.</div>",
//		"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
//				+ "<div><b>*</b> Workflow List window is displayed.</div>",
//		"Close icon");
//		TimeUtil.shortWait();
	
	highLightEle(driver,printRequestMainDocumentUniqueCode, "printRequestMainDocumentUniqueCode", test);
	
	//verifyExactCaption(printRequestMainDocumentUniqueCode,printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
	checkIsElemetPresent(maindocument_printtype);
	if (isElemetPresent) {

		click2(maindocument_printtype, "Click on Main document print Type dropdown.",
				"<div><b>*</b> Main document print Type dropdown should be clicked."
						+ "<div><b>*</b> Print Type options should be displayed.</div>",
				"Main document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
				"Main document print Type dropdown");
		TimeUtil.shortWait();
		
		sendKeys(maindocument_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
				CommonStrings.printType1.getValue(),
				"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
				"Print Type textbox");
		TimeUtil.shortWait();
		
		click2(PrintType, "Click on appeared print type based on search critera.",
				"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
				"Print Type option");
		TimeUtil.shortWait();
		
	}
	TimeUtil.shortWait();
	
	
	TimeUtil.shortWait();
    WebElement inputElement = driver.findElement(By.id("DMSPrintRequest_PrintReqCode"));
//  // Get the value of the input element
  String value = inputElement.getAttribute("value");
	   highLightEle(driver,printRequestMainDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
		String expectedvalue = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+value;
		
		
		String pre= "expectedvalue+testData.get(\"mainDocType\")+\"000\"+testData.get(\"Plantcode\")";
		
		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecodeprefix,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCode");
		TimeUtil.shortWait();
		
		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecode,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode")+"<Print Running No>" ,"printRequestMainDocumentUniqueCode");
		
////		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecodesuffix,testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCodesuffix");
//         String actual = (printRequestMainDocumentUniqueCodeissuancecode.getText());
//         System.out.println(actual+ " " + "actual");
//         String expected = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+"<Print Running No>"+value+testData.get("mainDocType")+"000"+testData.get("Plantcode");
//        // System.out.println(expected+ " " + "expected");
//		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecode,expected,"printRequestMainDocumentUniqueCode");
//
//		//Document_PreparationFlow_2R1A_310.getUniqueCode();
//		//incrementLastNumber
	String text1 = printRequestMainDocumentUniqueCode.getText();
	String updatedText = incrementLastNumber(text1);
		verifyExactCaption( printRequestAssoDocumentUniqueCode,updatedText,"printRequestMainDocumentUniqueCode");

	
	
//	highLightEle(driver,printRequestMainDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//	
//	verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecodeprefix,getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
//	
//	verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecodesuffix,testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCodesuffix");
//        String actual = (printRequestMainDocumentUniqueCodeissuancecode.getText());
////        System.out.println(actual+ " " + "actual");
//        String expected = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+"<Print Running No>"+printrequestuniquecodelabel.getText()+testData.get("mainDocType")+"000"+testData.get("Plantcode");
//       // System.out.println(expected+ " " + "expected");
//	verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecode,expected,"printRequestMainDocumentUniqueCode");
//
//	Document_PreparationFlow_2R1A_310.getUniqueCode();
//	//incrementLastNumber
//	String text1 = printRequestMainDocumentUniqueCode.getText();
//	String updatedText = incrementLastNumber(text1);
//	verifyExactCaption( printRequestAssoDocumentUniqueCode,updatedText,"printRequestMainDocumentUniqueCode");

		
		click2(ass_printtype, "Click on Associate document print Type dropdown.",
				"<div><b>*</b> Associate document print Type dropdown should be clicked."
						+ "<div><b>*</b> Print Type options should be displayed.</div>",
				"Associate document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
				"Associate document print Type dropdown");
		sendKeys(ass_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
				CommonStrings.printType1.getValue(),
				"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
				"Print Type textbox");
		click2(ass_selectprinttype, "Click on appeared print type based on search critera.",
				"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
				"Print Type option");
		
//		TimeUtil.shortWait();
//	 String text2 = printRequestAssoDocumentUniqueCode.getText();
//	 highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//			String sec ="Section1";
//	
// verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodeprefix,sec+text2+testData.get("Plantcode"),"printRequestMainDocumentUniqueCode");
// 
// TimeUtil.shortWait();
//highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
// TimeUtil.shortWait();
//String ass = "Associate-Annexture000";
//	
//		verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodesuffix,printrequestuniquecodelabel.getText()+ass,"printRequestMainDocumentUniqueCode");
//		 TimeUtil.shortWait();
//	highLightEle(driver, issuancecodeAss, "printRequestMainDocumentUniqueCode", test);
//	 TimeUtil.shortWait();
//	verifyExactCaption( issuancecodeAss,"Section1"+updatedText+testData.get("Plantcode")+"<Print Running No>< System Generated >Associate-Annexture000","printRequestMainDocumentUniqueCode");

		TimeUtil.shortWait();
		 String text2 = printRequestAssoDocumentUniqueCode.getText();
		 highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
			String sec ="Section1";
//		
verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodeprefix,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode"),"printRequestMainDocumentUniqueCode");


//
//	 
//	 TimeUtil.shortWait();
//	highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//	 TimeUtil.shortWait();
//	String ass = "Associate-Annexture000";
//	
//		verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodesuffix,value+ass,"printRequestMainDocumentUniqueCode");
//		 TimeUtil.shortWait();
//	highLightEle(driver, issuancecodeAss, "printRequestMainDocumentUniqueCode", test);
//	 TimeUtil.shortWait();
verifyExactCaption( issuancecodeAss,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode")+"<Print Running No>","printRequestMainDocumentUniqueCode");
//
		scrollToViewElement(lblNoOfCopies);
		TimeUtil.shortWait();

		sendKeys(txtBoxPrintReason, "Enter valid data into the Print Reason textbox.", testData.get("printReason"),
				"Entered data should be displayed in the Print Reason textbox.", "Print Reason", "Print Reason");
		click2(linkAdd2, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		TimeUtil.mediumWait();
		
		
		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					CommonStrings.RE_INITIATE_ACTION_LBL.getValue(),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			TimeUtil.mediumWait();
			click2(btnSearchIcon2, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					CommonStrings.RE_INITIATE_ACTION_LBL.getValue(),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}
		click2(remarksReasons_RadioButton, "Click on appeared remarks reasons radio button based on search critera.",
				"<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				CommonStrings.RE_INITIATE_ACTION_LBL.getValue() + " Radio button");
		click2(btnAddRemarks2, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
				+ "<div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>"
				+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");

		click2(btnSubmit1, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		
		
		
		
		//highLightEle(driver,errorMessagePrintrequestinitiationMainDocument, "Search By Dropdown Uniquecode", test);

		
		
		//		//negative sceanrio validation without entering print type
//		
//		verifyExactCaption(errorMessagePrintrequestinitiationMainDocument,testData.get("error message print Request initiation"), "The PrintType field is required error message.");
////     
//		highLightEle(driver,errorMessagePrintrequestinitiationAssocDocument, "Search By Dropdown Uniquecode", test);
//		verifyExactCaption(errorMessagePrintrequestinitiationAssocDocument,testData.get("error message print Request initiation"), "The PrintType field is required error message.");


//		TimeUtil.mediumWait();
//		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
//				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code} "
//						+ "should be displayed as confirmation message.</div>",
//				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code}"
//						+ " is displayed as confirmation message.</div>");
//		TimeUtil.longwait();
//		saveUniqueCode(driver, confirmationTextApproval);
//		click2(btnDonePopUp, "Click on done button.",
//				"<div><b>*</b> Done button should be clicked."
//						+ "<div><b>*</b> Print Request Re-initiation Tasks screen should be displayed.",
//				"Done button" + "<div><b>*</b> Print Request Re-initiation Tasks screen is displayed.", "done button");
//		TimeUtil.shortWait();
//		
//		switchToDefaultContent(driver);
//		waitForElementVisibile(docsiQIcon);
//		highLightEle(driver, docsiQIcon, "docsiQIcon.", test);
//		click2(docsiQIcon, "Click on docs-iq Icon.",
//				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//		click2(docManagerMenu, "Click on Document Manager Menu.",
//				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>"
//						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
//				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
//						+ "<div><b>*</b> Transactions menu is displayed.</div>",
//				"Document Manager Menu");
//		click2(PrintrequestAuditTrails, "Click on Audit Trails Menu.",
//				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>"
//						+ "<div><b>*</b> Print Request Menu should be displayed.",
//				"Audit Trails menu" + "<div><b>*</b> List of menus are displayed.</div>"
//						+ "<div><b>*</b> print Request Menu is displayed.",
//				"Audit Trails Menu");
	}
	public void PrintRequest_Registration_ReInitiation_310_withoutprinttype(HashMap<String, String> testData) throws Throwable {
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
		//switchToBodyFrame(driver);
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		click2(printRe_initiation_Dashboard, "click on print Request Re-Initiation dashboard.",
				"<div><b>*</b> Print Request Re-Initiation dashboard should be clicked.</div>"
						+ "<div><b>*</b> Print Request Re-initiation Tasks screen should be displayed.</div>",
				"Print Request Re-Initiation dashboard."
						+ "<div><b>*</b> Print Request Re-initiation Tasks screen is displayed.</div>",
				"Print Request Re-Initiation dashboard");
		click2(searchBy_Dropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title, "
						+ "and Preparation Request Initiated Between should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div><b>*</b> The options to search with Top 250 records, Doc. Unique Code, Doc. Title,"
						+ " and Preparation Request Initiated Between are displayed.</div>",
				"Search By Dropdown");

		click2(dropDown_PrintUniqCode_Reinitiation, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option." + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
	String uniqueCode1 = "2025320QualiSection114-000/PR4";

//		sendKeys(docUniqueCode_TextBox, "Enter valid Doc.Unique code into the textbox.", uniqueCode.trim(),
//				"Entered Doc.Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");

		sendKeys(docUniqueCode_TextBox, "Enter valid Doc.Unique code into the textbox.",uniqueCode1,
			"Entered Doc.Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");

		click2(apply_Button, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div>"
						+ "<div><b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div><b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		TimeUtil.longwait();
		TimeUtil.longwait();
		click2(selectingDocument, "Click on the Record displayed based on search criteria.",
				"<div><b>*</b> Record displayed based on search criteria should be clicked."
						+ "<div><b>*</b> Print Request Document List screen should be displayed.",
				"Record displayed based on search criteria."
						+ "<div><b>*</b> Print Request Document List screen is displayed.",
				"Record displayed based on search criteria");
		TimeUtil.longwait();
		

		// ----------------------Print Request Registration ReInitiation for All
		// Documents---------------

		
//        TimeUtil.longwait();
//		
//		highLightEle(driver, printrequestUniqucodeSystemGenerated, "printrequestUniqucodeSystemGenerated.", test);
//		
//        WebElement inputElement = driver.findElement(By.id("DMSPrintRequest_PrintReqCode"));
//
//        // Get the value of the input element
//        String value = inputElement.getAttribute("value");
//
//        // Print the value to verify
//      //  System.out.println("Value of the input element: " + value);
//
//	highLightEle(driver,printrequestuniquecodelabel, "printrequestUniqucodeSystemGenerated.", test);
////		
////		
//	highLightEle(driver,printrequestDocumenttitle, "printrequestDocumenttitle", test);
		
		
//		String text = printrequestuniquecodelabel.getText();
//		System.out.println("document unique code" +text);
		
		
		
		
		click2(printRequestWorkFlow_HyperLink, "Click on work flow hyperlink.",
				"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
				"Work Flow hyperlink."
						+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
				"work flow hyperlink");

		click2(closeButton_printRequestWorkFlow_HyperLink, "Click on Close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div><b>*</b> Workflow Details window should be closed.</div>"
						+ "<div><b>*</b> Workflow List window should be displayed.</div>",
				"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
						+ "<div><b>*</b> Workflow List window is displayed.</div>",
				"Close icon");

		highLightEle(driver,printRequestMainDocumentUniqueCode, "printRequestMainDocumentUniqueCode", test);
		
		//verifyExactCaption(printRequestMainDocumentUniqueCode,printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
	
//		click2(usergroupaddbtn, "Click on Add Item button for User Group.",
//				"<div><b>*</b> Add Item button for User Group should be clicked.</div><div><b>*</b> User Group List window should be displayed.</div>",
//				"Add Item button for User Group.</div><div><b>*</b> User Group List window is displayed.</div>",
//				"Add Item button for User Group");
//		click2(searchbytxtbox, "Click on Serach By Dropdown",
//				"<div><b>*</b> Search by Dropdown should be clicked.</div><div><b>*</b> Options to select 'Unique Code' and 'Name' should be displayed.</div>",
//				"Search by Dropdown,</div><div><b>*</b> Options to select 'Unique Code' and 'Name' is displayed.</div>",
//				"Search by Dropdown");
//		highLightEle(driver, dducode, "Search By Dropdown Uniquecode", test);
//		click2(dducode, "Click on Unique Code option.", "<div><b>*</b> Unique Code option should be clicked.</div>",
//				"Unique Code option.", "Unique Code Option");
//		sendKeys(findtxtbox, "Enter valid Unique Code into Find textbox.", testData.get("userGroup"),
//				"Unique Code should be entered and displayed in the Find textbox.", "Unique Code", "Unique Code");
//		TimeUtil.shortWait();
//		click2(btnapply, "Click on Apply button.",
//				"<div><b>*</b> Apply button should be clicked.</div><div><b>*</b> Records should be displayed based on the seacrh criteria.</div>",
//				"Apply button.</div><div><b>*</b> Records are displayed based on the seacrh criteria.</div>",
//				"Apply button");
//		TimeUtil.mediumWait();
//		click2(radiobtn, "Click on Radio btton.",
//				"<div><b>*</b> Radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
//				"Radio button.<div><div><b>*</b> Add button is enabled.</div>", "Radio button");
//		TimeUtil.mediumWait();
//		click2(btnAdd_PrintUserGroup, "Click on Add button.",
//				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Print Request Registration Initiation screen should be displyed.</div>",
//				"Add button.</div><div><b>*</b> Print Request Registration Initiation screen is displyed.</div>",
//				"Add button");
//
//click2(printRequestWorkFlow_HyperLink, "Click on work flow hyperlink.",
//		"<div><b>*</b> Work Flow hyperlink should should be clicked.</div>"
//				+ "<div><b>*</b> Workflow Details window should be displayed with all the details.</div>",
//		"Work Flow hyperlink."
//				+ "<div><b>*</b> Workflow Details window is displayed with all the details.</div>",
//		"work flow hyperlink");
//
//click2(closeButton_printRequestWorkFlow_HyperLink, "Click on Close icon.",
//		"<div><b>*</b> Close icon should be clicked.</div>"
//				+ "<div><b>*</b> Workflow Details window should be closed.</div>"
//				+ "<div><b>*</b> Workflow List window should be displayed.</div>",
//		"Close icon." + "<div><b>*</b> Workflow Details window is closed.</div>"
//				+ "<div><b>*</b> Workflow List window is displayed.</div>",
//		"Close icon");
//		TimeUtil.shortWait();
	
	//highLightEle(driver,printRequestMainDocumentUniqueCode, "printRequestMainDocumentUniqueCode", test);
	
	//verifyExactCaption(printRequestMainDocumentUniqueCode,printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
	checkIsElemetPresent(maindocument_printtype);
	if (isElemetPresent) {

		click2(maindocument_printtype, "Click on Main document print Type dropdown.",
				"<div><b>*</b> Main document print Type dropdown should be clicked."
						+ "<div><b>*</b> Print Type options should be displayed.</div>",
				"Main document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
				"Main document print Type dropdown");
		TimeUtil.shortWait();
		
//		sendKeys(maindocument_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
//				CommonStrings.printType1.getValue(),
//				"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
//				"Print Type textbox");
		TimeUtil.shortWait();
		
		click2(PrintType, "Click on appeared print type based on search critera.",
				"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
				"Print Type option");
		TimeUtil.shortWait();
		
	}
	TimeUtil.shortWait();
	
	
//	TimeUtil.shortWait();
//    WebElement inputElement = driver.findElement(By.id("DMSPrintRequest_PrintReqCode"));
////  // Get the value of the input element
//  String value = inputElement.getAttribute("value");
//	   highLightEle(driver,printRequestMainDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//		String expectedvalue = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+value;
//		
//		
//		String pre= "expectedvalue+testData.get(\"mainDocType\")+\"000\"+testData.get(\"Plantcode\")";
//		
//		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecodeprefix,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCode");
//		TimeUtil.shortWait();
//		
//		verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecode,expectedvalue+testData.get("mainDocType")+"000"+testData.get("Plantcode")+"<Print Running No>" ,"printRequestMainDocumentUniqueCode");
		
////		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecodesuffix,testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCodesuffix");
//         String actual = (printRequestMainDocumentUniqueCodeissuancecode.getText());
//         System.out.println(actual+ " " + "actual");
//         String expected = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+"<Print Running No>"+value+testData.get("mainDocType")+"000"+testData.get("Plantcode");
//        // System.out.println(expected+ " " + "expected");
//		verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecode,expected,"printRequestMainDocumentUniqueCode");
//
//		//Document_PreparationFlow_2R1A_310.getUniqueCode();
//		//incrementLastNumber
//	String text1 = printRequestMainDocumentUniqueCode.getText();
//	String updatedText = incrementLastNumber(text1);
//		verifyExactCaption( printRequestAssoDocumentUniqueCode,updatedText,"printRequestMainDocumentUniqueCode");

	
	
//	highLightEle(driver,printRequestMainDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//	
//	verifyExactCaption( printRequestMainDocumentUniqueCodeissuancecodeprefix,getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText() ,"printRequestMainDocumentUniqueCode");
//	
//	verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecodesuffix,testData.get("mainDocType")+"000"+testData.get("Plantcode") ,"printRequestMainDocumentUniqueCodesuffix");
//        String actual = (printRequestMainDocumentUniqueCodeissuancecode.getText());
////        System.out.println(actual+ " " + "actual");
//        String expected = getCurrentDate("yyyyMMdd")+testData.get("RepositorySection")+printrequestuniquecodelabel.getText()+"<Print Running No>"+printrequestuniquecodelabel.getText()+testData.get("mainDocType")+"000"+testData.get("Plantcode");
//       // System.out.println(expected+ " " + "expected");
//	verifyExactCaption(printRequestMainDocumentUniqueCodeissuancecode,expected,"printRequestMainDocumentUniqueCode");
//
//	Document_PreparationFlow_2R1A_310.getUniqueCode();
//	//incrementLastNumber
//	String text1 = printRequestMainDocumentUniqueCode.getText();
//	String updatedText = incrementLastNumber(text1);
//	verifyExactCaption( printRequestAssoDocumentUniqueCode,updatedText,"printRequestMainDocumentUniqueCode");

		
		click2(ass_printtype, "Click on Associate document print Type dropdown.",
				"<div><b>*</b> Associate document print Type dropdown should be clicked."
						+ "<div><b>*</b> Print Type options should be displayed.</div>",
				"Associate document print Type dropdown" + "<div><b>*</b> Print Type options are displayed.</div>",
				"Associate document print Type dropdown");
//		sendKeys(ass_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
//				CommonStrings.printType1.getValue(),
//				"Enter Print Type should be displayed in a Print Type textbox.", "Print Type",
//				"Print Type textbox");
	click2(ass_selectprinttype, "Click on appeared print type based on search critera.",
				"<div><b>*</b> Print Type should be selected.</div>", "<div><b>*</b> Print Type is selected.</div>",
				"Print Type option");
		
//		TimeUtil.shortWait();
//	 String text2 = printRequestAssoDocumentUniqueCode.getText();
//	 highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//			String sec ="Section1";
//	
// verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodeprefix,sec+text2+testData.get("Plantcode"),"printRequestMainDocumentUniqueCode");
// 
// TimeUtil.shortWait();
//highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
// TimeUtil.shortWait();
//String ass = "Associate-Annexture000";
//	
//		verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodesuffix,printrequestuniquecodelabel.getText()+ass,"printRequestMainDocumentUniqueCode");
//		 TimeUtil.shortWait();
//	highLightEle(driver, issuancecodeAss, "printRequestMainDocumentUniqueCode", test);
//	 TimeUtil.shortWait();
//	verifyExactCaption( issuancecodeAss,"Section1"+updatedText+testData.get("Plantcode")+"<Print Running No>< System Generated >Associate-Annexture000","printRequestMainDocumentUniqueCode");

//		TimeUtil.shortWait();
//		 String text2 = printRequestAssoDocumentUniqueCode.getText();
//		 highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//			String sec ="Section1";
////		
//verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodeprefix,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode"),"printRequestMainDocumentUniqueCode");


//
//	 
//	 TimeUtil.shortWait();
//	highLightEle(driver,printRequestAssDocumentUniqueCodeissuancecodeprefix, "printRequestMainDocumentUniqueCode", test);
//	 TimeUtil.shortWait();
//	String ass = "Associate-Annexture000";
//	
//		verifyExactCaption( printRequestAssDocumentUniqueCodeissuancecodesuffix,value+ass,"printRequestMainDocumentUniqueCode");
//		 TimeUtil.shortWait();
//	highLightEle(driver, issuancecodeAss, "printRequestMainDocumentUniqueCode", test);
//	 TimeUtil.shortWait();
//verifyExactCaption( issuancecodeAss,sec+text2+value+"Associate-Annexture000"+testData.get("Plantcode")+"<Print Running No>","printRequestMainDocumentUniqueCode");
//
		scrollToViewElement(lblNoOfCopies);
		TimeUtil.shortWait();

		sendKeys(txtBoxPrintReason, "Enter valid data into the Print Reason textbox.", testData.get("printReason"),
				"Entered data should be displayed in the Print Reason textbox.", "Print Reason", "Print Reason");
		click2(linkAdd2, "Click on +Add hyperlink.",
				"<div><b>*</b> +Add hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",

				"+Add hyperlink.</div>" + "<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>",
				"+Add hyperlink");
		TimeUtil.mediumWait();
		
		
		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					CommonStrings.RE_INITIATE_ACTION_LBL.getValue(),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			TimeUtil.mediumWait();
			click2(btnSearchIcon2, "Click on Search This Page icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search This Page icon");
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					CommonStrings.RE_INITIATE_ACTION_LBL.getValue(),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}
		click2(remarksReasons_RadioButton, "Click on appeared remarks reasons radio button based on search critera.",
				"<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				CommonStrings.RE_INITIATE_ACTION_LBL.getValue() + " Radio button");
		click2(btnAddRemarks2, "Click on Add button.", "<div><b>*</b> Add button should be clicked.</div>"
				+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
				+ "<div><b>*</b> Document Publish Under Approval Documents List screen should be displayed.</div>"
				+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Document Publish Under Approval Documents List screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");

		click2(btnSubmit1, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> Esign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		
		
		
		
		highLightEle(driver,errorMessagePrintrequestinitiationMainDocument, "Search By Dropdown Uniquecode", test);

		
		
		//		//negative sceanrio validation without entering print type
//		
		verifyExactCaption(errorMessagePrintrequestinitiationMainDocument,testData.get("error message print Request initiation"), "The PrintType field is required error message.");
////     
		highLightEle(driver,errorMessagePrintrequestinitiationAssocDocument, "Search By Dropdown Uniquecode", test);
		verifyExactCaption(errorMessagePrintrequestinitiationAssocDocument,testData.get("error message print Request initiation"), "The PrintType field is required error message.");


//		TimeUtil.mediumWait();
//		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
//				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code} "
//						+ "should be displayed as confirmation message.</div>",
//				"<div><b>*</b> Print Request Registration Initiated Unique Code:{Unique Code}"
//						+ " is displayed as confirmation message.</div>");
//		TimeUtil.longwait();
//		saveUniqueCode(driver, confirmationTextApproval);
//		click2(btnDonePopUp, "Click on done button.",
//				"<div><b>*</b> Done button should be clicked."
//						+ "<div><b>*</b> Print Request Re-initiation Tasks screen should be displayed.",
//				"Done button" + "<div><b>*</b> Print Request Re-initiation Tasks screen is displayed.", "done button");
//		TimeUtil.shortWait();
//		
//		switchToDefaultContent(driver);
//		waitForElementVisibile(docsiQIcon);
//		highLightEle(driver, docsiQIcon, "docsiQIcon.", test);
//		click2(docsiQIcon, "Click on docs-iq Icon.",
//				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//		click2(docManagerMenu, "Click on Document Manager Menu.",
//				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>"
//						+ "<div><b>*</b> Transactions menu should be displayed.</div>",
//				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
//						+ "<div><b>*</b> Transactions menu is displayed.</div>",
//				"Document Manager Menu");
//		click2(PrintrequestAuditTrails, "Click on Audit Trails Menu.",
//				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
//						+ "<div><b>*</b> List of menus should be displayed.</div>"
//						+ "<div><b>*</b> Print Request Menu should be displayed.",
//				"Audit Trails menu" + "<div><b>*</b> List of menus are displayed.</div>"
//						+ "<div><b>*</b> print Request Menu is displayed.",
//				"Audit Trails Menu");
	}


////	 ================ Preparation Request AuditTrails =================
//	//switchToDefaultContent(driver);
//	waitForElementVisibile(docsiQIcon);
//	highLightEle(driver, docsiQIcon, "docsiQIcon.", test);
//	click2(docsiQIcon, "Click on docs-iq Icon.",
//			"<div><b>*</b> Docs-iq icon should be clicked.</div>"
//					+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
//			"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
//	click2(docManagerMenu, "Click on Document Manager Menu.",
//			"<div><b>*</b> Document Manager Menu should be clicked.</div>"
//					+ "<div><b>*</b> List of menus should be displayed.</div>"
//					+ "<div><b>*</b> Transactions menu should be displayed.</div>",
//			"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
//					+ "<div><b>*</b> Transactions menu is displayed.</div>",
//			"Document Manager Menu");
//	click2(docPrepReviAuditTrails, "Click on Audit Trails Menu.",
//			"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
//					+ "<div><b>*</b> List of menus should be displayed.</div>"
//					+ "<div><b>*</b> Document Preparation Request Menu should be displayed.",
//			"Audit Trails menu" + "<div><b>*</b> List of menus are displayed.</div>"
//					+ "<div><b>*</b> Document Preparation Request Menu is displayed.",
//			"Audit Trails Menu");
//	click2(PrintrequestAuditTrails, "Click on Document Print reqest menu under Audit Trails menu.",
//			"<div><b>*</b> Document Preparation Request menu should be clicked.</div> "
//					+ "<div><b>*</b> Document Preparation Request Audit Trails screen should be displayed.</div>",
//			"Document Preparation Request menu."
//					+ "<div><b>*</b> Document Preparation Request Audit Trails screen is displayed.</div>",
//			"Document Preparation Request menu");
//	switchToBodyFrame(driver);
//	click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
//			CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
//	click2(label_DocumentUniquecode, "Click on Doc. Unique Code option.",
//			"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
//			"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
//			"Doc. Unique Code option");
//	String uniqueCode1 = "2025318QualiSection112-000/PR3";
//	sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniqueCode1,
//			"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
//			"Unique Code", "Doc. Unique Code Textbox");
//	click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//			CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//	TimeUtil.mediumWait();
//	click2(selectingDocAT, "Click on Unique Code.",
//			"<div><b>*</b> Unique code of the document should be clicked.</div>"
//					+ "<div><b>*</b> Document Preparation Request-Audit Trails screen should be displayed along with all the details.</div>",
//			"Unique Code of the document."
//					+ "<div><b>*</b> Document Preparation Request-Audit Trails screen is displayed along with all the details.</div>",
//			"Unique Code");
//	driver.switchTo().frame(0);
//}



////
//	
////verifyExactCaption(valDocTypeAT, testData.get("documentType"), "DocumentType");
////	
//////	verifyExactCaption(valDeptTypeAT, testData.get("department"), "DepartmentType");
////	
////	verifyExactCaption(valDocRepoORSEcAT, repositorysection, "Reporistory Section");
////	
////	
//////	TimeUtil.shortWait();
////System.out.println("DepartmentName getText Audit Trails-" + departmentName);
////verifyExactCaption(valDeptNameAT, departmentName, "Department Name");
////	verifyExactCaption(valDocVerTypeAT, testData.get("versionType"), "VersionType");
////	verifyExactCaption(valIniDocTitleAT, testData.get("moddocumenttitle"), "InitialDocumentTitle");
////	verifyExactCaption(valFinalDocTitleAT, testData.get("moddocumenttitle"), "finalDocumentTitle");
////	verifyExactCaption(valUniqCodeDefAT, testData.get("UniqueCodeDefination"), "DocumentUniquecodeDefination");
//////	String VerifiUcode = Document_PreparationRequestFlow_0R1A_310.mainDocUniqueCode;
//////	String unique_code = VerifiUcode.substring(0, VerifiUcode.length() - 4);
//////	verifyExactCaption(valDocBaseCodeAT, unique_code, "DocumentBaseUniquecode");
//////	verifyExactCaption(valdocUniqCodeAT, Uniquecode, "DocumentUniquecode");
//////	scrollToViewElement(valDocVerNumAT);
//////	verifyExactCaption(valDocVerNumAT, testData.get("versionNumber"), "VersionNumber");
////	verifyExactCaption(valChngCntrlNUmAT, testData.get("modchngControlNum"), "ChangeControlNumber");
//////	verifyExactCaption(valApprovalAT, testData.get("approver-1AssignedTo"), "Approver-1 Assigned To");
//////	verifyExactCaption(label_Initiated, Constants.INITIATED, "LabelInitiated");
////	verifyExactCaption(label_InitiatedBy, initiatorUser, "InitiatedBy");		verifyCaptionContains(label_InitiatedDate, currentDate, "InitiatedDate");
//////	verifyExactCaption(initiated_RemarksReasons, Constants.REMARKSREASONS, "RemarksReasonsLabel");
//////	verifyExactCaption(initiated_RemarksReasonsvalue, Constants.BLANK_REMARK, "RemarksReasonsvalue");
//////	scrollToViewElement(label_Returned);
//////	verifyExactCaption(label_Returned, Constants.RETURNED, "Label Returned");
//////	verifyExactCaption(returnedBy_value, aproverUser, "ReturnedBy");
//////	verifyCaptionContains(returnedBy_Date, currentDate, "ReturnedDate");
//////	verifyExactCaption(returnedBy_RemarksReasonslabel, Constants.REMARKSREASONS, "RemarksReasonsLabel");
//////	verifyExactCaption(returnedBy_RemarksReasonsvalue, testData.get("return"), "RemarksReasonsValue");
//////	scrollToViewElement(label_Reinitiated);
//////	verifyExactCaption(label_Reinitiated, Constants.REINITIATED, "Label Re-Initiated");
//////	verifyExactCaption(reinitiatedBY, initiatorUser, "Re-initiated By");
//////	verifyCaptionContains(reinitiatedDate, currentDate, "Re-InitiatedDate");
//////	verifyExactCaption(reinitiatedRemarksReasons, Constants.REMARKSREASONS, "RemarksReasonsLabel");
//////	verifyExactCaption(reinitiatedRemarksReasonsValue, testData.get("remarksReasons"), "RemarksReasonsValue");
//////	verifyExactCaption(label_Approved, Constants.APPROVED, "Label Re-Initiated");
////	verifyExactCaption(approvedBY, aproverUser, "ApprovedBy");
////	verifyCaptionContains(approvedDate, currentDate, "ApproveddDate");
//////	verifyExactCaption(approvedRemarksReasons, Constants.REMARKSREASONS, "RemarksReasonsLabel");
//////	verifyExactCaption(approvedRemarksReasonsValue, testData.get("approved"), "RemarksReasonsValue");
//////	verifyExactCaption(approveStatus1, Constants.NoOF_APPROVALS_REQUIREDAS1, "No.Of Approvals Required");
////	scrollToViewElement(approveStatus1);
//////	verifyExactCaption(approveStatus2, Constants.NoOF_APPROVALS_COMPLETEDAS1, "No.Of Approvals Completed");
//	scrollToViewElement(btnPopupAT);
//	click2(btnPopupAT, "Click on Close icon.", "<div><b>*</b> Close icon should be clicked.</div>"
//			+ "<div><b>*</b> Screen should redirect to Document Preparation Request Audit Trails screen.</div>",
//			"Close icon."
//					+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
//			"Close icon");
//}
//}




	/*
	 * This Method is for Document print transaction
	 */
	public static String saveFile = "";

	public static String getUniqueCode() {
		return saveFile;
	}

	public static void setUniquecode(String FileSave) {
		saveFile = FileSave;
	}

	public void printFlow(HashMap<String, String> testData) throws Throwable {

		int s = 0;

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(2);
		}

		setUniquecode(saveFile = "FileSaving" + s);
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");
		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

		click2(eleMyTask, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
//		switchToBodyFrame(driver);
		Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		TimeUtil.shortWait();
		click2(printMenu, "Click on Print Task.",
				"</div><b>*</b> Print Task should be clicked.</div><div><b>*</b> Print List Documents screen should be displayed.</div>",
				"Print Task.</div><div><b>*</b> Print List Documents screen is displayed.</div>", "Print Task");
		TimeUtil.shortWait();
		click2(ddSearchBy, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked."
						+ "<div><b>*</b> The options to search with Top 250 Records, Print ID,"
						+ " Print Request Unique Code and Initiated Between should be displayed.</div>",
				"Search By Dropdown." + "<div><b>*</b> The options to search with Top 250 Records, Print ID, "
						+ "Print Request Unique Code and Initiated Between is displayed.",
				"Search By Dropdown");

		click2(printRequestUniqueCode, "Click on Print Request Unique Code option.",
				"<div><b>*</b> Print Request Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Print Request Unique Code textbox should be displayed.</div>",
				"Print Request Unique Code option."
						+ "<div><b>*</b> Print Request Unique Code textbox is displayed.</div>",
				"Print ID option");
	//String uniqueCode = "2025320QualiSection11-000/PR2";
		sendKeys(printRequest_UniqueCode_Textbox,
				"<div><b>*</b> Enter valid Print Request Unique Code into the textbox.", uniqueCode,
				"<div><b>*</b> Print Request Unique Code should be entered and diaplayed in the textbox.</div>",
				"Print Request Unique Code.", "Print Request Unique Code");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		WebElement printId = driver.findElement(By.xpath("//table[@id='ListTab']/tbody/child::tr/td[4]"));
		PrintidUniqueCode = printId.getText();
		click2(printicon, "Click on Print icon.",
				"<div><b>*</b> Print icon should be clicked.</div><div><b>*</b> Document Preview should be displayed.</div>",
				"Print icon.</div><div><b>*</b> Document Preview is displayed.</div>", "Print icon");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
		TimeUtil.longwait();
		TimeUtil.shortWait();
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperlink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document Hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		click2(hyperLinkChangeHistoryPreviewApprovalAudit, "Click on Main document change history hyperlink.",
				"<div><b>*</b> Main document change history hyperlink should be clicked.</div>"
						+ "<div><b>*</b> Main document change history preview should be displayed.</div>",
				"Main document change history hyperlink."
						+ "<div><b>*</b> Main document change history preview is displayed.</div>",
				"Main document change history hyperlink");
		TimeUtil.mediumWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		click2(printdropdown, "Click on Print Dropdown.",
				"<div><b>*</b> Print Dropdown should be clicked.</div><div><b>*</b> Configured print drivers should be displayed with textbox.</div>",
				"Print Dropdwon.</div><div><b>*</b> Configured print drivers are displayed with textbox.</div>",
				"Print Dropdown");
		sendKeys(printdrivertetbox, "Enter valid print driver name into textbox.", testData.get("printdriver"),
				"Print driver name should be entered and dispalyed into textbox.</div>", "Print driver name",
				"Print driver textbox");
		TimeUtil.shortWait();
		waitForElementVisibile(printdiverval);
		click2(printdiverval, "Click on Print driver.",
				"<div><b>*</b> Print driver should be clicked.</div><div><b>*</b> Print driver should be selected.</div>",
				"Print driver.</div><div><b>*</b> Print driver is selected.</div>", "Print Driver");
		click2(printbutton, "Click Print button.",
				"<div><b>*</b> Print button should be clicked.</div><div><b>*</b> Print is in progress popup should be displayed.</div>",
				"Print button.</div><div><b>*</b> Print is in progress popup is displayed.</div>", "Print button");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
//		closeWindowApp();
		ActionEngine.saveFileDialog("printinitatorgroup");
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		TimeUtil.longwait();
		//Thread.sleep(360000);
		waitForElementVisibile(printOk);
		WebElement alertOk = driver.findElement(By.xpath("//button[text()='OK']"));
		Actions actions = new Actions(driver);
		actions.moveToElement(alertOk).click().perform();

	}

}
