package com.Automation.Pages.Document_Transfer_Flows_310V;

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

public class Print_Request_Flow_310V_DT extends ActionEngine {

	public static String initMainDocUniqueCode = "";
	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

	}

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
	@FindBy(xpath = "//span[@class='select2-results']/ul/li[text()='Doc. Title']")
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

	@FindBy(xpath = "//span[@id='SubTitle']/parent::div/parent::div")
	WebElement lblMainHeading2;

	@FindBy(xpath = "//label[text()='Unique Code']")
	WebElement lbluniqCodePrint2;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PrintReqCode']")
	WebElement valuniqCodePrint2;

	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement lblDocUniqCodePrint2;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_DocumentuCode']/following-sibling::label")
	WebElement valDocUniqCodePrintreg;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement lblDocTitlePrint;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PrintReqDesc']/following-sibling::label")
	WebElement valDocTitlePrint;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement lblMainHeading;

	@FindBy(xpath = "//span[@id= 'MainTitle']/parent::div/parent::div")
	WebElement lblMainapprovalHeading;

	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement lbluniqCodePrint;

	@FindBy(xpath = "//label[text()='Unique Code']/following-sibling::input")
	WebElement valuniqCodePrint;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Document Unique Code']")
	WebElement lblDocUniqCodePrint;

	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement lblDocUniqCodePrintapp;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_DocumentuCode']/following-sibling::label")
	WebElement documentuniquecodeappovalvalue;

	@FindBy(xpath = "(//tbody/tr[@class='click-row odd']/child::td[1])[1]")
	WebElement valDocUniqCodePrint;

	@FindBy(xpath = "(//tbody/tr[@class='click-row even']/child::td[1])[1]")
	WebElement valDocUniqCodePrint2;

	@FindBy(xpath = "(//tbody/tr[@class='click-row odd']/child::td[1])[2]")
	WebElement valDocUniqCodePrint3;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Document Title']")
	WebElement lblDescriptionPrint;

	@FindBy(xpath = "(//tbody/tr[@class='click-row odd']/child::td[2])[1]")
	WebElement valdescriptionPrint;

	@FindBy(xpath = "(//tbody/tr[@class='click-row even']/child::td[2])[1]")
	WebElement valDescriptionPrint2;

	@FindBy(xpath = "(//tbody/tr[@class='click-row odd']/child::td[2])[2]")
	WebElement valDescriptionPrint3;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Effective From']")
	WebElement lbleffectivefrom;

	@FindBy(xpath = "(//tbody/tr[@class='click-row odd']/child::td[3])[1]")
	WebElement vallbleffectivefrom1;

	@FindBy(xpath = "(//tbody/tr[@class='click-row even']/child::td[3])[1]")
	WebElement vallbleffectivefrom2;

	@FindBy(xpath = "(//tbody/tr[@class='click-row odd']/child::td[3])[2]")
	WebElement vallbleffectivefrom3;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Review Before']")
	WebElement lblreviewbefore;

	@FindBy(xpath = "(//tbody/tr[@class='click-row odd']/child::td[4])[1]")
	WebElement valreviewbefore1;

	@FindBy(xpath = "(//tbody/tr[@class='click-row even']/child::td[4])[1]")
	WebElement valreviewbefore2;

	@FindBy(xpath = "(//tbody/tr[@class='click-row odd']/child::td[4])[2]")
	WebElement valreviewbefore3;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[text()='Valid Upto']")
	WebElement lblvalidupto;

	@FindBy(xpath = "(//tbody/tr[@class='click-row odd']/child::td[5])[1]")
	WebElement valvalidupto1;

	@FindBy(xpath = "(//tbody/tr[@class='click-row even']/child::td[5])[1]")
	WebElement valvalidupto2;

	@FindBy(xpath = "(//tbody/tr[@class='click-row odd']/child::td[5])[2]")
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

	@FindBy(xpath = "//label[text()='Print Request Work Flow']")
	WebElement lblPrintRequestWorkFlow;

	@FindBy(xpath = "//button[@id='WorkFlowDetBtn']")
	WebElement valPrintRequestWorkFlow;

	@FindBy(xpath = "//span[text()='Workflow Details']")
	WebElement lblworkFlowDetails;

	@FindBy(id = "WorkFlowDetCloseBtn")
	WebElement btncrossWorkFlowDetails;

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

	@FindBy(xpath = "//button[@class='DMSPrintRequest_PreDocumentAddRemoveBtn btn btn-sm selected']")
	WebElement btnRemove_Documents;

	// Search icon
	@FindBy(xpath = "//span[@id='DMSPrintRequest_PreDocumentbtnClientSearch']")
	WebElement iconSearch;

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

	@FindBy(xpath = "//button[@id='DMSPrintRequest_UserGroup_selectBtn']")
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

	@FindBy(xpath = "//label[text()='Pages']")
	WebElement lblPagesPrintRange;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PageRangeType']/../../../descendant::input[@id='PageRangeType_1']")
	WebElement rdoPagesPrintRange;
	@FindBy(xpath = "//label[text()='All']")
	WebElement lblall;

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

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "cfnMsg_Message")
	WebElement labelconfirmation;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDonePopUpRevision;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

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

	@FindBy(xpath = "//input[@id='DocAllowComment_1']/parent::td/a")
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

//			@FindBy(xpath = LocatorsRepository.btnClosePreview1)
//			WebElement btnPreviewCloseAudit;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[2]/div[1]/div[1]/div[1]/span[1]\r\n")
	WebElement btnPreviewCloseAudit;

	@FindBy(id = "btnAdvSearch")
	WebElement btnAdvancedSearch;

	@FindBy(xpath = "//span[@class='select2-results']/ul/li[text()='Print ID']")
	WebElement rePrintId;

	@FindBy(xpath = "//span[@class='select2-results']/ul/li[text()='Print Request Unique Code']")
	WebElement lblPrintRequestUniquecode;

	@FindBy(id = "SrhDescription")
	WebElement txtboxPrintRequestUniquecode;

	// search by label
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropdowndAppTopRecords;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement textboxuniqCode;// Document Unique Code

	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement buttonApplyApp;

	@FindBy(id = "btnTtlRcrds")
	WebElement buttonTotalRecord;

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	@FindBy(xpath = "//li[text()='Print Request Unique Code']")
	WebElement ddAppPrintDocUniqCode;

	@FindBy(xpath = "//span[@class='select2-results']/ul/li[text()='Print ID']")
	WebElement ddAppPrintID;
	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtBoxTitle;//

	// input[@id='SrhDescription']

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement ttlRcrdCountMsg;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	@FindBy(className = "toast-message")
	WebElement totalRecordCountMessage;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement buttonRecordsCountClose;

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

	@FindBy(xpath = "//span[@title='Print Request Approval']")
	WebElement printRequestElement;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement lblprintrequestapproval;

	// --------------------------------approvals
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement searchThispageApproval;

	// search button
	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement btnClientSearch;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintReqCode']")
	WebElement prinrRqstUniqcode;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintReqCode']/following-sibling::div")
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
	// ---------------------------------------------------------------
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

	// --------------------------------------------------------------------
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

	// .....................Print.................................................

	@FindBy(xpath = LocatorsRepository.selectingSecondDoc)
	WebElement selectingSecondDocument;

	@FindBy(xpath = "//ul[@class='list-group']/li/span[text()='Print']")
	WebElement printlbl;

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement lblprintlistdocuments;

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

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLinkannexurePreviewApproval;

	@FindBy(id = "select2-PrinterSelList-container")
	WebElement printdropdown;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement printdrivertetbox;

	@FindBy(xpath = "//input[@id='fileInput']/following-sibling::span/descendant::li")
	WebElement printdiverval;

	@FindBy(id = "btnPrint")
	WebElement printbutton;

	@FindBy(xpath = "//p[text()='Print Completed Successfully']")
	WebElement printsuccessfullmsg;

	@FindBy(xpath = "//button[text()='Ok']")
	WebElement okbutton;

	/*
	 * This Method is for Document print request initiatipon transaction
	 */

	public void printRequestInitiation2_310(HashMap<String, String> testData) throws Throwable {
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div></b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div></b>*</b> Document Manager menu should be displayed.</div>",
				"docs iq icon.</div>" + "<div></b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");
		highLightEle(driver, docManagerMenu, "Document Manager Menu.", test);
		click2(docManagerMenu, "Click on Document Manager Menu.",
				"<div></b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div></b>*</b> List of menus should be displayed.</div>"
						+ "<div></b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div></b>*</b> List of menus are displayed.</div>"
						+ "<div></b>*</b> Transactions menu is displayed.</div>",
				"Document Manager Menu");
		highLightEle(driver, transMenu, "Transactions menu", test);
		click2(transMenu, "Click On Transactions Menu.",
				"<div></b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div></b>*</b> List of menus should be displayed.</div>"
						+ "<div></b>*</b> Document Preparation Request menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div></b>*</b> List of menus are displayed.</div>"
						+ "<div></b>*</b> Document Preparation Request menu is displayed.</div>",
				"Transactions Menu");
		highLightEle(driver, subMenuprintRequest, "Print request submenu", test);
//			click(subMenuprintRequest, "Print request submenu");
		click2(subMenuprintRequest,
				"Click on Print Request menu, 'Print Request Main Document Type List' screen should display",
				"<div></b>*</b> Print Request menu should be clicked.</div>"
						+ "<div></b>*</b> Print Request Main Document Type List' screen should displayed.</div>",

				"Print Request menu.</div><div></b>*</b> Print Request Main Document Type List' screen is displayed.</div>",
				"Print Request menu");
		switchToBodyFrame(driver);
		click2(btnClientSearch, "Click on 'Search This Page' icon.",
				"<div></b>*</b> Search This Page icon should be clicked.</div>"
						+ "<div></b>*</b> ‘Search This Page’ search textbox should be displayed.</div>",
				"'Search This Page' icon.</div>"
						+ "<div></b>*</b> ‘Search This Page’ search textbox is displayed.</div>",
				"Search This Page icon");
		sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ textbox.",
				testData.get("mainDocType"), "Entered data should be displayed in the ‘Search This Page’ textbox.",
				"Document type ", "Document type ");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search icon", test);
		highLightEle(driver, btnTotalRecord, "Total records count button", test);
//			click2(btnAdvancedSearch, "Click Advance search button", CommonStrings.AdvanceSearch_AC.getValue(),
//					CommonStrings.AdvanceSearch_AR.getValue());
//			click2(btnAdvancedSearch, "Click Advance search button", CommonStrings.AdvanceSearch_2AC.getValue(),
//					CommonStrings.AdvanceSearch_2AR.getValue());
		highLightEle(driver, lblRecordsPerPage, "label records per page", test);
		highLightEle(driver, txtBoxRecPerPage, "Textbox records per page", test);
		highLightEle(driver, lblpageNo, "Label page no", test);
		highLightEle(driver, txtBoxPageNo, "Textbox page no", test);
		highLightEle(driver, btnTotalRecord, "btnTotalRecord", test);
