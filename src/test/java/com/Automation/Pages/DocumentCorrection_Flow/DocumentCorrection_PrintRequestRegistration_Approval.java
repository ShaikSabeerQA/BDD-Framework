package com.Automation.Pages.DocumentCorrection_Flow;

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

public class DocumentCorrection_PrintRequestRegistration_Approval extends ActionEngine {

	// --------------------------------approvals

	JavascriptExecutor js = (JavascriptExecutor) driver;
	ESign esign = PageFactory.initElements(driver, ESign.class);
	String Currentdate = getCurrentDate("yyyy-MM-dd");

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement confirmationHeadingApproval;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement confirmationTextApproval;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpApproval;

	@FindBy(xpath = LocatorsRepository.selectingSecondDoc)
	WebElement selectingAssociate;

	@FindBy(xpath = "//span[text()=' Print Request ']")
	WebElement lblMainHeading;

	@FindBy(xpath = "//span[@id='SubTitle']")
	WebElement lblsubheading;

	@FindBy(xpath = "//th[text()='Document Unique Code']")
	WebElement lbluniqCodePrint;

	@FindBy(xpath = "//tbody/tr[1]/child::td[1]")
	WebElement valuniqCodePrint;

	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement lblDocUniqCodePrint;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_DocumentuCode']/following-sibling::label")
	WebElement valDocUniqCodePrint;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement lblDocTitlePrint;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PrintReqDesc']/following-sibling::label")
	WebElement valDocTitlePrint;

	@FindBy(xpath = "//tbody/tr[2]/child::td[2]")
	WebElement valDocTitlePrint2;

	@FindBy(xpath = "//tbody/tr[3]/child::td[2]")
	WebElement valDocTitlePrint3;

	@FindBy(xpath = "//th[text()='Effective From']")
	WebElement lbleffectivefrom;

	@FindBy(xpath = "//tbody/tr[1]/child::td[3]")
	WebElement vallbleffectivefrom1;

	@FindBy(xpath = "//tbody/tr[2]/child::td[3]")
	WebElement vallbleffectivefrom2;

	@FindBy(xpath = "//tbody/tr[3]/child::td[3]")
	WebElement vallbleffectivefrom3;

	@FindBy(xpath = "//th[text()='Review Before']")
	WebElement lblreviewbefore;

	@FindBy(xpath = "//tbody/tr[1]/child::td[4]")
	WebElement valreviewbefore1;

	@FindBy(xpath = "//tbody/tr[2]/child::td[4]")
	WebElement valreviewbefore2;

	@FindBy(xpath = "//tbody/tr[3]/child::td[4]")
	WebElement valreviewbefore3;

	@FindBy(xpath = "//th[text()='Valid Upto']")
	WebElement lblvalidupto;

	@FindBy(xpath = "//tbody/tr[1]/child::td[5]")
	WebElement valvalidupto1;

	@FindBy(xpath = "//tbody/tr[2]/child::td[5]")
	WebElement valvalidupto2;

	@FindBy(xpath = "//tbody/tr[3]/child::td[5]")
	WebElement valvalidupto3;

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

	@FindBy(xpath = "//label[text()='User Group']")
	WebElement lblusergroup;

	@FindBy(id = "btnModal_DMSPrintRequest_UserGroup")
	WebElement usergroupaddbtn;

	@FindBy(xpath = "//label[text()='Print Request Work Flow']")
	WebElement lblPrintRequestWorkFlow;

	@FindBy(xpath = "//button[@id='WorkFlowDetBtn']")
	WebElement valPrintRequestWorkFlow;

	@FindBy(xpath = "//span[text()='Workflow Details']")
	WebElement lblworkFlowDetails;

	@FindBy(id = "WorkFlowDetCloseBtn")
	WebElement btncrossWorkFlowDetails;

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

	@FindBy(xpath = "//label[@for='DMSPrintRequest_LabelCopyRequired']")
	WebElement lblCopyRequird;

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

	@FindBy(xpath = "//input[@id='CopyCountReq_0']/following-sibling::label")
	WebElement rdoYesRequireCopyCount;

	@FindBy(xpath = "//label[contains(text(),'Required Copy Count')]/following-sibling::div")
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

	@FindBy(xpath = "//span[@class='multi-popup-row-selected-count d-block1 text-left']")
	WebElement lblrcdrdselected;

	@FindBy(xpath = "//button[@class='DMSPrintRequest_PreDocumentAddRemoveBtn btn btn-sm selected']")
	WebElement btnRemove_Documents;

	@FindBy(xpath = "//tr[@class='row-items even']/td[3]/button")
	WebElement btnRemove_Documents2;

	// Search icon
	@FindBy(xpath = "//span[@id='DMSPrintRequest_PreDocumentbtnClientSearch']")
	WebElement iconSearch;

	@FindBy(xpath = "//div[@class='popup-search-div']/div/label")
	WebElement lblsearchby1;

	@FindBy(id = "select2-DMSPrintRequest_UserGroup_selectDdl-container")
	WebElement searchbytxtbox;

	@FindBy(xpath = "//div[@class='col-sm-6']/label[text()='Find']")
	WebElement lblfind1;

	@FindBy(id = "DMSPrintRequest_UserGroup_FindTxt")
	WebElement findtxtbox;

	@FindBy(xpath = "//div[@class='col-sm-6']/label[text()='Records Limit']")
	WebElement lblrcrd1;

	@FindBy(id = "DMSPrintRequest_UserGroup_RecordLimit")
	WebElement rcrdtxtbox;

	@FindBy(id = "DMSPrintRequest_UserGroup_DisplayBtn")
	WebElement btnapply;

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

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement lbldoctitle;

	@FindBy(xpath = "//label[text()='Document Title']/following-sibling::div/child::label")
	WebElement doctitlevale;

	@FindBy(id = "DMSPrintRequest_PreDocumentbtnAdvSearch")
	WebElement btnDocuments_advanceSearch;

	@FindBy(xpath = "//span[@id='DMSPrintRequest_PreDocument_CloseBtn']/following-sibling::span")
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

	@FindBy(id = "DMSPrintRequest_UserGroup_selectBtn")
	WebElement btnAdd;

	@FindBy(xpath = "//div[@id='DMSPrintRequest_UserGroupCodeDiv']")
	WebElement usergrpval1;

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

	@FindBy(xpath = "//label[text()='Pages']")
	WebElement lblPagesPrintRange;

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

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = LocatorsRepository.selectingThirdDoc)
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

	@FindBy(xpath = "//th[contains(text(),'Document List')]")
	WebElement hyperLinkdocumentslist;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLinkannexurePreviewApproval;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAudit;

	@FindBy(xpath = "//input[@id='DocAllowComment_1']/parent::td/child::a")
	WebElement hyperLinkAssociatePreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[4]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAuditAssociate;

	@FindBy(xpath = "/html[1]/body[1]/div[3]/div[1]/div[2]/div[1]/div[1]/div[1]/span[1]")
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

	// drop down by Top 250 Records
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;
	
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

	// li[text()='Top 250 Records']

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddAppDocUniqCode;

	// drop down by Doc. Title
	@FindBy(xpath = "//span[@class='select2-results']/ul/li[text()='Doc. Title']")
	WebElement ddAppDocTitle;

	@FindBy(xpath = "//li[text()='Document Title']")
	WebElement ddAppDocTitle2;
	
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtBoxTitle;//

	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Preparation Request Initiated Between']")
	WebElement ddAppPreparationInitiatedBetween;

	// drop down by Initiated Between
	@FindBy(xpath = "//li[text()='Initiated Between']")
	WebElement ddAppInitiatedBetween;
	
	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;
	
	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;
	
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

	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	// Audit Trails Menu
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docManagerAuditTrails;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/li/a[text()='Print Request']")
	WebElement printRequestSubmenu;

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	@FindBy(id = "DMS_Document Manager_Transactions_MENU0059")
	WebElement printrequestActivedocuments;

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

	@FindBy(xpath = "//span[@title='Print Request Approval']")
	WebElement printRequestElement;

	// --------------------------------approvals
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement searchThispageApproval;

	// search button
	@FindBy(id = "btnClientSearch")
	WebElement btnClientSearch;
	
	@FindBy(xpath = "//span[@id= 'MainTitle']/parent::div/parent::div")
	WebElement lblMainapprovalHeading;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintReqCode']")
	WebElement prinrRqstUniqcode;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintReqCode']/following-sibling::div/child::label")
	WebElement valprinrRqstUniqcode;
	
	@FindBy(xpath = "//input[@id='DMSPrintRequest_DocumentuCode']/following-sibling::label")
	WebElement documentuniquecodeappovalvalue;
	
	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement lblDocUniqCodePrintapp;

	@FindBy(xpath = "//span[text()='Events']")
	WebElement lblEvents;

	@FindBy(xpath = "//div[@class='approve-status float-left']/span[1]")
	WebElement approverStatus1;

	@FindBy(xpath = "//h6[text()='Final Status : Initiated']")
	WebElement finalstatus;

	@FindBy(xpath = "//div[@class='approve-status float-left']/span[2]")
	WebElement approverStatus2;

	// Initiated label audit trail
	@FindBy(xpath = "//p[text()='Initiated']")
	WebElement lblinitiatedPublishAuditTrails;

	// Initiator name label audit trail
	@FindBy(xpath = "(//p[text()='Initiated']/following-sibling::p)[1]")
	WebElement lblInitiatorNamePublishAuditTrails;

	// Initiated On label audit trail
	@FindBy(xpath = "(//p[text()='Initiated']/following-sibling::p)[2]")
	WebElement lblInitiatedOnPublishAuditTrails;

	@FindBy(xpath = "(//p[text()='Initiated']/following-sibling::p)[2]/following-sibling::span")
	WebElement lblremarksreasons;

	@FindBy(xpath = "(//p[text()='Initiated']/following-sibling::p)[3]")
	WebElement valremarksreasons;

	// initiated suggestion
	@FindBy(xpath = "//td[text()='Initiated']/following-sibling::td[3]")
	WebElement lblInitiatedSuggestionPublishAuditTrails;

	// initiated suggestion
	@FindBy(xpath = "//td[text()='Returned']/following-sibling::td[3]")
	WebElement lblReturnedSuggestionPublishAuditTrails;

	// initiated suggestion
	@FindBy(xpath = "//td[text()='Re-Initiation']/following-sibling::td[3]")
	WebElement lblReInitiationSuggestionPublishAuditTrails;

	// label decision
	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement lblDecision;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement rdoApprove;

	@FindBy(id = "SelectedDecision_2")
	WebElement rdoApprovebtn;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_3']/..")
	WebElement rdoReturn;

	// Drop Radio Button
	@FindBy(xpath = "//label[text()='Drop']")
	WebElement rdoDrop;

	@FindBy(xpath = "//input[@data-ucode='Approved']/parent::td")
	WebElement approvedlbl;

	// Reasons/Remarks label
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement lblReasonsOrRemarks;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_Remarks']")
	WebElement lblRemarksreasons2;

	// Text Box for Reasons/Remarks
	@FindBy(xpath = "//label[text()='Remarks/Reasons']/following-sibling::textarea")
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

	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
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
	
	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "cfnMsg_Message")
	WebElement labelconfirmation;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDonePopUpRevision;


	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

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

	@FindBy(xpath = "//th[contains(text(),'Print Request Unique Code')]")
	WebElement lblprintrqstucode;

	@FindBy(xpath = "//th[contains(text(),'Document Title')]")
	WebElement lblprintrqstdoctitle;

	@FindBy(xpath = "//th[contains(text(),'Review/Approval Workflow')]")
	WebElement lblprintrqstereviwpprovalworkflow;

	@FindBy(xpath = "//th[contains(text(),'Initiated By')]")
	WebElement lblprintrqsteinitiatedby;

	@FindBy(xpath = "//th[contains(text(),'Initiated On')]")
	WebElement lblprintrqsteInitiatedOn;

	@FindBy(xpath = "//th[contains(text(),'Revision No.:')]")
	WebElement lblprintrqsterevisionno;

	@FindBy(xpath = "//span[text()='Print Request']/parent::span")
	WebElement lblprintrequestapproval;

	@FindBy(xpath = "//label[text()='Print Reason']")
	WebElement lblprintreason;

	@FindBy(xpath = "//label[text()='Print Reason']/following-sibling::div")
	WebElement lblprintreasontxtbox;

	public void PrintRequestApproval(String docUniqCode1, String docTitle, String approved) throws Throwable {

			TimeUtil.shortWait();
			waitForElementVisibile(docsiQIcon);
			highLightEle(driver, docsiQIcon, "docsiQIcon", test);
			click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
					CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq icon");
			highLightEle(driver, docManagerMenu, "document Manager Menu", test);
			click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
					CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");
			highLightEle(driver, transMenu, "Transaction Menu", test);
			click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
					CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");
			highLightEle(driver, eleMyTask, "MyTask Label", test);
			click2(eleMyTask, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
					CommonStrings.MyTaskMenu_AR.getValue(), "My Task");

			switchToBodyFrame(driver);
			highLightEle(driver, lblMyTask, "My task", test);
			highLightEle(driver, printRequestElement, "Print Request Approval", test);

			click2(printRequestElement, "Click on Print Request Approval.",
					"<div><b>*</b> Print Request Approval should be clicked.</div><div><b>*</b> PrintRequest Approval Tasks screen should be dispalyed.</div>",
					"Print Request Approval.</div><div><b>*</b> PrintRequest Approval Tasks screen is dispalyed.</div>",
					"Print Request Approval");

			highLightEle(driver, lblprintrequestapproval, "Print Request Approval Task Label", test);
			highLightEle(driver, btnClientSearch, "Client search button", test);
			click2(btnClientSearch, "Click 'Search thisPage' icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Client Search button");
			
			sendKeys(txtBxSearchThisPage, "Enter valid Unique Code into ‘Search this Page’ textbox.", docUniqCode1,
					"<div>Unique Code should be entered it should be displayed in a Search this page textbox.</div>",
					"Unique Code.", "Search this page textbox");
			highLightEle(driver, btnAdvancedSearch, "Advanced Search icon", test);

			click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
					CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
			click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
					CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");

			highLightEle(driver, btnTotalRecord, "Total Record button", test);

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ button.", CommonStrings.Top250Records_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records button");

			highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
			highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);

			click2(btnRcrdsCountCls, "Click on Records Count Close button.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					"Records Count Close button");

			highLightEle(driver, lblRecordsPerPage, "Label records per page", test);
			highLightEle(driver, txtBoxRecPerPage, "Text box records per page", test);
			highLightEle(driver, lblpageNo, "Label page no", test);
			highLightEle(driver, txtBoxPageNo, "Text box page no", test);
			highLightEle(driver, lblSearchBy, "Label search by", test);
			highLightEle(driver, ddSearchBy, "Search by dropdown", test);

//			click2(ddSearchBy, "Click on Search By Dropdown.",
//					CommonStrings.publishsearchByDropdown_AC.getValue(),
//					CommonStrings.publishsearchByDropdown_AR.getValue());
	//
//			highLightEle(driver, topRecords250, "Top 250 records", test);
	//
//			click(topRecords250, "Dropdown print id");
	//
//			highLightEle(driver, btnApplyApp, "Apply button", test);
	//
//			click(btnApplyApp, "Apply button");
	//
//			highLightEle(driver, btnTotalRecord, "Total records count button", test);
	//
//			click(btnTotalRecord, "total records count");
	//
//			highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
//			highLightEle(driver, btnRcrdsCountCls, "Records count close button", test);
	//
//			click(btnRcrdsCountCls, "Records count close button");
	//
//			highLightEle(driver, lblSearchBy, "Label search by", test);
//			highLightEle(driver, ddSearchBy, "Search by dropdown", test);
	//
//			click(ddSearchBy, "Clicking drop Down");
	//
//			highLightEle(driver, rePrintId, "Dropdown print id", test);
	//
//			click(rePrintId, "Dropdown print id");
	//
//			highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);
	//
//			sendText(txtBoxuniqCode, docUniqCode, docUniqCode);
	//
//			highLightEle(driver, btnApplyApp, "Apply button", test);
	//
//			click(btnApplyApp, "Apply button");
	//
//			highLightEle(driver, btnTotalRecord, "Total records count button", test);
	//
//			click(btnTotalRecord, "total records count");
	//
//			highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
//			highLightEle(driver, btnRcrdsCountCls, "Records count close button", test);
	//
//			click(btnRcrdsCountCls, "Records count close button");
	//
//			highLightEle(driver, lblSearchBy, "Label search by", test);
//			highLightEle(driver, ddSearchBy, "Search by dropdown", test);
	//
//			click(ddSearchBy, "Clicking drop Down");
	//
	//
//			highLightEle(driver, doctitle, "Document title", test);
	//
//			click(doctitle, "Document title");
	//
//			highLightEle(driver, txtBoxDocTitle, "Text box documentTitle", test);
	//
//			sendText(txtBoxDocTitle, docTitle, docTitle);
	//
//			highLightEle(driver, btnApplyApp, "Apply button", test);
	//
//			click(btnApplyApp, "Apply button");
	//
//			highLightEle(driver, btnTotalRecord, "Total records count button", test);
	//
//			click(btnTotalRecord, "total records count");
	//
//			highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
	//
//			highLightEle(driver, btnRcrdsCountCls, "Records count close button", test);
	//
//			click(btnRcrdsCountCls, "Records count close button");
	//
//			highLightEle(driver, lblSearchBy, "Label search by", test);
//			highLightEle(driver, ddSearchBy, "Search by dropdown", test);
	//
//			click(ddSearchBy, "Clicking drop Down");
	//
//			highLightEle(driver, initiatedBetween, "initiated between", test);
	//
//			click(initiatedBetween, "Document title");
	//
//			highLightEle(driver, calendericon, "Calender icon", test);
	//
//			click(calendericon, "Calender icon");
	//
//			selectDateInitiatedBtwn(applyButtonCal);
	//
//			highLightEle(driver, btnApplyApp, "Apply button", test);
	//
//			click(btnApplyApp, "Apply button");
	//
//			highLightEle(driver, btnTotalRecord, "Total records count button", test);
	//
//			click(btnTotalRecord, "total records count");
	//
//			highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
	//
//			highLightEle(driver, btnRcrdsCountCls, "Records count close button", test);
	//
//			click(btnRcrdsCountCls, "Records count close button");
	//
//			highLightEle(driver, lblSearchBy, "Label search by", test);
//			highLightEle(driver, ddSearchBy, "Search by dropdown", test);
	//
//			click(ddSearchBy, "Clicking drop Down");
	//
//			highLightEle(driver, rePrintId, "Dropdown print id", test);
	//
//			click(rePrintId, "Dropdown print id");
	//
//			highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);
	//
//			sendText(txtBoxuniqCode, docUniqCode, docUniqCode);
	//
//			highLightEle(driver, btnApplyApp, "Apply button", test);
	//
//			click(btnApplyApp, "Apply button");
	//
//			highLightEle(driver, btnTotalRecord, "Total records count button", test);
	//
//			click(btnTotalRecord, "total records count");
	//
//			highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
//			highLightEle(driver, btnRcrdsCountCls, "Records count close button", test);
	//
//			click(btnRcrdsCountCls, "Records count close button");
	//
//			click(selectingDocument, "selecting document");
	//
//			highLightEle(driver, lblMainHeading, lblMainHeading.getText(), test);
//			highLightEle(driver, prinrRqstUniqcode, "Label print request unique code", test);
//			highLightEle(driver, valprinrRqstUniqcode, valprinrRqstUniqcode.getText(), test);
//			highLightEle(driver, lblDocUniqCodePrint, "Label document unique code", test);
//			highLightEle(driver, valDocUniqCodePrint, valDocUniqCodePrint.getText(), test);
//			highLightEle(driver, lblDocTitlePrint, "Label document title", test);
//			highLightEle(driver, valDocTitlePrint, valDocTitlePrint.getText(), test);
//			highLightEle(driver, lblIssuanceCodePrefix, "Label issuance code prefix", test);
//			highLightEle(driver, valIssuanceCodePrefix, valIssuanceCodePrefix.getText(), test);
//			highLightEle(driver, lblIssuanceCodeSuffix, "Label issuance code suffix", test);
//			highLightEle(driver, valIssuanceCodeSuffix, valIssuanceCodeSuffix.getText(), test);
//			highLightEle(driver, lblIssuanceCode, "Label issuance code", test);
//			highLightEle(driver, valIssuanceCode, valIssuanceCode.getText(), test);
//			highLightEle(driver, lblPrintRequestWorkFlow, "Label print request work flow", test);
//			highLightEle(driver, valPrintRequestWorkFlow, "Work flow hyper link", test);
	//
//			click(valPrintRequestWorkFlow, "Work flow hyper link");
	//
//			highLightEle(driver, lblworkFlowDetails, lblworkFlowDetails.getText(), test);
//			highLightEle(driver, btncrossWorkFlowDetails, "Cross button", test);
//			highLightEle(driver, lblNoOfReviews, lblNoOfReviews.getText(), test);
//			highLightEle(driver, valNoOfReviews, valNoOfReviews.getText(), test);
//			highLightEle(driver, lblNoOfApprovals, lblNoOfApprovals.getText(), test);
//			highLightEle(driver, valNoOfApprovals, valNoOfApprovals.getText(), test);
//			highLightEle(driver, lblApproverGroupList, lblApproverGroupList.getText(), test);
//			highLightEle(driver, lblUserGroupCode, lblUserGroupCode.getText(), test);
//			highLightEle(driver, workFlowDetlblUserName, "Label user name", test);
//			highLightEle(driver, workFlowDetlblRole, "label role", test);
//			highLightEle(driver, workFlowDetname1, workFlowDetname1.getText(), test);
//			highLightEle(driver, workFlowDetname2, workFlowDetname2.getText(), test);
//			highLightEle(driver, workFlowDetname3, workFlowDetname3.getText(), test);
//			highLightEle(driver, workFlowDetname4, workFlowDetname4.getText(), test);
//			highLightEle(driver, workFlowDetname5, workFlowDetname5.getText(), test);
//			highLightEle(driver, workFlowDetname6, workFlowDetname6.getText(), test);
//			highLightEle(driver, btnCancelWorkFlowDet, "Cancel button", test);
	//
//			click(btncrossWorkFlowDetails, "cross button");
	//
//			highLightEle(driver, lblCopyToApprovePage, "Lable caopy to", test);
//			highLightEle(driver, valCopyToApprovePage, "Lable caopy to", test);
//			highLightEle(driver, lblDocuments, "Label documents", test);
//			highLightEle(driver, valDocuments, valDocuments.getText(), test);
//			highLightEle(driver, lblDepartments, "Label departments", test);
//			highLightEle(driver, lblDepartmentNames, "Label department names", test);
//			highLightEle(driver, valDepartmentNames, valDepartmentNames.getText(), test);
//			highLightEle(driver, lblDocments, "label documents", test);
//			highLightEle(driver, valDocments, valDocments.getText(), test);
//			highLightEle(driver, lblPreview, "Label preview", test);
//			highLightEle(driver, btnPreview, "preview button", test);
	//
//			click(btnPreview, "preview button");
	//
//			TimeUtil.mediumWait();
//			driver.switchTo().parentFrame();
//			driver.switchTo().frame(1);
//			TimeUtil.shortWait();
//			waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);
//			highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyperlink for main document preview", test);
	//
//			click(hyperLinkMainDocPreviewApprovalAudit, "Hyperlink for main document preview");
	//
//			TimeUtil.shortWait();
//			scrollDownMethodUsingFor();
//			scrollUpMethodUsingFor();
//			TimeUtil.shortWait();
//			driver.switchTo().parentFrame();
//			TimeUtil.mediumWait();
	//
//			jsClick(btnCloseCmpltAuditTrailsExternal, "Preview close button");
	//
//			switchToDefaultContent(driver);
//			switchToBodyFrame(driver);
//			js.executeScript("arguments[0].scrollIntoView();", lblPrintReason);
//			highLightEle(driver, lblPrintReason, "Label print reason", test);
//			highLightEle(driver, valPrintReason, valPrintReason.getText(), test);
//			highLightEle(driver, lblFinalStatusRe_initiate1, "lblFinalStatusRe_initiate1", test);
//			highLightEle(driver, lblEventsRe_initiate, "lblEventsRe_initiate", test);
//			highLightEle(driver, lblInitiatedRe_initiate, lblInitiatedRe_initiate.getText(), test);
//			highLightEle(driver, lblinitiatorRe_initiate, lblInitiatedRe_initiate.getText(), test);
//			highLightEle(driver, lblDate, lblDate.getText(), test);
//			highLightEle(driver, lblRemarks_ReasonsRe_initiate, lblRemarks_ReasonsRe_initiate.getText(), test);
//			highLightEle(driver, lblProgressReport1, lblProgressReport1.getText(), test);
//			highLightEle(driver, lblApproveStatus1, lblApproveStatus1.getText(), test);
//			highLightEle(driver, lblApproveStatus2, lblApproveStatus2.getText(), test);
//			js.executeScript("arguments[0].scrollIntoView();", lblDecision);
//			highLightEle(driver, lblDecision, "Label decision", test);
//			highLightEle(driver, rdoApprove, "Approve radio button", test);
//			highLightEle(driver, rdoReturn, "Return radio button", test);
//			highLightEle(driver, rdoDrop, "Drop radio button", test);
	//
//			click(rdoApprove, "Approve button");
	//
//			highLightEle(driver, lblReasonsOrRemarks, lblReasonsOrRemarks.getText(), test);
//			highLightEle(driver, txtResonsOrRemarks, "Remarks Or Reasons textbox", test);
//			highLightEle(driver, linkAdd, "Hyper link add", test);
	//
//			click(linkAdd, "Hyper link add");
	//
//			highLightEle(driver, lblStandReasonsOrRemarks, "label standard reasons or remarks", test);
//			highLightEle(driver, btnSearchIcon, "Search button", test);
//			highLightEle(driver, btnCloseApproval, "close button", test);
//			highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "Label remarks or reasons", test);
	//
//			click(btnSearchIcon, "search button");
	//
//			sendText(txtSearchBox, Constants.approvedSugg, "approved");
	//
//			click(btnSearchIcon, "search icon");
//			click(rdoApproved, "Approval radio Button");
	//
//			highLightEle(driver, btnRemarksCancel, "Cancel button", test);
//			highLightEle(driver, btnAddRemarks, "Add button", test);
	//
//			click(btnAddRemarks, "Add button");
//			click(btnSubmitApproval, "Submit button");
	//
//			TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("Approverpwd"));
//			TimeUtil.mediumWait();
//			verifyeSignUniqueCode(confirmationHeadingApproval, confirmationTextApproval, btnDonePopUpApproval);
//			TimeUtil.shortWait();
			// ---------------------------------------------------------------------------------
//			highLightEle(driver, lblSearchBy, "Label search by", test);
//			highLightEle(driver, ddSearchBy, "Dropdown serach by", test);
//			click(ddSearchBy, "Search by dropdown");
//			highLightEle(driver, ddAppPrintDocUniqCode, "Dropdown Document unique code", test);
//			click(ddAppPrintDocUniqCode, "Dropdown Document uniq code");
//			highLightEle(driver, txtBoxuniqCode, "Textbox unique code", test);
//			sendText(txtBoxuniqCode, associateUniqueCode, associateUniqueCode);
//			highLightEle(driver, btnApplyApp, "Apply button", test);
//			click(btnApplyApp, "Apply button");
//			highLightEle(driver, btnTotalRecord, "Total record count button", test);
//			click(btnTotalRecord, "total records count button");
//			highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
//			highLightEle(driver, btnRcrdsCountCls, "Record count close button", test);
//			click(btnRcrdsCountCls, "records count close button");
//			click(selectingDocument, "selectingDocument");
//			highLightEle(driver, lblMainHeading, lblMainHeading.getText(), test);
//			highLightEle(driver, prinrRqstUniqcode, "Label print request unique code", test);
//			highLightEle(driver, valprinrRqstUniqcode, valprinrRqstUniqcode.getText(), test);
//			highLightEle(driver, lblDocUniqCodePrint, "Label document unique code", test);
//			highLightEle(driver, valDocUniqCodePrint, valDocUniqCodePrint.getText(), test);
//			highLightEle(driver, lblDocTitlePrint, "Label document title", test);
//			highLightEle(driver, valDocTitlePrint, valDocTitlePrint.getText(), test);
//			highLightEle(driver, lblPrintRequestWorkFlow, "Label print request work flow", test);
//			highLightEle(driver, valPrintRequestWorkFlow, "Work flow hyper link", test);
//			click(valPrintRequestWorkFlow, "Work flow hyper link");
//			highLightEle(driver, lblworkFlowDetails, lblworkFlowDetails.getText(), test);
//			highLightEle(driver, btncrossWorkFlowDetails, "Cross button", test);
//			highLightEle(driver, lblNoOfReviews, lblNoOfReviews.getText(), test);
//			highLightEle(driver, valNoOfReviews, valNoOfReviews.getText(), test);
//			highLightEle(driver, lblNoOfApprovals, lblNoOfApprovals.getText(), test);
//			highLightEle(driver, valNoOfApprovals, valNoOfApprovals.getText(), test);
//			highLightEle(driver, lblApproverGroupList, lblApproverGroupList.getText(), test);
//			highLightEle(driver, lblUserGroupCode, lblUserGroupCode.getText(), test);
//			highLightEle(driver, workFlowDetlblUserName, "Label user name", test);
//			highLightEle(driver, workFlowDetlblRole, "label role", test);
//			highLightEle(driver, workFlowDetname1, workFlowDetname1.getText(), test);
//			highLightEle(driver, workFlowDetname2, workFlowDetname2.getText(), test);
//			highLightEle(driver, workFlowDetname3, workFlowDetname3.getText(), test);
//			highLightEle(driver, workFlowDetname4, workFlowDetname4.getText(), test);
//			highLightEle(driver, workFlowDetname5, workFlowDetname5.getText(), test);
//			highLightEle(driver, workFlowDetname6, workFlowDetname6.getText(), test);
//			highLightEle(driver, btnCancelWorkFlowDet, "cancel button", test);
//			click(btncrossWorkFlowDetails, "cross button");
//			highLightEle(driver, lblCopyToApprovePage, "Lable caopy to", test);
//			highLightEle(driver, valCopyToApprovePage, "Lable caopy to", test);
//			highLightEle(driver, lblDocuments, "Label documents", test);
//			highLightEle(driver, valDocuments, valDocuments.getText(), test);
//			highLightEle(driver, lblDepartments, "Label departments", test);
//			highLightEle(driver, lblDepartmentNames, "Label department names", test);
//			highLightEle(driver, valDepartmentNames, valDepartmentNames.getText(), test);
//			highLightEle(driver, lblDocments, "label documents", test);
//			highLightEle(driver, valDocments, valDocments.getText(), test);
//			highLightEle(driver, lblPreview, "Label preview", test);
//			highLightEle(driver, btnPreview, "preview button", test);
//			click(btnPreview, "preview button");
//			TimeUtil.mediumWait();
//			driver.switchTo().parentFrame();
//			driver.switchTo().frame(1);
//			TimeUtil.shortWait();
//			waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);
//			highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyperlink for main document preview", test);
//			click(hyperLinkMainDocPreviewApprovalAudit, "Hyperlink for main document preview");
//			TimeUtil.shortWait();
//			scrollDownMethodUsingFor();
//			scrollUpMethodUsingFor();
//			TimeUtil.shortWait();
//			driver.switchTo().parentFrame();
//			TimeUtil.mediumWait();
//			jsClick(btnCloseCmpltAuditTrailsExternal, "Preview close button");
//			switchToDefaultContent(driver);
//			switchToBodyFrame(driver);
//			js.executeScript("arguments[0].scrollIntoView();", lblPrintReason);
//			highLightEle(driver, lblPrintReason, "Label print reason", test);
//			highLightEle(driver, valPrintReason, valPrintReason.getText(), test);
//			highLightEle(driver, lblFinalStatusRe_initiate1, "lblFinalStatusRe_initiate1", test);
//			highLightEle(driver, lblEventsRe_initiate, "lblEventsRe_initiate", test);
//			highLightEle(driver, lblInitiatedRe_initiate, lblInitiatedRe_initiate.getText(), test);
//			highLightEle(driver, lblinitiatorRe_initiate, lblInitiatedRe_initiate.getText(), test);
//			highLightEle(driver, lblDate, lblDate.getText(), test);
//			highLightEle(driver, lblRemarks_ReasonsRe_initiate, lblRemarks_ReasonsRe_initiate.getText(), test);
//			highLightEle(driver, lblProgressReport1, lblProgressReport1.getText(), test);
//			highLightEle(driver, lblApproveStatus1, lblApproveStatus1.getText(), test);
//			highLightEle(driver, lblApproveStatus2, lblApproveStatus2.getText(), test);
//			js.executeScript("arguments[0].scrollIntoView();", lblDecision);
//			highLightEle(driver, lblDecision, "Label decision", test);
//			highLightEle(driver, rdoApprove, "Approve radio button", test);
//			highLightEle(driver, rdoReturn, "Return radio button", test);
//			highLightEle(driver, rdoDrop, "Drop radio button", test);
//			click(rdoApprove, "Approve button");
//			highLightEle(driver, lblReasonsOrRemarks, lblReasonsOrRemarks.getText(), test);
//			highLightEle(driver, txtResonsOrRemarks, "Remarks Or Reasons textbox", test);
//			highLightEle(driver, linkAdd, "Hyper link add", test);
//			click(linkAdd, "Hyper link add");
//			highLightEle(driver, lblStandReasonsOrRemarks, "label standard reasons or remarks", test);
//			highLightEle(driver, btnSearchIcon, "Search button", test);
//			highLightEle(driver, btnCloseApproval, "close button", test);
//			highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "Label remarks or reasons", test);
//			click(btnSearchIcon, "search button");
//			sendText(txtSearchBox, Constants.approvedSugg, "returned");
//			click(btnSearchIcon, "search icon");
//			click(rdoApproved, "Approval radio Button");
//			highLightEle(driver, btnRemarksCancel, "Cancel button", test);
//			highLightEle(driver, btnAddRemarks, "Add button", test);
//			click(btnAddRemarks, "Add button");
//			click(btnSubmitApproval, "Submit button");
//			TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("Approverpwd"));
//			TimeUtil.mediumWait();
//			verifyeSignUniqueCode(confirmationHeadingApproval, confirmationTextApproval, btnDonePopUpApproval);
//			TimeUtil.shortWait();
	//
//			// ================================================================================================================

			highLightEle(driver, lblSearchBy, "Label serach by", test);
			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.printrequestsearchByDropdown_AC.getValue(),
					CommonStrings.printrequestsearchByDropdown_AR.getValue(), "Search By Dropdown");

			highLightEle(driver, ddAppTopRec, "Top250Records Dropdown", test);

			click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
					CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");

			highLightEle(driver, buttonApplyApp, "Apply button", test);

			click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, btnTotalRecord, "Total Records button", test);

			click2(buttonTotalRecord, "Click on ‘Total Records Count’ icon.", CommonStrings.Top250Records_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records icon");

			highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
			highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);

			click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close icon");

			highLightEle(driver, lblSearchBy, "Label serach by", test);
			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.printrequestsearchByDropdown_AC.getValue(),
					CommonStrings.printrequestsearchByDropdown_AR.getValue(), "Search By Dropdown");
			highLightEle(driver, ddAppPrintDocUniqCode, "Dropdown Document unique code", test);

			click2(ddAppPrintDocUniqCode, "Click on Print Request Unique Code option.",
					"<div><b>*</b> Print Request Unique Code option should be clicked.</div><div><b>*</b>Print Request Unique Code textbox should be displayed.",
					"Print Request Unique Code option.</div><div><b>*</b> Unique Code textbox is displayed.",
					"Print Request Unique Code option");

			highLightEle(driver, txtBoxuniqCode, "Textbox unique code", test);

			sendKeys(txtBoxuniqCode, "Enter the valid Unique Code into Print Request Unique Code textbox.", docUniqCode1,
					"Unique Code should be entered and it should be displayed in the textbox.", "Print Request Unique Code",
					"Print Request Unique Code textbox");

			highLightEle(driver, btnApplyApp, "Apply button", test);
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, btnTotalRecord, "Total record count button", test);

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ button.", CommonStrings.Top250Records_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records button");

			highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
			highLightEle(driver, btnRcrdsCountCls, "Record count close button", test);

			click2(btnRcrdsCountCls, "Click on Records Count Close button.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close button");

			highLightEle(driver, lblSearchBy, "Label serach by", test);
			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.printrequestsearchByDropdown_AC.getValue(),
					CommonStrings.printrequestsearchByDropdown_AR.getValue(), "Search By Dropdown");
			highLightEle(driver, ddAppDocTitle2, "Document title", test);
			click2(ddAppDocTitle2, "Click on Document Title option.", "Document Title option should be clicked.",
					"Document Title option.", "Document Title option");
			highLightEle(driver, txtBoxTitle, "Textbox like document title", test);
			sendKeys(txtBoxTitle, "Enter valid Doc. Title into the textbox.", docTitle,
					"Doc. Title should be entered and it should be displayed in the textbox.", "Doc. Title", "Doc. Title");
			click2(btnApplyApp, "Click on Apply button.",
					"<div></b>*</b> Apply button should be clicked.</div>"
							+ "<div></b>*</b> Records should be displayed based on search criteria.</div>",
					"Apply button.</div>" + "<div></b>*</b> Records are displayed based on search criteria.</div>",
					"Apply button");
			highLightEle(driver, btnTotalRecord, "Total records count button", test);
			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
					"Total Record Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					"Record Count Close icon");
			highLightEle(driver, lblSearchBy, "Label search by", test);
			highLightEle(driver, ddSearchBy, "Dropdown search by", test);
			click2(ddSearchBy, "Click on Search By Dropdown.", "<div></b>*</b> Search By Dropdown should be clicked.</div>"
					+ "<div></b>*</b> Top 250 records, Doc. Unique Code, Doc. Title, and Preparation Request Initiated Between options should be displayed.</div>",
					"Search By Dropdown.</div>"
							+ "<div></b>*</b> Top 250 records, Doc. Unique Code, Doc. Title, and Preparation Request Initiated Between options are displayed.</div>",
					"Search By Dropdown");
			highLightEle(driver, ddAppInitiatedBetween, "Initiated Between dropdown", test);
			click2(ddAppInitiatedBetween, "Click on Initiated Between option ",
					CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
					"Initated Between option");
			highLightEle(driver, iconCalender, "Calender Icon", test);
			click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
					"Calender Icon." + "<div></b>*</b> Dates are displayed.", "Calender Icon");
			selectDateInitiatedBtwn(btnApplyCal);
			click2(btnApplyApp, "Click on Apply button.",
					"<div></b>*</b> Apply button should be clicked.</div>"
							+ "<div></b>*</b> Records should be displayed based on search criteria.</div>",
					"Apply button.</div>" + "<div></b>*</b> Records are displayed based on search criteria.</div>",
					"Apply button");
			highLightEle(driver, btnTotalRecord, "Total records count button", test);
			click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
					CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
					"Total Record Count icon");
			highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
			highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
			click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					"Record Count Close icon");
			highLightEle(driver, lblSearchBy, "Label serach by", test);
			click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.printrequestsearchByDropdown_AC.getValue(),
					CommonStrings.printrequestsearchByDropdown_AR.getValue(), "Search By Dropdown");

			highLightEle(driver, ddAppPrintDocUniqCode, "Dropdown Document unique code", test);

			click2(ddAppPrintDocUniqCode, "Click on Print Request Unique Code.",
					"<div><b>*</b> Print Request Unique Code should be clicked.</div><div><b>*</b>Unique Code textbox should be displayed.",
					"Print Request Unique Code.</div><div><b>*</b> Unique Code textbox is displayed.",
					"Print Request Unique Code");

			highLightEle(driver, txtBoxuniqCode, "Textbox Unique Code", test);

			sendKeys(txtBoxuniqCode, "Enter the valid Unique Code into Print Request Unique Code textbox.", docUniqCode1,
					"Unique Code should be entered and it should be displayed in the textbox.", "Print Request Unique Code",
					"Print Request Unique Code textbox");

			highLightEle(driver, btnApplyApp, "Apply button", test);
			click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), "Apply button");

			highLightEle(driver, btnTotalRecord, "Total record count button", test);

			click2(btnTotalRecord, "Click on ‘TotalRecords Count’ button.", CommonStrings.Top250Records_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records button");

			highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
			highLightEle(driver, btnRcrdsCountCls, "Record count close button", test);

			click2(btnRcrdsCountCls, "Click on Records Count Close button.",
					CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
					" Records Count Close button");
			click2(selectingDocument, "Click on 'Print Request Unique Code value.",
					"<div><b>*</b> Print Request Unique Code value should be clicked.</div><div><b>*</b> Print Request Registration Approval screen should be displayed.</div>",
					"Print Request Unique Code value.</div><div><b>*</b> Print Request Registration Approval screen is displayed.</div>",
					"Print Request Unique Code");
			highLightEle(driver, lblMainapprovalHeading, lblMainapprovalHeading.getText(), test);
			highLightEle(driver, prinrRqstUniqcode, "Label print request unique code", test);
			highLightEle(driver, valprinrRqstUniqcode, valprinrRqstUniqcode.getText(), test);
			highLightEle(driver, lblDocUniqCodePrintapp, "Label document unique code", test);
			highLightEle(driver, documentuniquecodeappovalvalue, documentuniquecodeappovalvalue.getText(), test);
			highLightEle(driver, lblDocTitlePrint, "Label document title", test);
			highLightEle(driver, valDocTitlePrint, valDocTitlePrint.getText(), test);
			highLightEle(driver, lblPrintRequestWorkFlow, "Label print request work flow", test);
			highLightEle(driver, valPrintRequestWorkFlow, "Work flow hyper link", test);
			click2(valPrintRequestWorkFlow, "Click on Print Request Work Flow hyperlink.",
					"<div><b>*</b> Print Request Work Flow hyperlink should be clicked.</div><div><b>*</b> Workflow Details screen should be displayed.</div>",
					"Work Flow hyperlink.</div><div><b>*</b> Workflow Details screen is displayed.</div>",
					"Print Request Work Flow hyperlink");
			highLightEle(driver, lblworkFlowDetails, lblworkFlowDetails.getText(), test);
			highLightEle(driver, btncrossWorkFlowDetails, "Cross button", test);
			highLightEle(driver, lblNoOfReviews, lblNoOfReviews.getText(), test);
			highLightEle(driver, valNoOfReviews, valNoOfReviews.getText(), test);
			highLightEle(driver, lblNoOfApprovals, lblNoOfApprovals.getText(), test);
			highLightEle(driver, valNoOfApprovals, valNoOfApprovals.getText(), test);
			highLightEle(driver, lblApproverGroupList, lblApproverGroupList.getText(), test);
			highLightEle(driver, lblUserGroupCode, lblUserGroupCode.getText(), test);
			highLightEle(driver, workFlowDetlblUserName, "Label user name", test);
			highLightEle(driver, workFlowDetlblRole, "label role", test);
			highLightEle(driver, workFlowDetname1, workFlowDetname1.getText(), test);
			highLightEle(driver, workFlowDetname2, workFlowDetname2.getText(), test);
			highLightEle(driver, workFlowDetname3, workFlowDetname3.getText(), test);
//			highLightEle(driver, workFlowDetname4, workFlowDetname4.getText(), test);
//			highLightEle(driver, workFlowDetname5, workFlowDetname5.getText(), test);
//			highLightEle(driver, workFlowDetname6, workFlowDetname6.getText(), test);

			click2(btncrossWorkFlowDetails, "Click on cross(X)icon.",
					"<div><b>*</b> Cross(X) icon should be clicked.</div><div><b>*</b> Print Request Registration Approval screen should be displayed.</div>",
					"Cross(X) icon is clicked.</div><div><b>*</b> PrintRequest Registration Approval screen is displayed.</div>",
					"Cross(X) icon");

			js.executeScript("arguments[0].scrollIntoView();", lblDocuments);
			highLightEle(driver, lblDocuments, "Label documents", test);
			highLightEle(driver, valDocuments, valDocuments.getText(), test);
			highLightEle(driver, lblDepartments, "Label departments", test);
			highLightEle(driver, lblDepartmentNames, "Label department names", test);
			highLightEle(driver, valDepartmentNames, valDepartmentNames.getText(), test);
			highLightEle(driver, lblDocments, "label documents", test);
			highLightEle(driver, valDocments, valDocments.getText(), test);
			highLightEle(driver, lblPreview, "Label preview", test);
			highLightEle(driver, btnPreview, "preview button", test);

			click2(btnPreview, "Click on preview button.",
					"<div><b>*</b> Preview button should be clicked.</div><div><b>*</b> Preview should be displayed.",
					"Preview button.</div><div><b>*</b> Preview is displayed.", "Preview button");

			TimeUtil.mediumWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.shortWait();
			waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);
			highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyperlink for main document preview", test);

			click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperLink.",
					"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
					"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
					"Main Document hyperlink.");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			click(hyperLinkAssociatePreviewApprovalAudit, "hyperLinkAssociatePreviewApprovalAudit");

			click2(hyperLinkAssociatePreviewApprovalAudit, "Click on Associate Document hyperLink.",
					"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associte Document preview should be displayed.</div>",
					"Associate Document hyperlink.</div><div><b>*</b> Associte Document preview is displayed.</div>",
					"Associate Document hyperlink");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			highLightEle(driver, btnCloseCmpltAuditTrailsExternal, "btnPreviewClose", test);

			click2(btnCloseCmpltAuditTrailsExternal, "Click on preview close(X) button.",
					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> PrintRequest Registration Approval screen should be displayed.</div>",
					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Print Request Registration Approval screen is displayed.</div>",
					"Previre close(X) button");

			switchToDefaultContent(driver);
			switchToBodyFrame(driver);

			js.executeScript("arguments[0].scrollIntoView();", lblPrintReason);
			highLightEle(driver, lblPrintReason, "Label print reason", test);
			highLightEle(driver, valPrintReason, valPrintReason.getText(), test);
			highLightEle(driver, lblFinalStatusRe_initiate1, "lblFinalStatusRe_initiate1", test);
			highLightEle(driver, lblEventsRe_initiate, "lblEventsRe_initiate", test);
			highLightEle(driver, lblInitiatedRe_initiate, lblInitiatedRe_initiate.getText(), test);
			highLightEle(driver, lblinitiatorRe_initiate, lblInitiatedRe_initiate.getText(), test);
			highLightEle(driver, lblDate, lblDate.getText(), test);
			highLightEle(driver, lblRemarks_ReasonsRe_initiate, lblRemarks_ReasonsRe_initiate.getText(), test);
			highLightEle(driver, lblProgressReport1, lblProgressReport1.getText(), test);
			highLightEle(driver, lblApproveStatus1, lblApproveStatus1.getText(), test);
			highLightEle(driver, lblApproveStatus2, lblApproveStatus2.getText(), test);
			js.executeScript("arguments[0].scrollIntoView();", lblDecision);
			highLightEle(driver, lblDecision, "Label decision", test);
			highLightEle(driver, rdoApprove, "Approve radio button", test);
			highLightEle(driver, rdoReturn, "Return radio button", test);
			highLightEle(driver, rdoDrop, "Drop radio button", test);

			click2(rdoApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
					CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
			highLightEle(driver, lblReasonsOrRemarks, lblReasonsOrRemarks.getText(), test);
			highLightEle(driver, txtResonsOrRemarks, "Remarks Or Reasons textbox", test);
			highLightEle(driver, linkAdd, "Hyper link add", test);
			click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
					CommonStrings.ApproverAddbutton_AR.getValue(), "+Add button");
			highLightEle(driver, lblStandReasonsOrRemarks, "label standard reasons or remarks", test);
			highLightEle(driver, btnSearchIcon, "Search button", test);
			highLightEle(driver, btnCloseApproval, "close button", test);
			highLightEle(driver, lblResonsOrRemarksStandReasonsOrRemarks, "Label remarks or reasons", test);
			click2(btnSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
			TimeUtil.shortWait();
			sendKeys(txtSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.", approved,
					"<div><b>*</b> Remarks/Reasons should be entered and displayed into textbox.</div>",
					"Remarks/Reasons.</div>","Search This Page Textbox");
			highLightEle(driver, rdoApproved, "Approved Radio button", test);
			click2(rdoApproved, "Click on Approved radio button.", CommonStrings.Approvebutton_AC.getValue(),
					CommonStrings.Approvebutton_AR.getValue(), "Approved Radio button");
			highLightEle(driver, btnRemarksCancel, "Remarks Cancel button", test);
			highLightEle(driver, btnAddRemarks, "AddRemarks button", test);
			click2(btnAddRemarks, "Click on Add button.",
					"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Print Request Registration Approval screen should be displayed.</div>",
					"Add button.</div><div><b>*</b> Print Request Registration Approval screen is displayed.</div>",
					"Add button");
			highLightEle(driver, btnSubmitApproval, "Submitt button", test);
			click2(btnSubmitApproval, "Click Submit button",
					"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
					"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit Button");
			TimeUtil.shortWait();
			highLightEle(driver, Esign, "e-sign Textbox", test);
			sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Approverpwd_ST"),
					CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

			highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
			click2(EsignProceed, "Click on Proceed button.",
					"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Print Request Registration Approved along with Unique Code and Done button.</div>",
					"Proceed button.</div>"
							+ "<div><b>*</b> Confirmation Message is displayed as Document Print Request Registration Approved along with Unique Code and Done button.</div>",
					"Proceed button");
			TimeUtil.shortWait();
			Confirmationmsg2(labelconfirmation, Confirmationtext);

			highLightEle(driver, buttonDonePopUpRevision, "Done button", test);

			click2(buttonDonePopUpRevision, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Print Request Approval Tasks screen should be displayed.</div>",
					"Done button.</div><div><b>*</b> Print Request Approval Tasks screen is displayed.</div>",
					"Done button");
		}


}