//			highLightEle(driver, lblRecordsPerPage, "label records per page", test);
//			highLightEle(driver, txtBoxRecPerPage, "Textbox records per page", test);
//			highLightEle(driver, lblpageNo, "lblpageNo", test);
//			highLightEle(driver, txtBoxPageNo, "txtBoxPageNo", test);
		highLightEle(driver, lblSearchBy, "Label search by", test);
		highLightEle(driver, ddSearchBy, "Search by dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div></b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div></b>*</b> Top 250 records, Main Document Type, Description, options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div></b>*</b> Top 250 records, Main Document Type, Description, options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, topRecords, "top 250 records", test);
		highLightEle(driver, maindocTypePrint, "Main document type", test);
		highLightEle(driver, descriptionprint, "Description", test);
		highLightEle(driver, topRecords, "top 250 records", test);
		click2(topRecords, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.",
				"<div></b>*</b> Apply button should be clicked.</div>"
						+ "<div></b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div></b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		highLightEle(driver, btnTotalRecord, "total records count button", test);
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
		highLightEle(driver, btnRcrdsCountCls, "Records count close button", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		highLightEle(driver, lblSearchBy, "Label search by", test);
		highLightEle(driver, ddSearchBy, "Dropdown search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div></b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div></b>*</b> Top 250 records, Main Document Type, Description, options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div></b>*</b> Top 250 records, Main Document Type, Description, options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, maindocTypePrint, "Main document type", test);
		click2(maindocTypePrint, "Click on 'Main Document Type' option.",
				"'Main Document Type’ option should be clicked.", "'Main Document Type’ option.</div>",
				"Main Document Type option");
		highLightEle(driver, txtLikeMainDocType, "Textbox like for main document type", test);
		sendKeys(txtLikeMainDocType, "Enter valid Main Document Type into the Like textbox.",
				testData.get("mainDocType"), "Entered Main Document Type should be displayed in the Like textbox.",
				"Document Type.</div>", "Main Document Type Like textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.",
				"<div></b>*</b> Apply button should be clicked.</div>"
						+ "<div></b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div></b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		highLightEle(driver, btnTotalRecord, "total records count button", test);
		highLightEle(driver, btnTotalRecord, "total records count button", test);
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
		highLightEle(driver, btnRcrdsCountCls, "Records count close button", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		highLightEle(driver, lblSearchBy, "Label search by", test);
		highLightEle(driver, ddSearchBy, "Search by dropdown", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div></b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div></b>*</b> Top 250 records, Main Document Type, Description, options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div></b>*</b> Top 250 records, Main Document Type, Description, options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, descriptionprint, "Description", test);
		click2(descriptionprint, "Click on 'Description’ option.", "Description option should be clicked.",
				"'Description’ option.", "Description option");
		highLightEle(driver, txtLikeDocTitle, "description", test);
		sendKeys(txtLikeDocTitle, "Enter valid Description into the Like textbox", testData.get("description"),
				"Entered Description should be displayed in the Like textbox.", "Description.",
				"Description Like textbox");
		highLightEle(driver, btnApplyApp, "Apply button", test);
		click2(btnApplyApp, "Click on Apply button.",
				"<div></b>*</b> Apply button should be clicked.</div>"
						+ "<div></b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div></b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");
		highLightEle(driver, btnTotalRecord, "total records count button", test);
		highLightEle(driver, btnTotalRecord, "total records count button", test);
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");
		highLightEle(driver, ttlRcrdCountMsg, ttlRcrdCountMsg.getText(), test);
		highLightEle(driver, btnRcrdsCountCls, "Records count close button", test);
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");
		click2(selectingDocument, "Click on Main Document Type value.",
				"<div></b>*</b> Main Document Type vale should be clicked.</div>"
						+ "<div></b>*</b> Print Request Main Document(s) List screen should be displayed.</div>",
				"Main Document Type value.</div>"
						+ "<div></b>*</b> Print Request Main Document(s) List screen is displayed.</div>",
				"Main Document Type value");
		TimeUtil.shortWait();

		click2(btnClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		String unique_code = Document_Transfer_Flow_310V_DT.mainDocUniqueCode;
		String uniquecode = unique_code.substring(0, unique_code.length() - 5);
//		String uniquecode ="Imbruvica_M15329-000";
		sendKeys(txtBxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into ‘Search this Page’ textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered.</di><div><b>*</b> Records should be displayed based on the search criteria.</div>",
				"Unique Code.</div>", "Search this page textbox");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search icon", test);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		highLightEle(driver, btnTotalRecord, "Total Records button", test);

		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records icon");

		highLightEle(driver, ttlRcrdCountMsg, "Total Records Count Message", test);
		highLightEle(driver, btnRcrdsCountCls, "buttonRecordsCountClose", test);

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		// click(btnAdvancedSearch, "clicking Advanced Search icon");
		highLightEle(driver, lblRecordsPerPage, "Label records per page", test);
		highLightEle(driver, txtBoxRecPerPage, "Textbox records per page", test);
		highLightEle(driver, lblpageNo, "Label page no", test);
		highLightEle(driver, txtBoxPageNo, "Textbox pageno", test);
		highLightEle(driver, lblSearchBy, "Label search by", test);
		highLightEle(driver, ddSearchBy, "Dropdown search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div></b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div></b>*</b> Top 250 records, Doc. Unique Code, Doc. Title, and Preparation Request Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div></b>*</b> Top 250 records, Doc. Unique Code, Doc. Title, and Preparation Request Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, ddAppTopRec, "Top 250 records", test);
		highLightEle(driver, ddAppDocUniqCode, "Unique code", test);
		highLightEle(driver, ddAppDocTitle, "Document title", test);
		highLightEle(driver, ddAppPreparationInitiatedBetween, "Initiated between", test);
		highLightEle(driver, ddAppTopRec, "Top 250 Records", test);
		click2(ddAppTopRec, "Click on Top 250 Records option.", "Top 250 Records option should be clicked.",
				"Top 250 Records option.</div>", "Top 250 records option");
		highLightEle(driver, btnApplyApp, "Apply button", test);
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
		// click(btnAdvancedSearch, "clicking Advanced Search icon");
		highLightEle(driver, lblSearchBy, "Label search by", test);
		highLightEle(driver, ddSearchBy, "Dropdown search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div></b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div></b>*</b> Top 250 records, Doc. Unique Code, Doc. Title, and Preparation Request Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div></b>*</b> Top 250 records, Doc. Unique Code, Doc. Title, and Preparation Request Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, ddAppDocUniqCode, "Document unique code", test);
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option",
				"<div></b>*</b> Doc. Unique Code option should be clicked.</div>", "Doc. Unique Code option.",
				"Doc. Unique Code option");
		highLightEle(driver, txtBoxuniqCode, "Textbox like unique code", test);

		sendKeys(txtBoxuniqCode, "Enter valid Doc.Unique code into the textbox.", uniquecode,
				"Entered Doc.Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");
		highLightEle(driver, btnApplyApp, "Apply button", test);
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
		highLightEle(driver, ddAppDocTitle, "Document title", test);
		click2(ddAppDocTitle, "Click on Doc. Title option", "Doc. Title option should be clicked", "Doc. Title option.",
				"Doc. Title option");
		highLightEle(driver, txtBoxTitle, "Textbox like document title", test);
		sendKeys(txtBoxTitle, "Enter valid Doc. Title into the textbox.", testData.get("docTitle"),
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
//			highLightEle(driver, ddAppPreparationInitiatedBetween, docTitle, test);

		highLightEle(driver, ddAppPreparationInitiatedBetween, "Initiated Between dropdown", test);
		click2(ddAppPreparationInitiatedBetween, "Click on Preparation Request Initiated Between option ",
				"<div><b>*</b> Preparation Request Initiated Between option should be clicked.</div><div><b>*</b> Preparation Request Initiated Between Calender should be displayed.</div>",
				"Preparation Request Initiated Between option.</div><div><b>*</b> Preparation Request Initiated Between Calender is displayed.</div>",
				"Preparation Request Initated Between option");
		highLightEle(driver, iconCalender, "Calender Icon", test);
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon.</div>" + "<div></b>*</b> Selected dates are displayed.", "CalenderIcon");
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
		highLightEle(driver, lblSearchBy, "Label search by", test);
		highLightEle(driver, ddSearchBy, "Dropdown search by", test);
		click2(ddSearchBy, "Click on Search By Dropdown.", "<div></b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div></b>*</b> Top 250 records, Doc. Unique Code, Doc. Title, and Preparation Request Initiated Between options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div></b>*</b> Top 250 records, Doc. Unique Code, Doc. Title, and Preparation Request Initiated Between options are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, ddAppDocUniqCode, "Document unique code", test);
		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option",
				"<div></b>*</b> Doc. Unique Code option should be clicked.</div>", "Doc. Unique Code option.",
				"Doc. Unique Code option");
		highLightEle(driver, txtBoxuniqCode, "Textbox like unique code", test);

		sendKeys(txtBoxuniqCode, "Enter valid Doc. Unique code into the textbox.", uniquecode,
				"Entered Doc. Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");
		highLightEle(driver, btnApplyApp, "Apply button", test);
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
		click2(selectingDocument, "Click on Doc. Unique Code value.",

				"<div></b>*</b> Doc. Unique Code value should be clicked.</div>"
						+ "<div></b>*</b> Print Request Document List screen should be displayed.</div>",
				"Doc. Unique Code value." + "<div></b>*</b> Print Request Document List screen is displayed.</div>",
				"Doc. Unique Code value.");
//			highLightEle(driver, lblMainHeading, "Main Heading Label", test);

		// click(selectingDocument, "selectingDocument");
//			highLightEle(driver, lblMainHeading, "MainHeading", test);
//			highLightEle(driver, lbluniqCodePrint, "label unique code", test);
//			highLightEle(driver, valuniqCodePrint, "Value unique code", test);
//			highLightEle(driver, lblDocUniqCodePrint, "label unique code", test);
//			highLightEle(driver, valDocUniqCodePrint, "Value unique code", test);
//			highLightEle(driver, lblDocTitlePrint, "label document Title", test);
//			highLightEle(driver, valDocTitlePrint, "Value document Title", test);
//			highLightEle(driver, lblPrintRequestWorkFlow, "label print request workflow", test);
//			click(valPrintRequestWorkFlow, "valPrintRequestWorkFlow");
//			highLightEle(driver, lblworkFlowDetails, "label work flow details", test);
//			highLightEle(driver, btncrossWorkFlowDetails, "cross button ", test);
//			highLightEle(driver, lblNoOfReviews, "label no of reviews", test);
//			highLightEle(driver, valNoOfReviews, "value no of reviews", test);
//			highLightEle(driver, lblNoOfApprovals, "label no of approvals", test);
//			highLightEle(driver, valNoOfApprovals, "value no of approvals", test);
//			highLightEle(driver, lblApproverGroupList, "label approver group list", test);
//			highLightEle(driver, lblUserGroupCode, "label user group code", test);
//			highLightEle(driver, workFlowDetlblUserName, "workFlowDetlblUserName", test);
//			highLightEle(driver, workFlowDetlblRole, "workFlowDetlblRole", test);
//			highLightEle(driver, workFlowDetname1, "workFlowDetname1", test);
//			highLightEle(driver, workFlowDetname2, "workFlowDetname2", test);
//			highLightEle(driver, workFlowDetname3, "workFlowDetname3", test);
//			highLightEle(driver, workFlowDetname4, "workFlowDetname4", test);
//			highLightEle(driver, workFlowDetname5, "workFlowDetname5", test);
//			highLightEle(driver, workFlowDetname6, "workFlowDetname6", test);
//			highLightEle(driver, btnCancelWorkFlowDet, "btnCancelWorkFlowDet", test);
//			click(btncrossWorkFlowDetails, "cross button work flow detail");
//			highLightEle(driver, lblPrint, "lblPrint", test);
//			highLightEle(driver, valPrint1, "valPrint1", test);
//			highLightEle(driver, valPrint2, "valPrint2", test);
//			highLightEle(driver, valPrint3, "valPrint3", test);
//			highLightEle(driver, valPrint4, "valPrint4", test);
//			click(valPrint1, "valPrint1");
//			TimeUtil.shortWait();
//			highLightEle(driver, lblIssuanceCodePrefix, "lblIssuanceCodePrefix", test);
//			highLightEle(driver, valIssuanceCodePrefix, "valIssuanceCodePrefix", test);
//			highLightEle(driver, lblIssuanceCodeSuffix, "lblIssuanceCodeSuffix", test);
//			// highLightEle(driver, valIssuanceCodeSuffix);
//			highLightEle(driver, lblIssuanceCode, "lblIssuanceCode", test);
//			highLightEle(driver, lblIssuanceCode, "lblIssuanceCode", test);
//			highLightEle(driver, valIssuanceCode, "valIssuanceCode", test);
//			click(valPrint2, "valPrint2");
//			TimeUtil.shortWait();
//			highLightEle(driver, lblIssuanceCodePrefix, "lblIssuanceCodePrefix", test);
//			highLightEle(driver, valIssuanceCodePrefix, "valIssuanceCodePrefix", test);
//			highLightEle(driver, lblIssuanceCodeSuffix, "lblIssuanceCodeSuffix", test);
//			highLightEle(driver, valIssuanceCodeSuffix, "valIssuanceCodeSuffix", test);
//			highLightEle(driver, lblIssuanceCode, "lblIssuanceCode", test);
//			highLightEle(driver, valIssuanceCode, "valIssuanceCode", test);
//			click(valPrint3, "valPrint3");
//			TimeUtil.shortWait();
//			highLightEle(driver, lblIssuanceCodePrefix, "lblIssuanceCodePrefix", test);
//			highLightEle(driver, valIssuanceCodePrefix, "valIssuanceCodePrefix", test);
//			highLightEle(driver, lblIssuanceCodeSuffix, "lblIssuanceCodeSuffix", test);
//			highLightEle(driver, valIssuanceCodeSuffix, "valIssuanceCodeSuffix", test);
//			highLightEle(driver, lblIssuanceCode, "lblIssuanceCode", test);
//			highLightEle(driver, valIssuanceCode, "valIssuanceCode", test);
//			click(valPrint4, "valPrint4");
//			TimeUtil.shortWait();
//			highLightEle(driver, lblIssuanceCodePrefix, "lblIssuanceCodePrefix", test);
//			highLightEle(driver, valIssuanceCodePrefix, "valIssuanceCodePrefix", test);
//			highLightEle(driver, lblIssuanceCodeSuffix, "lblIssuanceCodeSuffix", test);
//			highLightEle(driver, valIssuanceCodeSuffix, "valIssuanceCodeSuffix", test);
//			highLightEle(driver, lblIssuanceCode, "lblIssuanceCode", test);
//			highLightEle(driver, valIssuanceCode, "valIssuanceCode", test);
//			highLightEle(driver, lblChngHistRequires, "lblChngHistRequires", test);
//			highLightEle(driver, rdoYesChngHistRequires, "rdoYesChngHistRequires", test);
//			highLightEle(driver, rdoNoChngHistRequires, "rdoNoChngHistRequires", test);
//			highLightEle(driver, lblCopyCountReq, "lblCopyCountReq", test);
//			highLightEle(driver, rdoYesRequireCopyCount, "rdoYesRequireCopyCount", test);
//			highLightEle(driver, rdoNoRequireCopyCount, "rdoNoRequireCopyCount", test);
//			highLightEle(driver, lblRequestForCopy, "lblRequestForCopy", test);
//			highLightEle(driver, rdoYesRequestForCopy, "rdoYesRequestForCopy", test);
//			highLightEle(driver, rdoNoRequestForCopy, "rdoNoRequestForCopy", test);
//			highLightEle(driver, lblDocuments, "lblDocuments", test);
//			highLightEle(driver, valDocuments, "valDocuments", test);
//			highLightEle(driver, btnAddDocuments, "btnAddDocuments", test);
//			click(btnAddDocuments, "btnAddDocuments");
//			highLightEle(driver, lblDocs_iq_documents, "lblDocs_iq_documents", test);
//			highLightEle(driver, btnRemove_Documents, "btnRemove_Documents", test);
//			highLightEle(driver, iconSearch, "iconSearch", test);
//			highLightEle(driver, btnDocuments_advanceSearch, "btnDocuments_advanceSearch", test);
//			highLightEle(driver, btn_Close_Documents_List, "btn_Close_Documents_List", test);
//			// highLightEle(driver, txtBoxDeptGlobalsearch);
//			click(btnRemove_Documents, "remove button");
//			highLightEle(driver, iconSearch, "iconSearch", test);
//			highLightEle(driver, btnDocuments_advanceSearch, "btnDocuments_advanceSearch", test);
//			highLightEle(driver, btn_Close_Documents_List, "btn_Close_Documents_List", test);
//			highLightEle(driver, iconSearch, "iconSearch", test);
//			click(iconSearch, "search icon");
//			highLightEle(driver, txtBoxDeptGlobalsearch, "txtBoxDeptGlobalsearch", test);
//			sendText(txtBoxDeptGlobalsearch, docUniqCode, "unique code QA-d");
//			TimeUtil.shortWait();
//			try {
		//
//				if (driver.findElement(By.xpath("//select[@id='DMSPrintRequest_PreDocument_selectDdl']")).isDisplayed()) {
//					highLightEle(driver, lblSearchBy_documents, "lblSearchBy_documents", test);
//					click(searchboxDD_Documents, "dropDown search By");
//				} else {
//					click(btnDocuments_advanceSearch, "addvanced search button");
//					highLightEle(driver, lblSearchBy_documents, "lblSearchBy_documents", test);
//					click(searchboxDD_Documents, "dropDown search By");
//				}
//			} catch (Exception e) {
		//
//			}
		//
//			highLightEle(driver, dd_UniqueCode, "dd_UniqueCode", test);
//			highLightEle(driver, dd_DocumentTitle, "dd_DocumentTitle", test);
//			click(dd_UniqueCode, "unique code drop down");
//			highLightEle(driver, lblFind, "lblFind", test);
//			highLightEle(driver, txtFind, "txtFind", test);
//			sendText(txtFind, docUniqCode, "unique code");
//			highLightEle(driver, lblRecordLimit, "lblRecordLimit", test);
//			highLightEle(driver, txtRcedLimit, "txtRcedLimit", test);
//			highLightEle(driver, btnApplyDocuments, "btnApplyDocuments", test);
//			click(btnApplyDocuments, "add button documents");
//			click(searchboxDD_Documents, "dropDown search By");
//			click(dd_DocumentTitle, "  document title drop down");
//			highLightEle(driver, lblFind, "lblFind", test);
//			highLightEle(driver, txtFind, "txtFind", test);
//			sendText(txtFind, docTitle, "document title");
//			highLightEle(driver, lblRecordLimit, "lblRecordLimit", test);
//			highLightEle(driver, txtRcedLimit, "txtRcedLimit", test);
//			highLightEle(driver, btnApplyDocuments, "btnApplyDocuments", test);
//			click(btnApplyDocuments, "add button documents");
//			highLightEle(driver, btnAdd, "btnAdd", test);
//			click(btnAdd, "Add button");
//			highLightEle(driver, btnRemove_Documents, "btnRemove_Documents", test);
//			highLightEle(driver, lblSelectditems, "lblSelectditems", test);
//			highLightEle(driver, lblClrAll, "lblClrAll", test);
//			highLightEle(driver, btnAdd2, "btnAdd2", test);
//			highLightEle(driver, btnCancelButton, "btnCancelButton", test);
//			click(btnAdd2, "select button");
//			highLightEle(driver, lblDepartments, "lblDepartments", test);
//			highLightEle(driver, lblDepartmentNames, "lblDepartmentNames", test);
//			highLightEle(driver, valDepartmentNames, "valDepartmentNames", test);
//			highLightEle(driver, lblDocments, "lblDocments", test);
//			highLightEle(driver, valDocments, "valDocments", test);
//			highLightEle(driver, lblPreview, "lblPreview", test);
//			highLightEle(driver, btnPreview, "btnPreview", test);
//			click(btnPreview, "preview button");
//			TimeUtil.mediumWait();
//			driver.switchTo().parentFrame();
//			driver.switchTo().frame(1);
//			TimeUtil.shortWait();
//			waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);
//			highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "hyperLinkMainDocPreviewApprovalAudit", test);
//			click(hyperLinkMainDocPreviewApprovalAudit, "hyperLinkMainDocPreviewApprovalAudit");
//			TimeUtil.shortWait();
//			scrollDownMethodUsingFor();
//			scrollUpMethodUsingFor();
//			TimeUtil.shortWait();
//			driver.switchTo().parentFrame();
//			TimeUtil.mediumWait();
//			jsClick(btnCloseCmpltAuditTrailsExternal, "btnCloseCmpltAuditTrailsExternal");
//			switchToDefaultContent(driver);
//			switchToBodyFrame(driver);
//			highLightEle(driver, lblChngHistRequires, "lblChngHistRequires", test);
//			highLightEle(driver, rdoYesChngHistRequires, "rdoYesChngHistRequires", test);
//			highLightEle(driver, rdoNoChngHistRequires, "rdoNoChngHistRequires", test);
//			click(rdoNoChngHistRequires, "rdoYesChngHistRequires");
//			highLightEle(driver, lblCopyCountReq, "lblCopyCountReq", test);
//			highLightEle(driver, rdoYesRequireCopyCount, "rdoYesRequireCopyCount", test);
//			highLightEle(driver, rdoNoRequireCopyCount, "rdoNoRequireCopyCount", test);
//			click(rdoYesRequireCopyCount, "rdoYesRequireCopyCount");
//			highLightEle(driver, lblRequestForCopy, "lblRequestForCopy", test);
//			highLightEle(driver, rdoYesRequestForCopy, "rdoYesRequestForCopy", test);
//			highLightEle(driver, rdoNoRequestForCopy, "rdoNoRequestForCopy", test);
//			click(rdoYesRequestForCopy, "rdoYesRequestForCopy");
//			highLightEle(driver, lblCopyTo, "lblCopyTo", test);
//			highLightEle(driver, btnAddCopyTo, "btnAddCopyTo", test);
//			click(btnAddCopyTo, "btnAddCopyTo");
//			highLightEle(driver, titleDeptList, "titleDeptList", test);
//			highLightEle(driver, iconSearchCopyToField, "iconSearchCopyToField", test);
//			highLightEle(driver, iconAdvancedSearchCopyToField, "iconAdvancedSearchCopyToField", test);
//			highLightEle(driver, btnCrossCopyToField, "btnCrossCopyToField", test);
//			click(iconSearchCopyToField, "search icon");
//			highLightEle(driver, txtBoxGlobalSrchCopyToField, "Textbox Global search", test);
//			// click(iconAdvancedSearchCopyToField, "iconAdvancedSearchCopyToField");
//			sendText(txtBoxGlobalSrchCopyToField, txtFindbox3, "txtBoxGlobalSrchCopyToField");
//			TimeUtil.shortWait();
//			try {
		//
//				if (driver
//						.findElement(
//								By.xpath("//div[@id='DMSPrintRequest_RepDom_filterpanel']/descendant::div[3]/../label"))
//						.isDisplayed()) {
//					highLightEle(driver, lblSearchByCopyToField, "lblSearchByCopyToField", test);
//					click(ddSearchByCopyToField, "dropDown search By");
//				} else {
//					click(iconAdvancedSearchCopyToField, "addvanced search button");
//					highLightEle(driver, lblSearchByCopyToField, "lblSearchByCopyToField", test);
//					click(ddSearchByCopyToField, "dropDown search By");
//				}
//			} catch (Exception e) {
		//
//			}
		//
//			highLightEle(driver, dd_UniqueCode, "dd_UniqueCode", test);
//			highLightEle(driver, ddDepartmentname, "ddDepartmentname", test);
//			click(dd_UniqueCode, "unique code drop down");
//			highLightEle(driver, lblFindCopyToField, "lblFindCopyToField", test);
//			highLightEle(driver, txtBoxCopyToField, "txtBoxCopyToField", test);
//			sendText(txtBoxCopyToField, txtFindbox3, "unique code");
//			highLightEle(driver, lblrecordLimitCopyToField, "lblrecordLimitCopyToField", test);
//			highLightEle(driver, txtBoxRecordLimitCopyToField, "txtBoxRecordLimitCopyToField", test);
//			highLightEle(driver, btnApplyCopyToField, "btnApplyCopyToField", test);
//			click(btnApplyCopyToField, "add button documents");
//			highLightEle(driver, lblSearchByCopyToField, "lblSearchByCopyToField", test);
//			click(ddSearchByCopyToField, "dropDown search By");
//			click(ddDepartmentname, "  document title drop down");
//			highLightEle(driver, lblFindCopyToField, "lblFindCopyToField", test);
//			highLightEle(driver, txtBoxCopyToField, "txtBoxCopyToField", test);
//			sendText(txtBoxCopyToField, txtFindbox4, "document title");
//			highLightEle(driver, lblrecordLimitCopyToField, "lblrecordLimitCopyToField", test);
//			highLightEle(driver, txtBoxRecordLimitCopyToField, "txtBoxRecordLimitCopyToField", test);
//			highLightEle(driver, btnApplyCopyToField, "btnApplyCopyToField", test);
//			click(btnApplyCopyToField, "add button documents");
//			waitForElementVisibile(btnAddCopyToField1);
//			highLightEle(driver, btnAddCopyToField1, "btnAddCopyToField1", test);
//			click(btnAddCopyToField1, "Add button Distribution Department");
//			highLightEle(driver, btnRemoveCopyToField, "btnRemoveCopyToField", test);
//			highLightEle(driver, lblSelectedItemsCopyToField, "lblSelectedItemsCopyToField", test);
//			highLightEle(driver, lblClrAllCopyToField, "lblClrAllCopyToField", test);
//			highLightEle(driver, txtMessageCopyToField, "txtMessageCopyToField", test);
//			highLightEle(driver, btnCancelCopyToField, "btnCancelCopyToField", test);
//			highLightEle(driver, btnAddCopyToField2, "btnAddCopyToField2", test);
//			click(btnAddCopyToField2, "select button");
//			js.executeScript("arguments[0].scrollIntoView();", lblNoOfCopies);
//			highLightEle(driver, lblNoOfCopies, "lblNoOfCopies", test);
//			highLightEle(driver, valNoOfCopies, "valNoOfCopies", test);
//			highLightEle(driver, lblPrintRange, "lblPrintRange", test);
//			highLightEle(driver, rdoAllPrintRange, "rdoAllPrintRange", test);
//			TimeUtil.shortWait();
//			highLightEle(driver, rdoPagesPrintRange, "rdoPagesPrintRange", test);
//			TimeUtil.shortWait();
//			waitForElementVisibile(rdoPagesPrintRange);
//			click(rdoPagesPrintRange, "rdopagesPrintRange");
//			highLightEle(driver, lblPage, "lblPage", test);
//			highLightEle(driver, txtBoxPages, "", test);
//			highLightEle(driver, txtMesageAtPrintRange, "", test);
//			sendText(txtBoxPages, txtboxPages, "textboxpages");
//			highLightEle(driver, lblPrintRequestValidUpto, "lblPrintRequestValidUpto", test);
//			highLightEle(driver, valCalender, "valCalender", test);
//			highLightEle(driver, btnCalender, "btnCalender", test);
//			highLightEle(driver, lblPrintReason, "lblPrintReason", test);
//			highLightEle(driver, txtBoxPrintReason, "txtBoxPrintReason", test);
//			sendText(txtBoxPrintReason, printReason, "print reason");
//			highLightEle(driver, btnSubmit1, "btnSubmit1", test);
//			click(btnSubmit1, "btnSubmit1");
//			TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1"));
//			TimeUtil.mediumWait();
//			verifyeSignUniqueCode(confirmationHeadingApproval, confirmationTextApproval, btnDonePopUpApproval);
//			switchToDefaultContent(driver);
//			switchToBodyFrame(driver);
		//// --------------------------------Second-------------------------------------------
//			click(selectingAssociate, "selectingAssociate");
//			highLightEle(driver, lblMainHeading, lblMainHeading.getText(), test);
//			highLightEle(driver, lbluniqCodePrint, "label unique code", test);
//			highLightEle(driver, valuniqCodePrint, "value unique code", test);
//			highLightEle(driver, lblDocUniqCodePrint, "label document unique code", test);
//			highLightEle(driver, valDocUniqCodePrint, "value document unique code", test);
//			highLightEle(driver, lblDocTitlePrint, "label document title", test);
//			highLightEle(driver, valDocTitlePrint, "value document title", test);
//			highLightEle(driver, lblPrintRequestWorkFlow, "label print request work flow", test);
//			highLightEle(driver, valPrintRequestWorkFlow, "value print request work flow", test);
//			click(valPrintRequestWorkFlow, "value PrintRequestWorkFlow");
//			highLightEle(driver, lblworkFlowDetails, "label work flow details", test);
//			highLightEle(driver, btncrossWorkFlowDetails, "cross button ", test);
//			highLightEle(driver, lblNoOfReviews, "label no of reviews", test);
//			highLightEle(driver, valNoOfReviews, "value no of reviews", test);
//			highLightEle(driver, lblNoOfApprovals, "label no of approvals", test);
//			highLightEle(driver, valNoOfApprovals, "value no of approvals", test);
//			highLightEle(driver, lblApproverGroupList, " Approvers Group List", test);
//			highLightEle(driver, lblUserGroupCode, "User Group Code", test);
//			highLightEle(driver, workFlowDetlblUserName, "User Name", test);
//			highLightEle(driver, workFlowDetlblRole, "Role", test);
//			highLightEle(driver, workFlowDetname1, "User Name1", test);
//			highLightEle(driver, workFlowDetname2, "User Name2", test);
//			highLightEle(driver, workFlowDetname3, "User Name3", test);
//			highLightEle(driver, workFlowDetname4, "User Name4", test);
//			highLightEle(driver, workFlowDetname5, "User Name5", test);
//			highLightEle(driver, workFlowDetname6, "User Name6", test);
//			highLightEle(driver, btnCancelWorkFlowDet, "WorkFlow Department Close Button", test);
//			click(btncrossWorkFlowDetails, "cross button work flow detail");
//			highLightEle(driver, lblPrint, "Print Type", test);
//			highLightEle(driver, valPrint1, "Controlled Copy", test);
//			click(valPrint1, "Controlled Copy");
//			highLightEle(driver, lblChngHistRequires, "Change History Required", test);
//			highLightEle(driver, rdoYesChngHistRequires, "radio button yes", test);
//			highLightEle(driver, rdoNoChngHistRequires, "radio button no", test);
//			highLightEle(driver, lblCopyCountReq, "Required Copy Count", test);
//			highLightEle(driver, rdoYesRequireCopyCount, "radio button yes", test);
//			highLightEle(driver, rdoNoRequireCopyCount, "radio button no", test);
//			highLightEle(driver, lblRequestForCopy, "Request For Copy To", test);
//			highLightEle(driver, rdoYesRequestForCopy, "radio button yes", test);
//			highLightEle(driver, rdoNoRequestForCopy, "radio button no", test);
//			highLightEle(driver, lblDocuments, "label documents", test);
//			highLightEle(driver, valDocuments, "value documents", test);
//			highLightEle(driver, btnAddDocuments, "Add button", test);
//			click(btnAddDocuments, "Add button");
//			highLightEle(driver, lblDocs_iq_documents, "pageTitle:- docs-iq Documents", test);
//			highLightEle(driver, btnRemove_Documents, "documents remove button", test);
//			highLightEle(driver, iconSearch, "documents search button", test);
//			highLightEle(driver, btnDocuments_advanceSearch, "documents Advanced Search icon", test);
//			highLightEle(driver, btn_Close_Documents_List, "documents close button", test);
//			click(btnRemove_Documents, "remove button");
//			highLightEle(driver, iconSearch, "documents search button", test);
//			click(iconSearch, "documents search button");
//			highLightEle(driver, txtBoxDeptGlobalsearch, "Global search text box", test);
//			click(btnDocuments_advanceSearch, "documents advanced searcgh button");
//			sendText(txtBoxDeptGlobalsearch, txtFindbox6, "Global search text box");
//			TimeUtil.shortWait();
//			try {
		//
//				if (driver
//						.findElement(By
//								.xpath("//div[@id='DMSPrintRequest_PreDocument_filterpanel']/descendant::div[3]/../label"))
//						.isDisplayed()) {
//					highLightEle(driver, lblSearchBy_documents, "search by label documents", test);
//					click(searchboxDD_Documents, "dropDown search By");
//				} else {
//					click(btnDocuments_advanceSearch, "Advanced Search icon");
//					highLightEle(driver, lblSearchBy_documents, "search by label documents", test);
//					click(searchboxDD_Documents, "dropDown search By");
//				}
//			} catch (Exception e) {
		//
//			}
		//
//			highLightEle(driver, dd_UniqueCode, "Dropdown Unique Code", test);
//			highLightEle(driver, dd_DocumentTitle, "Dropdown DocumentTitle", test);
//			click(dd_UniqueCode, "unique code drop down");
//			highLightEle(driver, lblFind, "Label find", test);
//			highLightEle(driver, txtFind, "Find textBox", test);
//			sendText(txtFind, txtFindbox5, "unique code");
//			highLightEle(driver, lblRecordLimit, "Label Records Limit", test);
//			highLightEle(driver, txtRcedLimit, "text box Records Limit", test);
//			highLightEle(driver, btnApplyDocuments, "Apply button", test);
//			click(btnApplyDocuments, "apply button documents");
//			highLightEle(driver, lblSearchBy_documents, "search by label documents", test);
//			click(searchboxDD_Documents, "dropDown search By");
//			click(dd_DocumentTitle, "  document title drop down");
//			highLightEle(driver, lblFind, "Label find", test);
//			highLightEle(driver, txtFind, "Find textBox", test);
//			sendText(txtFind, txtFindbox6, "Document title");
//			highLightEle(driver, lblRecordLimit, "Label Records Limit", test);
//			highLightEle(driver, txtRcedLimit, "text box Records Limit", test);
//			highLightEle(driver, btnApplyDocuments, "Apply button", test);
//			click(btnApplyDocuments, "apply button documents");
//			highLightEle(driver, btnAdd, "Add button", test);
//			click(btnAdd, "Add button");
//			highLightEle(driver, btnRemove_Documents, "Remove button", test);
//			highLightEle(driver, lblSelectditems, "Label selected items", test);
//			highLightEle(driver, lblClrAll, "Label clear all", test);
//			highLightEle(driver, btnAdd2, "select button", test);
//			highLightEle(driver, btnCancelButton, "cancel button", test);
//			click(btnAdd2, "select button");
//			highLightEle(driver, lblDepartments, "label departments", test);
//			highLightEle(driver, lblDepartmentNames, "Label department names", test);
//			highLightEle(driver, valDepartmentNames, "Value department names", test);
//			highLightEle(driver, lblDocments, "Label documents", test);
//			highLightEle(driver, valDocments, "Value documents", test);
//			highLightEle(driver, lblPreview, "Label preview", test);
//			highLightEle(driver, btnPreview, "Preview button", test);
//			click(btnPreview, "preview button");
//			TimeUtil.mediumWait();
//			driver.switchTo().parentFrame();
//			driver.switchTo().frame(1);
//			TimeUtil.shortWait();
//			waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);
//			highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyper link for main document preview", test);
//			click(hyperLinkMainDocPreviewApprovalAudit, "Hyper link for main document preview");
//			TimeUtil.shortWait();
//			scrollDownMethodUsingFor();
//			scrollUpMethodUsingFor();
//			TimeUtil.shortWait();
//			driver.switchTo().parentFrame();
//			TimeUtil.mediumWait();
//			jsClick(btnCloseCmpltAuditTrailsExternal, "Preview close button");
//			switchToDefaultContent(driver);
//			switchToBodyFrame(driver);
//			highLightEle(driver, lblChngHistRequires, "Change History Required", test);
//			highLightEle(driver, rdoYesChngHistRequires, "radio button yes", test);
//			highLightEle(driver, rdoNoChngHistRequires, "radio button no", test);
//			click(rdoNoChngHistRequires, "radio button no");
//			highLightEle(driver, lblCopyCountReq, "Required Copy Count", test);
//			highLightEle(driver, rdoYesRequireCopyCount, "radio button yes", test);
//			highLightEle(driver, rdoNoRequireCopyCount, "radio button no", test);
//			click(rdoYesRequireCopyCount, "radio button no");
//			highLightEle(driver, lblRequestForCopy, "Request For Copy To", test);
//			highLightEle(driver, rdoYesRequestForCopy, "radio button yes", test);
//			highLightEle(driver, rdoNoRequestForCopy, "radio button no", test);
//			click(rdoYesRequestForCopy, "radio button yes");
//			highLightEle(driver, lblCopyTo, "Label copy to", test);
//			highLightEle(driver, btnAddCopyTo, "Add button", test);
//			click(btnAddCopyTo, "Add button");
//			highLightEle(driver, titleDeptList, "PageTitle :-Department List", test);
//			highLightEle(driver, iconSearchCopyToField, "Search button ", test);
//			highLightEle(driver, iconAdvancedSearchCopyToField, "Advanced Search icon", test);
//			highLightEle(driver, btnCrossCopyToField, "Cross button", test);
//			click(iconSearchCopyToField, "search icon");
//			highLightEle(driver, txtBoxGlobalSrchCopyToField, "Global search text box", test);
//			sendText(txtBoxGlobalSrchCopyToField, txtFindbox4, "unique code QA-d");
//			TimeUtil.shortWait();
//			try {
		//
//				if (driver
//						.findElement(
//								By.xpath("//div[@id='DMSPrintRequest_RepDom_filterpanel']/descendant::div[3]/../label"))
//						.isDisplayed()) {
//					highLightEle(driver, lblSearchByCopyToField, "label dearch by", test);
//					click(ddSearchByCopyToField, "dropDown search By");
//				} else {
//					click(iconAdvancedSearchCopyToField, "addvanced search button");
//					highLightEle(driver, lblSearchByCopyToField, "Label dearch  by", test);
//					click(ddSearchByCopyToField, "dropDown search By");
//				}
//			} catch (Exception e) {
		//
//			}
		//
//			highLightEle(driver, dd_UniqueCode, "Dropdown unique code", test);
//			highLightEle(driver, ddDepartmentname, "Dropdown department name", test);
//			click(dd_UniqueCode, "unique code drop down");
//			highLightEle(driver, lblFindCopyToField, "Label find", test);
//			highLightEle(driver, txtBoxCopyToField, "Text box find", test);
//			sendText(txtBoxCopyToField, txtFindbox3, "unique code");
//			highLightEle(driver, lblrecordLimitCopyToField, "label record limit", test);
//			highLightEle(driver, txtBoxRecordLimitCopyToField, "text box record limit", test);
//			highLightEle(driver, btnApplyCopyToField, "Apply button", test);
//			click(btnApplyCopyToField, "Apply button documents");
//			highLightEle(driver, lblSearchByCopyToField, "label search by", test);
//			click(ddSearchByCopyToField, "dropDown search By");
//			click(ddDepartmentname, "  document title drop down");
//			highLightEle(driver, lblFindCopyToField, "Label find", test);
//			highLightEle(driver, txtBoxCopyToField, "Text box find", test);
//			sendText(txtBoxCopyToField, txtFindbox4, "document title");
//			highLightEle(driver, lblrecordLimitCopyToField, "Label record limit", test);
//			highLightEle(driver, txtBoxRecordLimitCopyToField, "Text box record limit", test);
//			TimeUtil.shortWait();
//			waitForElementVisibile(btnApplyCopyToField);
//			highLightEle(driver, btnApplyCopyToField, "Apply button", test);
//			click(btnApplyCopyToField, "add button documents");
//			TimeUtil.shortWait();
//			waitForElementVisibile(btnAddCopyToField1);
//			highLightEle(driver, btnAddCopyToField1, "Add button", test);
//			click(btnAddCopyToField1, "Add button Distribution Department");
//			highLightEle(driver, btnRemoveCopyToField, "Remove button", test);
//			highLightEle(driver, lblSelectedItemsCopyToField, "Label selected items", test);
//			highLightEle(driver, lblClrAllCopyToField, "Label clear all", test);
//			highLightEle(driver, txtMessageCopyToField, "Selected item", test);
//			highLightEle(driver, btnCancelCopyToField, "Cancel button", test);
//			highLightEle(driver, btnAddCopyToField2, "Add button", test);
//			click(btnAddCopyToField2, "select button");
//			js.executeScript("arguments[0].scrollIntoView();", lblNoOfCopies);
//			highLightEle(driver, lblNoOfCopies, "Label No of copies", test);
//			highLightEle(driver, valNoOfCopies, "Value no of copies", test);
//			highLightEle(driver, lblPrintRange, "Label print range", test);
//			highLightEle(driver, rdoAllPrintRange, "Radio button for All", test);
//			TimeUtil.shortWait();
//			highLightEle(driver, rdoPagesPrintRange, "Radio button for pages", test);
//			TimeUtil.shortWait();
//			waitForElementVisibile(rdoPagesPrintRange);
//			click(rdoPagesPrintRange, "Radio button for pages");
//			highLightEle(driver, lblPage, "Label pages", test);
//			highLightEle(driver, txtBoxPages, "Text box for pages", test);
//			highLightEle(driver, txtMesageAtPrintRange, "Enter Page Numbers or Page Ranges like 1,3,5-10", test);
//			sendText(txtBoxPages, txtboxPages, "textboxpages");
//			highLightEle(driver, lblPrintRequestValidUpto, "Print request valid upto", test);
//			highLightEle(driver, valCalender, "Calender button", test);
//			highLightEle(driver, lblPrintReason, "Label print reason", test);
//			highLightEle(driver, txtBoxPrintReason, "Text box print reason", test);
//			sendText(txtBoxPrintReason, printReason, "print reason");
//			highLightEle(driver, btnSubmit1, "submit button", test);
//			click(btnSubmit1, "submit button");
//			TimeUtil.mediumWait();
//			esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1"));
//			TimeUtil.mediumWait();
//			verifyeSignUniqueCode(confirmationHeadingApproval, confirmationTextApproval, btnDonePopUpApproval);
//			switchToDefaultContent(driver);
//			switchToBodyFrame(driver);
		// ------------------------------------Third----------------------------------------------------------------------
//			click("selecting third document");

//			highLightEle(driver, lbluniqCodePrint, "Document Unique Code Label", test);
//			highLightEle(driver, valuniqCodePrint, valuniqCodePrint.getText(), test);
		highLightEle(driver, lblDocUniqCodePrint, "Uniquecode Label", test);
		highLightEle(driver, valDocUniqCodePrint, valDocUniqCodePrint.getText(), test);
		highLightEle(driver, valDocUniqCodePrint2, valDocUniqCodePrint.getText(), test);
		highLightEle(driver, valDocUniqCodePrint3, valDocUniqCodePrint.getText(), test);
		highLightEle(driver, lblDescriptionPrint, "Description Label", test);
		highLightEle(driver, valdescriptionPrint, valdescriptionPrint.getText(), test);
		highLightEle(driver, valDescriptionPrint2, valDescriptionPrint2.getText(), test);
		highLightEle(driver, valDescriptionPrint3, valDescriptionPrint3.getText(), test);
		highLightEle(driver, lbleffectivefrom, "Effective From Label", test);
		highLightEle(driver, vallbleffectivefrom1, vallbleffectivefrom1.getText(), test);
		highLightEle(driver, vallbleffectivefrom2, vallbleffectivefrom2.getText(), test);
		highLightEle(driver, vallbleffectivefrom3, vallbleffectivefrom3.getText(), test);
		highLightEle(driver, lblreviewbefore, "Effective From Label", test);
		highLightEle(driver, valreviewbefore1, valreviewbefore1.getText(), test);
		highLightEle(driver, valreviewbefore2, valreviewbefore2.getText(), test);
		highLightEle(driver, valreviewbefore3, valreviewbefore3.getText(), test);
		highLightEle(driver, lblvalidupto, "Effective From Label", test);
		highLightEle(driver, valvalidupto1, valvalidupto1.getText(), test);
		highLightEle(driver, valvalidupto2, valvalidupto2.getText(), test);
		highLightEle(driver, valvalidupto3, valvalidupto3.getText(), test);
		highLightEle(driver, valDocUniqCodePrint3, valDocUniqCodePrint.getText(), test);
		click2(valDocUniqCodePrint3, "Click on Document Unique Code of 'All Documents'.",

				"<div></b>*</b> Document Unique Code of 'All Documents' should be clicked.</div>"
						+ "<div></b>*</b> Screen should redirect to Print Request Registration Initiation screen.</div>",

				"Document Unique Code of 'All Documents'.</div>"
						+ "<div></b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
				"Document Unique Code of 'All Documents'");
		highLightEle(driver, lblMainHeading2, "page title", test);
		highLightEle(driver, lbluniqCodePrint2, "Label unique code", test);
		highLightEle(driver, valuniqCodePrint2, "Value unique code", test);
		highLightEle(driver, lblDocUniqCodePrint2, "Label document unique code", test);
		highLightEle(driver, valDocUniqCodePrintreg, "Value document unique code", test);
		highLightEle(driver, lblDocTitlePrint, "Label document title", test);
		highLightEle(driver, valDocTitlePrint, "Value document title", test);
		highLightEle(driver, lblPrintRequestWorkFlow, "Label print request Work Flow", test);
		highLightEle(driver, valPrintRequestWorkFlow, "value print request work flow", test);
		click2(valPrintRequestWorkFlow, "Click on Print Request Work Flow hyperlink.",

				"<div></b>*</b> Print Request Work Flow hyperlink should be clicked.</div>"
						+ "<div></b>*</b> Workflow Details window should be displayed.</div>",
				"Print Request Work Flow hyperlink." + "<div></b>*</b> Workflow Details window is displayed.</div>",
				"Print Request Work Flow hyperlink");
		highLightEle(driver, lblworkFlowDetails, "label work flow detailsss", test);
		highLightEle(driver, btncrossWorkFlowDetails, "cross button", test);
		highLightEle(driver, lblNoOfReviews, "Label no of reviews", test);
		highLightEle(driver, valNoOfReviews, "Value no of reviews", test);
		highLightEle(driver, lblNoOfApprovals, "Label no of approvals", test);
		highLightEle(driver, valNoOfApprovals, "Value no of approvals", test);
		highLightEle(driver, lblApproverGroupList, " Approvers Group List", test);
		highLightEle(driver, lblUserGroupCode, "User Group Code", test);
		highLightEle(driver, workFlowDetlblUserName, "User Name", test);
		highLightEle(driver, workFlowDetlblRole, "Role", test);
		highLightEle(driver, workFlowDetname1, "User Name1", test);
		highLightEle(driver, workFlowDetname2, "User Name2", test);
//			highLightEle(driver, workFlowDetname3, "User Name3", test);
//			highLightEle(driver, workFlowDetname4, "User Name4", test);
//			highLightEle(driver, workFlowDetname5, "User Name5", test);
//			highLightEle(driver, workFlowDetname6, "User Name6", test);
		highLightEle(driver, btnCancelWorkFlowDet, "WorkFlow Department Close Button", test);
		click2(btncrossWorkFlowDetails, "Click on close icon.",
				"<div><b>*</b> Close icon should be clicked.</div>"
						+ "<div></b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
				"Close icon." + "<div></b>*</b> Print Request Registration Initiation screen is displayed.",
				"Close icon");

		click4(maindocument_printtype, "<div><b>*</b> Print Type options should be displayed.</div>",
				"<div><b>*</b> Print Type options are displayed.</div>", "Main Document Print Type dropdown");

		sendKeys(maindocument_printtypetextbox, "Enter valid Print Type into Print Type textbox.",
				testData.get("printType"), "Enter Print Type should be displayed in a Print Type textbox.",
				"Print Type", "Print Type textbox");

		click4(PrintType, "<div><b>*</b> Print Type should be selected.</div>",
				"<div><b>*</b> Print Type is selected.</div>", "Print Type option");

		click4(ass_printtype, "<div><b>*</b> Print Type options should be displayed.</div>",
				"<div><b>*</b> Print Type options are displayed.</div>", "Associate Document Print Type dropdown");

		sendKeys(ass_printtypetextbox, "Enter valid Print Type into Print Type textbox.", testData.get("printType"),
				"Enter Print Type should be displayed in a Print Type textbox.", "Print Type", "Print Type textbox");

		click4(ass_selectprinttype, "<div><b>*</b> Print Type should be selected.</div>",
				"<div><b>*</b> Print Type is selected.</div>", "Print Type option");

//		highLightEle(driver, lblPrint, "Label Print", test);
//		highLightEle(driver, valPrint1, "Controlled Copy", test);
////			highLightEle(driver, valPrint2, "Un Controlled Copy", test);
////			highLightEle(driver, valPrint3, "Training Copy", test);
////			highLightEle(driver, valPrint4, "Display Copy", test);
////			highLightEle(driver, valPrint5, valPrint5.getText(), test);
////			highLightEle(driver, valPrint6, valPrint6.getText(), test);
//		click2(valPrint1, "Click on Controlled Copy radio button.",
//				"<div></b>*</b> Controlled Copy radio button should be clicked.</div>"
//						+ "<div></b>*</b> Controlled Copy radio button should be selected.</div>",
//				"Controlled Copy radio button.</div><div><b>*</b> Controlled Copy radio button is selected.</div>",
//				"Controlled Copy radio button");

		TimeUtil.shortWait();
		highLightEle(driver, lblusergroup, "User Group Label", test);
		highLightEle(driver, usergroupaddbtn, "Add Item button for User Group", test);
		click2(usergroupaddbtn, "Click on Add Item button for User Group.",
				"<div><b>*</b> Add Item button for User Group should be clicked.</div><div><b>*</b> User Group List window should be displayed.</div>",
				"Add Item button for User Group.</div><div><b>*</b> User Group List window is displayed.</div>",
				"Add Item button for User Group");
		highLightEle(driver, usergrouplistlbl, "User Group List Label", test);

//			click2(btnClientSearch, "Click on 'Search This Page' icon.",
//					"<div></b>*</b> Search This Page icon should be clicked.</div>"
//							+ "<div></b>*</b> ‘Search This Page’ search textbox should be displayed.</div>",
//					"'Search This Page' icon.</div>"
//							+ "<div></b>*</b> ‘Search This Page’ search textbox is displayed.</div>",
//					"Search This Page icon");
//			sendKeys(txtBxSearchThisPage, "Enter valid UserGroup into the ‘Search This Page’ textbox.", usergroup2,
//					"Entered UserGroup should be displayed in the ‘Search This Page’ textbox.", "UserGroup ",
//					"UserGroup");

		highLightEle(driver, lblsearchby1, "Search By Label", test);
		highLightEle(driver, searchbytxtbox, "Search By Dropdown Textbox", test);
		highLightEle(driver, lblfind1, "Find Label", test);
		highLightEle(driver, findtxtbox, "Find Like Textbox", test);
		highLightEle(driver, lblrcrd1, "Records Limit Label", test);
		highLightEle(driver, rcrdtxtbox, "Records Limit Textbox", test);
		highLightEle(driver, btnapply, "Apply button", test);
		highLightEle(driver, lblsearchby1, "Search By Label", test);
		highLightEle(driver, searchbytxtbox, "Search By Dropdown Textbox", test);
		click2(searchbytxtbox, "Click on Serach By Dropdown",
				"<div><b>*</b> Search by Dropdown should be clicked.</div><div><b>*</b> Options to select 'Unique Code' and 'Name' should be displayed.</div>",
				"Search by Dropdown,</div><div><b>*</b> Options to select 'Unique Code' and 'Name' is displayed.</div>",
				"Search by Dropdown");
		highLightEle(driver, dducode, "Search By Dropdown Uniquecode", test);
		highLightEle(driver, ddname1, "Search By Dropdown Name", test);
		highLightEle(driver, dducode, "Search By Dropdown Uniquecode", test);
		click2(dducode, "Click on Unique Code option.", "<div><b>*</b> Unique Code option should be clicked.</div>",
				"Unique Code option.", "Unique Code Option");
		highLightEle(driver, lblfind1, "Find Label", test);
		highLightEle(driver, findtxtbox, "Find Like Textbox", test);
		sendKeys(findtxtbox, "Enter valid Unique Code into Find textbox.", testData.get("usergroup2"),
				"Unique Code should be entered and displayed in the Find textbox.", "Unique Code", "Unique Code");
		highLightEle(driver, btnapply, "Apply button", test);
		click2(btnapply, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div><div><b>*</b> Records should be displayed based on the seacrh criteria.</div>",
				"Apply button.</div><div><b>*</b> Records are displayed based on the seacrh criteria.</div>",
				"Apply button");
		highLightEle(driver, usergrpval, usergrpval.getText(), test);
		click2(radiobtn, "Click on Radio btton.",
				"<div><b>*</b> Radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Radio button.<div><div><b>*</b> Add button is enabled.</div>", "Radio button");
		// click(btnApplyDocuments, "add button documents");
		highLightEle(driver, btnAdd, "btnAdd", test);
		click2(btnAdd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Print Request Registration Initiation screen should be displyed.</div>",
				"Add button.</div><div><b>*</b> Print Request Registration Initiation screen is displyed.</div>",
				"Add button");
		highLightEle(driver, usergrpval1, usergrpval1.getText(), test);
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView();", rdoYesChngHistRequires);

//			highLightEle(driver, lblIssuanceCodePrefix, "Label issuance code prefix", test);
//			highLightEle(driver, valIssuanceCodePrefix, "Value issuance code prefix", test);
//			highLightEle(driver, lblIssuanceCodeSuffix, "Label issuance code suffix", test);
//			highLightEle(driver, lblIssuanceCode, "Label issuance code", test);
//			highLightEle(driver, valIssuanceCode, "Value issuance code", test);
//			click2(valPrint2, "Click on Un Controlled Copy radio button.",
//					"<div></b>*</b> Un Controlled copy radio button should be clicked.</div>"+
//			"<div></b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables should be displayed if configured."
//					, "Un Controlled copy radio button."
//			+"<div></b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables are displayed", "Un Controlled copy radio button");
//			highLightEle(driver, lblIssuanceCodePrefix, "Label issuance code prefix", test);
//			highLightEle(driver, valIssuanceCodePrefix, "Value issuance code prefix", test);
//			highLightEle(driver, lblIssuanceCodeSuffix, "Label issuance code suffix", test);
//			highLightEle(driver, valIssuanceCodeSuffix, "value issuance code suffix", test);
//			highLightEle(driver, lblIssuanceCode, "Label issuance code", test);
//			highLightEle(driver, valIssuanceCode, "Value issuance code", test);
//			click2(valPrint3, "Click on Training copy radio button.",
//					"<div></b>*</b> Training copy radio button should be clicked.</div>"+
//			"<div></b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables should be displayed if configured."
//					, "Training copy radio button."
//			+"<div></b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables are displayed", "Training copy radio button");
//			highLightEle(driver, lblIssuanceCodePrefix, "Label issuance code prefix", test);
//			highLightEle(driver, valIssuanceCodePrefix, "Value issuance code prefix", test);
//			highLightEle(driver, lblIssuanceCodeSuffix, "Label issuance code suffix", test);
//			highLightEle(driver, valIssuanceCodeSuffix, "value issuance code suffix", test);
//			highLightEle(driver, lblIssuanceCode, "Label issuance code", test);
//			highLightEle(driver, valIssuanceCode, "Value issuance code", test);
//			click2(valPrint4, "Click on Display copy radio button.",
//					"<div></b>*</b> Display copy radio button should be clicked.</div>"+
//			"<div></b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables should be displayed if configured."
//					, "Display copy radio button."
//			+"<div></b>*</b> Issuance Code Prefix, Issuance Code Suffix, and Issuance Code lables are displayed", "Display copy radio button");
//			highLightEle(driver, lblIssuanceCodePrefix, "Label issuance code prefix", test);
//			highLightEle(driver, valIssuanceCodePrefix, "Value issuance code prefix", test);
//			highLightEle(driver, lblIssuanceCodeSuffix, "Label issuance code suffix", test);
//			highLightEle(driver, valIssuanceCodeSuffix, "value issuance code suffix", test);
//			highLightEle(driver, lblIssuanceCode, "Label issuance code", test);
//			highLightEle(driver, valIssuanceCode, "Value issuance code", test);
		highLightEle(driver, lblChngHistRequires, "Change History Required", test);
		highLightEle(driver, rdoYesChngHistRequires, "radio button yes", test);
		highLightEle(driver, rdoNoChngHistRequires, "radio button no", test);
		// click2(rdoYesChngHistRequires, "Click on radio button 'Yes'.", txtFindbox6,
		// txtFindbox6, txtFindbox6);

		highLightEle(driver, lblCopyCountReq, "Required Copy Count", test);
		// highLightEle(driver, rdoYesRequireCopyCount, "radio button yes", test);
		highLightEle(driver, rdoNoRequireCopyCount, "radio button no", test);
		highLightEle(driver, lblRequestForCopy, "Request For Copy To", test);
		highLightEle(driver, rdoYesRequestForCopy, "radio button yes", test);
		highLightEle(driver, rdoNoRequestForCopy, "radio button no", test);
		highLightEle(driver, lblDocuments, "label documents", test);
		highLightEle(driver, valDocuments, "value documents", test);
		highLightEle(driver, lblDepartments, "Label departments", test);
		highLightEle(driver, lblDepartmentNames, "Label department names", test);
		highLightEle(driver, valDepartmentNames, valDepartmentNames.getText(), test);
		highLightEle(driver, lblDocments, "Label documents  ", test);
		highLightEle(driver, valDocments, valDocments.getText(), test);
		highLightEle(driver, lblPreview, "Label preview", test);
		highLightEle(driver, btnPreview, "preview button", test);
		click2(btnPreview, "Click on Preview button.",
				"<div></b>*</b> Preview button should be clicked.</div>"
						+ "<div></b>*</b> Document preview should be displayed.</div>",
				"Preview button." + "<div></b>*</b> Document preview is displayed.", "Preview button");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();

		waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);
		highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyper link for document preview", test);
		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperlink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
//			
//			highLightEle(driver, hyperLinkChangeHistoryPreviewApprovalAudit, "Hyper link for change history preview", test);
//			click(hyperLinkChangeHistoryPreviewApprovalAudit, "Hyper link for change history preview");
//			TimeUtil.shortWait();
//			scrollDownMethodUsingFor();
//			scrollUpMethodUsingFor();
//			TimeUtil.shortWait();

		highLightEle(driver, hyperLinkAssociatePreviewApprovalAudit, "Hyper link for associate preview", test);
		click2(hyperLinkAssociatePreviewApprovalAudit, "Click on Associate Document hyperlink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document preview should be displayed.</div>",
				"Associate Document hyperlink.</div><div><b>*</b> Associate Document preview is displayed.</div>",
				"Associate Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();

//			highLightEle(driver, hyperLinkChangeHistoryPreviewApprovalAuditAssociate,
//					"Hyper link for change history preview", test);
//			click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate, "Hyper link for change history preview");
//			TimeUtil.shortWait();
//			scrollDownMethodUsingFor();
//			scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseCmpltAuditTrailsExternal, "Click on Preview close(X)icon.",
				"<div><b>*</b> Preview(X)icon should be clicked.</div><div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
				"Preview close(X) icon.</div><div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
				"Preview close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		js.executeScript("arguments[0].scrollIntoView();", lblNoOfCopies);
		highLightEle(driver, lblNoOfCopies, "lblNoOfCopies", test);
		highLightEle(driver, valNoOfCopies, "valNoOfCopies", test);
		highLightEle(driver, lblPrintRange, "lblPrintRange", test);
		highLightEle(driver, rdoAllPrintRange, "rdoAllPrintRange", test);
		TimeUtil.shortWait();
		highLightEle(driver, lblPagesPrintRange, "rdoPagesPrintRange", test);
		highLightEle(driver, rdoPagesPrintRange, "Pages ", test);
		TimeUtil.shortWait();
//			waitForElementVisibile(rdoPagesPrintRange);
//			click(rdoPagesPrintRange, "rdopagesPrintRange");
		highLightEle(driver, lblall, "All Label", test);
//			click(rdoAllPrintRange, "rdopagesPrintRange");
		highLightEle(driver, lblPrintRequestValidUpto, "lblPrintRequestValidUpto", test);
		highLightEle(driver, valCalender, "valCalender", test);
		highLightEle(driver, btnCalender, "btnCalender", test);
		highLightEle(driver, lblPrintReason, "lblPrintReason", test);
		highLightEle(driver, txtBoxPrintReason, "txtBoxPrintReason", test);
		sendKeys(txtBoxPrintReason, "Enter valid Print Reason into Print Reason textbox.", testData.get("printReason"),
				"Print Reason should be eneterd and displayed into textbox.", "Print Reason textbox.",
				"Print Reason textbox");
		highLightEle(driver, btnSubmit1, "Button submit", test);
		click2(btnSubmit1, "Click on submit button.",
				"<div></b>*</b> Submit button should be clicked.</div>"
						+ "<div></b>*</b> Esign pop-up should be displayed if configured.</div>",
				"Submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		highLightEle(driver, Esign, "e-sign Textbox", test);
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Initiatorpwd1_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Print Request Registration Initiated along with Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Print Request Registration Initiated along with Unique Code and Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();

		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));
		TimeUtil.shortWait();

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);

		Confirmationmsg2(labelconfirmation, Confirmationtext);

		highLightEle(driver, buttonDonePopUpRevision, "Done button", test);

		click2(buttonDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Print Request Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Print Request Document List screen is displayed.</div>",
				"Done button");
	}

	/*
	 * This Method is for Document print (Revision) approval transaction
	 */

	public void PrintRequestApproval_310V(HashMap<String, String> testData) throws Throwable {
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
				"<div><b>*</b> Print Request Approval should be clicked.</div><div><b>*<b> PrintRequest Approval Tasks screen should be dispalyed.</div>",
				"Print Request Approval.</div><div><b>*<b> PrintRequest Approval Tasks screen is dispalyed.</div>",
				"Print Request Approval");

//			highLightEle(driver, lblprintrequestapproval, "Print Request Approval Task Label", test);
//			highLightEle(driver, txtBxSearchThisPage, "Text box search this page", test);

		highLightEle(driver, btnClientSearch, "Client search button", test);
		click2(btnClientSearch, "Click 'Search thisPage' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Client Search button");
		String uniquecode = Print_Request_Flow_310V_DT.mainDocUniqueCode;
		sendKeys(txtBxSearchThisPage, "Enter valid Unique Code into ‘Search this Page’ textbox.", uniquecode,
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

		sendKeys(txtBoxuniqCode, "Enter the valid Unique Code into Print Request Unique Code textbox.", uniquecode,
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
		sendKeys(txtBoxTitle, "Enter valid Doc. Title into the textbox.", testData.get("docTitle"),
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
//			highLightEle(driver, ddAppPreparationInitiatedBetween, docTitle, test);

		highLightEle(driver, ddAppInitiatedBetween, "Initiated Between dropdown", test);
		click2(ddAppInitiatedBetween, "Click on Initiated Between option ", CommonStrings.InitiatedBtw_AC.getValue(),
				CommonStrings.InitiatedBtw_AR.getValue(), "Initated Between option");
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

		sendKeys(txtBoxuniqCode, "Enter the valid Unique Code into Print Request Unique Code textbox.", uniquecode,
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
//			highLightEle(driver, lblMainapprovalHeading, lblMainapprovalHeading.getText(), test);
		highLightEle(driver, prinrRqstUniqcode, "Label print request unique code", test);
		highLightEle(driver, valprinrRqstUniqcode, valprinrRqstUniqcode.getText(), test);
		highLightEle(driver, lblDocUniqCodePrintapp, "Label document unique code", test);
		highLightEle(driver, documentuniquecodeappovalvalue, documentuniquecodeappovalvalue.getText(), test);
		highLightEle(driver, lblDocTitlePrint, "Label document title", test);
		highLightEle(driver, valDocTitlePrint, valDocTitlePrint.getText(), test);
//			highLightEle(driver, lblIssuanceCodePrefix, "Label issuance code prefix", test);
//			highLightEle(driver, valIssuanceCodePrefix, valIssuanceCodePrefix.getText(), test);
//			highLightEle(driver, lblIssuanceCodeSuffix, "Label issuance code suffix", test);
//			highLightEle(driver, valIssuanceCodeSuffix, valIssuanceCodeSuffix.getText(), test);
//			highLightEle(driver, lblIssuanceCode, "Label issuance code", test);
//			highLightEle(driver, valIssuanceCode, valIssuanceCode.getText(), test);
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
//			highLightEle(driver, workFlowDetname3, workFlowDetname3.getText(), test);
//			highLightEle(driver, workFlowDetname4, workFlowDetname4.getText(), test);
//			highLightEle(driver, workFlowDetname5, workFlowDetname5.getText(), test);
//			highLightEle(driver, workFlowDetname6, workFlowDetname6.getText(), test);

		click2(btncrossWorkFlowDetails, "Click on cross(X)icon.",
				"<div><b>*</b> Cross(X) icon should be clicked.</div><div><b>*</b> Print Request Registration Approval screen should be displayed.</div>",
				"Cross(X) icon is clicked.</div><div><b>*</b> PrintRequest Registration Approval screen is displayed.</div>",
				"Cross(X) icon");

		scrollToViewElement(lblDocuments);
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
//			highLightEle(driver, hyperLinkChangeHistoryPreviewApprovalAudit, "Hyperlink for change history", test);
		//
//			click(hyperLinkChangeHistoryPreviewApprovalAudit, "hyperLinkChangeHistoryPreviewApprovalAudit");
		//
//			TimeUtil.shortWait();
//			scrollDownMethodUsingFor();
//			scrollUpMethodUsingFor();
//			TimeUtil.shortWait();
//			waitForElementVisibile(hyperLinkAssociatePreviewApprovalAudit);
//			highLightEle(driver, hyperLinkAssociatePreviewApprovalAudit, "Hyperlink for associate document preview", test);

		click(hyperLinkAssociatePreviewApprovalAudit, "hyperLinkAssociatePreviewApprovalAudit");

		click2(hyperLinkAssociatePreviewApprovalAudit, "Click on Associate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associte Document preview should be displayed.</div>",
				"Associate Document hyperlink.</div><div><b>*</b> Associte Document preview is displayed.</div>",
				"Associate Document hyperlink");

		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
//			highLightEle(driver, hyperLinkChangeHistoryPreviewApprovalAuditAssociate, "Hyperlink for change history", test);
		//
//			click(hyperLinkChangeHistoryPreviewApprovalAuditAssociate, "Hyperlink for change history");

//			TimeUtil.shortWait();
//			scrollDownMethodUsingFor();
//			scrollUpMethodUsingFor();
//			TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();

//			jsClick(btnCloseCmpltAuditTrailsExternal, "Preview close button");

		highLightEle(driver, btnCloseCmpltAuditTrailsExternal, "btnPreviewClose", test);

		click2(btnCloseCmpltAuditTrailsExternal, "Click on preview close(X) button.",
				"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> PrintRequest Registration Approval screen should be displayed.</div>",
				"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Print Request Registration Approval screen is displayed.</div>",
				"Previre close(X) button");

		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

		scrollToViewElement(valPrintReason);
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
		scrollToViewElement(rdoApprove);
		highLightEle(driver, lblDecision, "Label decision", test);
		highLightEle(driver, rdoApprove, "Approve radio button", test);
		highLightEle(driver, rdoReturn, "Return radio button", test);
		highLightEle(driver, rdoDrop, "Drop radio button", test);

		click2(rdoApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		// click(rdoReturn, "clicking return button");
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
		sendKeys(txtSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.", testData.get("approved"),
				"<div><b>*</b> Remarks/Reasons should be entered and displayed into textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
//			click(buttonSearchIcon, "Search Icon");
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
		TimeUtil.shortertWait();

		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));

		Confirmationmsg2(labelconfirmation, Confirmationtext);

		highLightEle(driver, buttonDonePopUpRevision, "Done button", test);

		click2(buttonDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Print Request Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Print Request Approval Tasks screen is displayed.</div>",
				"Done button");
	}

	// ...............................Print.........................................................................

	public void Transferdoc_print_310(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");
		highLightEle(driver, eleMyTask, "MyTask Label", test);
		click2(eleMyTask, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task");
		switchToBodyFrame(driver);
		highLightEle(driver, lblMyTask, "MyTask Label", test);
		highLightEle(driver, printlbl, "Print Leabel", test);
		click2(printlbl, "Click on Print Task.",
				"</div><b>*</b> Print Task should be clicked.</div><div><b>*</b> Print List Documents screen should be displayed.</div>",
				"Print Task.</div><div><b>*</b> Print List Documents screen is displayed.</div>", "Print Task");
//			highLightEle(driver, lblprintlistdocuments, "Print List Documents Label", test);
//			highLightEle(driver, txtBxSearchThisPage, "Text box search this page", test);

//		click2(btnClientSearch, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
//				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

//		String uniquecode = PrintRequest_Registration_Approval_Print_310V.mainDocUniqueCode;
//		String uniquecode ="Imbruvica_M84898-000/PR1";

//		sendKeys(txtBxSearchThisPage,
//				"<div><b>*</b> Enter valid Print Request Unique Code into ‘Search this Page’ textbox.", uniquecode,
//				"<div><b>*</b> Print Request Unique Code should be entered and diaplayed into Search This textbox.</div>",
//				"Print Request Unique Code.</div>", "Search this page textbox");
//		highLightEle(driver, btnAdvancedSearch, "Advanced Search icon", test);
//
//		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
//				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
//		click2(btnAdvancedSearch, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
//				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
//
//		highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records icon");
//
//		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
//		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
//
//		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				" Records Count Close icon");
//		highLightEle(driver, lblRecordsPerPage, "RecordsPerPage", test);
//		highLightEle(driver, txtBoxRecPerPage, "textBox RecordsPerPage", test);
//		highLightEle(driver, lblpageNo, "PageNo", test);
//		highLightEle(driver, txtBoxPageNo, "TextBox PageNo", test);
//
//		highLightEle(driver, lblSearchBy, "Label search by", test);
//		highLightEle(driver, ddSearchBy, "Search by dropdown", test);
//		click2(ddSearchBy, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and  'Initiated Between' should be displayed.</div>",
//				"Search by dropdown.</div><div><b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' are displayed.</div>",
//				"Search By Dropdown");
//
//		click2(dropdowndAppTopRecords, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
//				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records option");
//
//		highLightEle(driver, buttonApplyApp, "Apply button", test);
//
//		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//		highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records icon");
//
//		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
//		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
//
//		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				" Records Count Close icon");
////		highLightEle(driver, ddSearchBy, "Search by dropdown", test);
////		click2(ddSearchBy, "Click on Search By Dropdown.",
////				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' should be displayed.</div>",
////				"Search by dropdown.</div><div><b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' are displayed.</div>",
////				"Search By Dropdown");
//		
////		highLightEle(driver, rePrintId, "Dropdown print id", test);
////		click2(rePrintId, "Click on Print Id option.",
////				"<div><b>*</b> Print Id option should be clicked.</div><div><b>*</b> Print Id textbox should be displayed.</div>",
////				"Print Id option.</div><div><b>*</b> Print Id textbox is displayed.</div>", "Print Id option");
////		highLightEle(driver, txtBoxuniqCode, "Text box unique code", test);
////		sendKeys(txtBoxuniqCode, "Enter valid Print Id into textbox.", testData.get("printID"),
////				"Print Id should be entered and displayed into Print Id textbox.", "Print Id", "Print Id textbox");
////		highLightEle(driver, btnApplyApp, "Apply button", test);
////
////		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
////				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
////
////		highLightEle(driver, btnTotalRecord, "Total Records button", test);
////
////		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
////				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
////				"Total Records icon");
////
////		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
////		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
////
////		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
////				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
////				" Records Count Close icon");
//		
//		
//		highLightEle(driver, ddSearchBy, "Search by dropdown", test);
//		click2(ddSearchBy, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' should be displayed.</div>",
//				"Search by dropdown.</div><div><b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' are displayed.</div>",
//				"Search By Dropdown");
//
//		highLightEle(driver, lblPrintRequestUniquecode, "Dropdown print id", test);
//		click2(lblPrintRequestUniquecode, "Click on Print Request Unique Code option.",
//				"<div><b>*</b> Print Request Unique Code option should be clicked.</div><div><b>*</b> Print Request Unique Code textbox should be displayed.</div>",
//				"Print Request Unique Code option.</div><div><b>*</b> Print Request Unique Code textbox is displayed.</div>",
//				"Print Request Unique Code option");
//		highLightEle(driver, txtboxPrintRequestUniquecode, "Text box Unique Code", test);
//		sendKeys(txtboxPrintRequestUniquecode, "Enter valid Print Request Unique Code into textbox.", uniquecode,
//				"Print Request Unique Code should be entered and displayed into Print Request Unique Code textbox.",
//				"Print Request Unique Code", "Print Request Unique Code textbox");
//		highLightEle(driver, btnApplyApp, "Apply button", test);
//
//		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//		highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records icon");
//
//		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
//		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
//
//		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				" Records Count Close icon");
//		highLightEle(driver, ddSearchBy, "Search by dropdown", test);
//		click2(ddSearchBy, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' should be displayed.</div>",
//				"Search by dropdown.</div><div><b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' are displayed.</div>",
//				"Search By Dropdown");
//
//		highLightEle(driver, ddAppInitiatedBetween, "Initiated Between dropdown", test);
//		click2(ddAppInitiatedBetween, "Click on Initiated Between option.", CommonStrings.InitiatedBtw_AC.getValue(),
//				CommonStrings.InitiatedBtw_AR.getValue(), "Initated Between option");
//		highLightEle(driver, iconCalender, "Calender Icon", test);
//		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//				"Calender Icon." + "<div></b>*</b> Selected dates are displayed.", "Calender Icon");
//		selectDateInitiatedBtwn(btnApplyCal);
//		click2(btnApplyApp, "Click on Apply button.",
//				"<div></b>*</b> Apply button should be clicked.</div>"
//						+ "<div></b>*</b> Records should be displayed based on search criteria.</div>",
//				"Apply button.</div>" + "<div></b>*</b> Records are displayed based on search criteria.</div>",
//				"Apply button");
//		highLightEle(driver, btnTotalRecord, "Total records count button", test);
//		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Record Count icon");
//		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
//		highLightEle(driver, btnRcrdsCountCls, "Records Count Close button.", test);
//		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				"Record Count Close icon");
//		highLightEle(driver, ddSearchBy, "Search by dropdown", test);
//		click2(ddSearchBy, "Click on Search By Dropdown.",
//				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' should be displayed.</div>",
//				"Search by dropdown.</div><div><b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' are displayed.</div>",
//				"Search By Dropdown");
//
//		highLightEle(driver, lblPrintRequestUniquecode, "Dropdown print id", test);
//		click2(lblPrintRequestUniquecode, "Click on Print Request Unique Code option.",
//				"<div><b>*</b> Print Request Unique Code option should be clicked.</div><div><b>*</b> Print Request Unique Code textbox should be displayed.</div>",
//				"Print Request Unique Code option.</div><div><b>*</b> Print Request Unique Code textbox is displayed.</div>",
//				"Print Request Unique Code option");
//		highLightEle(driver, txtboxPrintRequestUniquecode, "Text box unique code", test);
//		sendKeys(txtboxPrintRequestUniquecode, "Enter valid Print Request Unique Code into textbox.", uniquecode,
//				"Print Request Unique Code should be entered and displayed into Print Request Unique Code textbox.",
//				"Print Request Unique Code", "Print Request Unique Code Textbox");
//		highLightEle(driver, btnApplyApp, "Apply button", test);
//
//		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
//				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
//
//		highLightEle(driver, btnTotalRecord, "Total Records button", test);
//
//		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Records icon");
//
//		highLightEle(driver, totalRecordCountMessage, "Total Records Count Message", test);
//		highLightEle(driver, buttonRecordsCountClose, "buttonRecordsCountClose", test);
//
//		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				" Records Count Close icon");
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
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
//		highLightEle(driver, hyperLinkdocumentslist, "Hyperlink for Documents List Label ", test);
//		highLightEle(driver, hyperLinkMainDocPreviewApprovalAudit, "Hyperlink for main document preview ", test);
//		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperlink.",
//				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
//				"Main Document hyperlink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
//				"Main Document Hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		highLightEle(driver, hyperLinkannexurePreviewApproval, "Associate document preview hyperlink", test);
//		click2(hyperLinkannexurePreviewApproval, "Click on Associate Document hyperlink.",
//				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
//				"Associate Document hyperlink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
//				"Associate Document Hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		// driver.switchTo().parentFrame();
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
//		Thread.sleep(190000);
//		closeWindowApp();
//		TimeUtil.longwait();
//		WebElement alertOk = driver.findElement(By.xpath("//button[@id='OkBtn']"));
//		Actions actions = new Actions(driver);
//		actions.moveToElement(alertOk).click().perform();
	}

}
