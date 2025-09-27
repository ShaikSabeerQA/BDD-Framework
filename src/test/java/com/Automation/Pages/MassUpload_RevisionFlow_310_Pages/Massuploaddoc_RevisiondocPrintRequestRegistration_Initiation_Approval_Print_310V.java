package com.Automation.Pages.MassUpload_RevisionFlow_310_Pages;

import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Massuploaddoc_RevisiondocPrintRequestRegistration_Initiation_Approval_Print_310V extends ActionEngine {

	public static String Uniquecode = "";

	public static String getUniqueCode() {
		return Uniquecode;
	}

	public static void setUniquecode(String uniquecode) {
		Uniquecode = uniquecode;
	}

	public static String initMainDocUniqueCode = "";
	public static String mainDocUniqueCode;

	public static String getMainDocUniqueCode() {// Accessor
		return initMainDocUniqueCode;
	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator
		initMainDocUniqueCode = mainDocUniqueCode;
		// System.out.println("=="+docTitleText);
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

	@FindBy(xpath = "//label[@for='DMSPrintRequest_CopyCountReq']/following-sibling::div")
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

//				@FindBy(xpath = LocatorsRepository.btnClosePreview1)
//				WebElement btnPreviewCloseAudit;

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
	@FindBy(id = "btnClientSearch")
	WebElement btnClientSearch;

	@FindBy(xpath = "//label[@for='DMSPrintRequest_PrintReqCode']")
	WebElement prinrRqstUniqcode;

	@FindBy(xpath = "//input[@id='DMSPrintRequest_PrintReqCode']/following-sibling::label")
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

	@FindBy(xpath = "//textarea[@id='Remarks']")
	WebElement textboxResonsOrRemarks;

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

	public void Massuploaddoc_Revision_PrintRequestRegistrationInitiation_310(HashMap<String, String> testData)
			throws Throwable {

		TimeUtil.shortWait();

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div></b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div></b>*</b> Document Manager menu should be displayed.</div>",
				"docs iq icon.</div>" + "<div></b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.",
				"<div></b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div></b>*</b> List of menus should be displayed.</div>"
						+ "<div></b>*</b> Transactions menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div></b>*</b> List of menus are displayed.</div>"
						+ "<div></b>*</b> Transactions menu is displayed.</div>",
				"Document Manager Menu");

		click2(transMenu, "Click On Transactions Menu.",
				"<div></b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div></b>*</b> List of menus should be displayed.</div>"
						+ "<div></b>*</b> Document Preparation Request menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div></b>*</b> List of menus are displayed.</div>"
						+ "<div></b>*</b> Document Preparation Request menu is displayed.</div>",
				"Transactions Menu");

		click2(subMenuprintRequest,
				"Click on Print Request menu, 'Print Request Main Document Type List' screen should display",
				"<div></b>*</b> Print Request menu should be clicked.</div>"
						+ "<div></b>*</b> Print Request Main Document Type List' screen should displayed.</div>",
				"Print Request menu.</div><div></b>*</b> Print Request Main Document Type List' screen is displayed.</div>",
				"Print Request menu");

		switchToBodyFrame(driver);

		click2(ddSearchBy, "Click on Search By Dropdown.", "<div></b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div></b>*</b> Top 250 records, Main Document Type, Description, options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div></b>*</b> Top 250 records, Main Document Type, Description, options are displayed.</div>",
				"Search By Dropdown");

		click2(maindocTypePrint, "Click on 'Main Document Type' option.",
				"'Main Document Type’ option should be clicked.", "'Main Document Type’ option.</div>",
				"Main Document Type option");

		sendKeys(txtLikeMainDocType, "Enter valid Main Document Type into the Like textbox.",
				testData.get("mainDocType"), "Entered Main Document Type should be displayed in the Like textbox.",
				"Document Type.</div>", "Main Document Type Like textbox");

		click2(btnApplyApp, "Click on Apply button.",
				"<div></b>*</b> Apply button should be clicked.</div>"
						+ "<div></b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div></b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");

		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");

		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Record Count Close icon");

		click2(ddSearchBy, "Click on Search By Dropdown.", "<div></b>*</b> Search By Dropdown should be clicked.</div>"
				+ "<div></b>*</b> Top 250 records, Main Document Type, Description, options should be displayed.</div>",
				"Search By Dropdown.</div>"
						+ "<div></b>*</b> Top 250 records, Main Document Type, Description, options are displayed.</div>",
				"Search By Dropdown");

		click2(descriptionprint, "Click on 'Description’ option.", "Description option should be clicked.",
				"'Description’ option.", "Description option");

		sendKeys(txtLikeDocTitle, "Enter valid Description into the Like textbox", testData.get("description"),
				"Entered Description should be displayed in the Like textbox.", "Description.",
				"Description Like textbox");

		click2(btnApplyApp, "Click on Apply button.",
				"<div></b>*</b> Apply button should be clicked.</div>"
						+ "<div></b>*</b> Records should be displayed based on search criteria.</div>",
				"Apply button.</div>" + "<div></b>*</b> Records are displayed based on search criteria.</div>",
				"Apply button");

		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Record Count icon");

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

//		String uniquecode = Massuploaddoc_Revision_PRRequest_Registration_Approval_310V.mainDocUniqueCode;

//		String uniquecode = unique_Code.substring(0, unique_Code.length() - 4);

//		click2(ddSearchBy, "Click on Search By Dropdown.", "<div></b>*</b> Search By Dropdown should be clicked.</div>"
//				+ "<div></b>*</b> Top 250 records, Doc. Unique Code, Doc. Title, and Preparation Request Initiated Between options should be displayed.</div>",
//				"Search By Dropdown.</div>"
//						+ "<div></b>*</b> Top 250 records, Doc. Unique Code, Doc. Title, and Preparation Request Initiated Between options are displayed.</div>",
//				"Search By Dropdown");
//
//		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option",
//				"<div></b>*</b> Doc. Unique Code option should be clicked.</div>", "Doc. Unique Code option.",
//				"Doc. Unique Code option");
//
//		sendKeys(txtBoxuniqCode, "Enter valid Doc. Unique code into the textbox.", uniquecode,
//				"Entered Doc. Unique code should be displayed in the textbox.", "Doc. Unique Code", "Doc. Unique Code");
//
//		click2(btnApplyApp, "Click on Apply button.",
//				"<div></b>*</b> Apply button should be clicked.</div>"
//						+ "<div></b>*</b> Records should be displayed based on search criteria.</div>",
//				"Apply button.</div>" + "<div></b>*</b> Records are displayed based on search criteria.</div>",
//				"Apply button");
//
//		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
//				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
//				"Total Record Count icon");
//
//		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
//				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
//				"Record Count Close icon");

		click2(selectingDocument, "Click on Doc. Unique Code value.",
				"<div></b>*</b> Doc. Unique Code value should be clicked.</div>"
						+ "<div></b>*</b> Print Request Document List screen should be displayed.</div>",
				"Doc. Unique Code value." + "<div></b>*</b> Print Request Document List screen is displayed.</div>",
				"Doc. Unique Code value.");

		scrollToViewElement(valDocUniqCodePrint3);

		click2(valDocUniqCodePrint3, "Click on Document Unique Code of 'All Documents'.",
				"<div></b>*</b> Document Unique Code of 'All Documents' should be clicked.</div>"
						+ "<div></b>*</b> Screen should redirect to Print Request Registration Initiation screen.</div>",
				"Document Unique Code of 'All Documents'.</div>"
						+ "<div></b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
				"Document Unique Code of 'All Documents'");

		click2(valPrintRequestWorkFlow, "Click on Print Request Work Flow hyperlink.",
				"<div></b>*</b> Print Request Work Flow hyperlink should be clicked.</div>"
						+ "<div></b>*</b> Workflow Details window should be displayed.</div>",
				"Print Request Work Flow hyperlink." + "<div></b>*</b> Workflow Details window is displayed.</div>",
				"Print Request Work Flow hyperlink");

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

		TimeUtil.shortWait();

		click2(usergroupaddbtn, "Click on Add Item button for User Group.",
				"<div><b>*</b> Add Item button for User Group should be clicked.</div><div><b>*</b> User Group List window should be displayed.</div>",
				"Add Item button for User Group.</div><div><b>*</b> User Group List window is displayed.</div>",
				"Add Item button for User Group");

		click2(searchbytxtbox, "Click on Serach By Dropdown",
				"<div><b>*</b> Search by Dropdown should be clicked.</div><div><b>*</b> Options to select 'Unique Code' and 'Name' should be displayed.</div>",
				"Search by Dropdown,</div><div><b>*</b> Options to select 'Unique Code' and 'Name' is displayed.</div>",
				"Search by Dropdown");

		click2(dducode, "Click on Unique Code option.", "<div><b>*</b> Unique Code option should be clicked.</div>",
				"Unique Code option.", "Unique Code Option");

		sendKeys(findtxtbox, "Enter valid Unique Code into Find textbox.", testData.get("usergroup2"),
				"Unique Code should be entered and displayed in the Find textbox.", "Unique Code", "Unique Code");

		click2(btnapply, "Click on Apply button.",
				"<div><b>*</b> Apply button should be clicked.</div><div><b>*</b> Records should be displayed based on the seacrh criteria.</div>",
				"Apply button.</div><div><b>*</b> Records are displayed based on the seacrh criteria.</div>",
				"Apply button");

		click2(radiobtn, "Click on Radio btton.",
				"<div><b>*</b> Radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Radio button.<div><div><b>*</b> Add button is enabled.</div>", "Radio button");

		click2(btnAdd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Print Request Registration Initiation screen should be displyed.</div>",
				"Add button.</div><div><b>*</b> Print Request Registration Initiation screen is displyed.</div>",
				"Add button");

		click2(btnPreview, "Click on Preview button.",
				"<div></b>*</b> Preview button should be clicked.</div>"
						+ "<div></b>*</b> Document preview should be displayed.</div>",
				"Preview button." + "<div></b>*</b> Document preview is displayed.", "Preview button");

		TimeUtil.mediumWait();

		driver.switchTo().parentFrame();

		driver.switchTo().frame(1);

		TimeUtil.shortWait();

		waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);

		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperlink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
				"Main Document hyperlink");

		TimeUtil.shortWait();

		scrollDownMethodUsingFor();

		scrollUpMethodUsingFor();

		TimeUtil.shortWait();

		click2(hyperLinkAssociatePreviewApprovalAudit, "Click on Associate Document hyperlink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document preview should be displayed.</div>",
				"Associate Document hyperlink.</div><div><b>*</b> Associate Document preview is displayed.</div>",
				"Associate Document hyperlink");

		TimeUtil.shortWait();

		scrollDownMethodUsingFor();

		scrollUpMethodUsingFor();

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		driver.switchTo().parentFrame();

		TimeUtil.mediumWait();

		click2(btnCloseCmpltAuditTrailsExternal, "Click on Preview close(X)icon.",
				"<div><b>*</b> Preview(X)icon should be clicked.</div><div><b>*</b> Print Request Registration Initiation screen should be displayed.</div>",
				"Preview close(X) icon.</div><div><b>*</b> Print Request Registration Initiation screen is displayed.</div>",
				"Preview close(X) icon");

		switchToDefaultContent(driver);

		switchToBodyFrame(driver);

		scrollToViewElement(valNoOfCopies);

		TimeUtil.shortWait();

		TimeUtil.shortWait();

		sendKeys(txtBoxPrintReason, "Enter valid Print Reason into Print Reason textbox.", testData.get("printReason"),
				"Print Reason should be eneterd and displayed into textbox.", "Print Reason textbox.",
				"Print Reason textbox");

		click2(btnSubmit1, "Click on submit button.",
				"<div></b>*</b> Submit button should be clicked.</div>"
						+ "<div></b>*</b> Esign pop-up should be displayed if configured.</div>",
				"Submit button.</div>" + "<div><b>*</b> Esign pop-up is displayed.</div>", "Submit button");

		TimeUtil.shortWait();

		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Print Request Registration Initiated along with Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Print Request Registration Initiated along with Unique Code and Done button.</div>",
				"Proceed button");

		TimeUtil.mediumWait();

		// Save UniqueCode //
		saveUniqueCode(driver, Confirmationtext);

		mainDocUniqueCode = ActionEngine.uniqueCode;

		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);

		TimeUtil.shortWait();

		Confirmationmsg2(labelconfirmation, Confirmationtext);

		click2(buttonDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Print Request Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Print Request Document List screen is displayed.</div>",
				"Done button");
	}

	/*
	 * This Method is for Document print (Revision) approval transaction
	 */

	public void Massuploaddoc_Revision_PrintRequestRegistrationApproval310(HashMap<String, String> testData)
			throws Throwable {

		String uniquecode = Massuploaddoc_RevisiondocPrintRequestRegistration_Initiation_Approval_Print_310V.mainDocUniqueCode;

		TimeUtil.shortWait();

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq icon");

		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");

		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

		click2(eleMyTask, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task");

		switchToBodyFrame(driver);

		click2(printRequestElement, "Click on Print Request Approval.",
				"<div><b>*</b> Print Request Approval should be clicked.</div><div><b>*</b> PrintRequest Approval Tasks screen should be dispalyed.</div>",
				"Print Request Approval.</div><div><b>*</b> PrintRequest Approval Tasks screen is dispalyed.</div>",
				"Print Request Approval");

		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.printrequestsearchByDropdown_AC.getValue(),
				CommonStrings.printrequestsearchByDropdown_AR.getValue(), "Search By Dropdown");

		click2(ddAppPrintDocUniqCode, "Click on Print Request Unique Code.",
				"<div><b>*</b> Print Request Unique Code should be clicked.</div><div><b>*</b>Unique Code textbox should be displayed.",
				"Print Request Unique Code.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Print Request Unique Code");

		sendKeys(txtBoxuniqCode, "Enter the valid Unique Code into Print Request Unique Code textbox.", uniquecode,
				"Unique Code should be entered and it should be displayed in the textbox.", "Print Request Unique Code",
				"Print Request Unique Code textbox");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(btnTotalRecord, "Click on ‘TotalRecords Count’ button.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records button");

		click2(btnRcrdsCountCls, "Click on Records Count Close button.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close button");

		click2(selectingDocument, "Click on 'Print Request Unique Code value.",
				"<div><b>*</b> Print Request Unique Code value should be clicked.</div><div><b>*</b> Print Request Registration Approval screen should be displayed.</div>",
				"Print Request Unique Code value.</div><div><b>*</b> Print Request Registration Approval screen is displayed.</div>",
				"Print Request Unique Code");

		click2(valPrintRequestWorkFlow, "Click on Print Request Work Flow hyperlink.",
				"<div><b>*</b> Print Request Work Flow hyperlink should be clicked.</div><div><b>*</b> Workflow Details screen should be displayed.</div>",
				"Work Flow hyperlink.</div><div><b>*</b> Workflow Details screen is displayed.</div>",
				"Print Request Work Flow hyperlink");

		click2(btncrossWorkFlowDetails, "Click on cross(X)icon.",
				"<div><b>*</b> Cross(X) icon should be clicked.</div><div><b>*</b> Print Request Registration Approval screen should be displayed.</div>",
				"Cross(X) icon is clicked.</div><div><b>*</b> PrintRequest Registration Approval screen is displayed.</div>",
				"Cross(X) icon");

		scrollToViewElement(valDocuments);

		click2(btnPreview, "Click on preview button.",
				"<div><b>*</b> Preview button should be clicked.</div><div><b>*</b> Preview should be displayed.",
				"Preview button.</div><div><b>*</b> Preview is displayed.", "Preview button");

		TimeUtil.mediumWait();

		driver.switchTo().parentFrame();

		driver.switchTo().frame(1);

		TimeUtil.shortWait();

		waitForElementVisibile(hyperLinkMainDocPreviewApprovalAudit);

		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
				"Main Document hyperlink.");

		TimeUtil.shortWait();

		scrollDownMethodUsingFor();

		scrollUpMethodUsingFor();

		TimeUtil.shortWait();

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

		click2(btnCloseCmpltAuditTrailsExternal, "Click on preview close(X) button.",
				"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> PrintRequest Registration Approval screen should be displayed.</div>",
				"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Print Request Registration Approval screen is displayed.</div>",
				"Previre close(X) button");

		switchToDefaultContent(driver);

		switchToBodyFrame(driver);

		scrollToViewElement(rdoApprove);

		click2(rdoApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");

		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add button");

		if (txtSearchBox.isDisplayed()) {

			sendKeys(txtSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.",
					testData.get("approved"),
					"<div><b>*</b> Remarks/Reasons should be entered and displayed into textbox.</div>",
					"Remarks/Reasons.</div>", "Search This Page Textbox");
		} else {

			click2(btnSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
					CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

			TimeUtil.shortWait();

			sendKeys(txtSearchBox, "Enter valid Remarks/Reasons into ‘Search This Page’ textbox.",
					testData.get("approved"),
					"<div><b>*</b> Remarks/Reasons should be entered and displayed into textbox.</div>",
					"Remarks/Reasons.</div>", "Search This Page Textbox");
		}

		click2(rdoApproved, "Click on Approved radio button.", CommonStrings.Approvebutton_AC.getValue(),
				CommonStrings.Approvebutton_AR.getValue(), "Approved Radio button");

		click2(btnAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Print Request Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Print Request Registration Approval screen is displayed.</div>",
				"Add button");

		sendKeys(textboxResonsOrRemarks, "Enter valid data into the ‘Remarks/Reason’ textbox.",
				testData.get("approved"),
				"<div><b>*</b> Entered data should be displayed in the 'Remarks/Reason' textbox.</div>",
				"Remarks/Reasons", "Remarks/Reasons textbox");

		click2(btnSubmitApproval, "Click Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit Button");

		TimeUtil.shortWait();

		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Print Request Registration Approved along with Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Print Request Registration Approved along with Unique Code and Done button.</div>",
				"Proceed button");

		TimeUtil.shortWait();

		Confirmationmsg2(labelconfirmation, Confirmationtext);

		click2(buttonDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Print Request Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Print Request Approval Tasks screen is displayed.</div>",
				"Done button");
	}

	// ----------Print---------- //

	public void Massuploaddoc_Revision_DocumentPrint_310(HashMap<String, String> testData) throws Throwable {

		String uniquecode = Massuploaddoc_RevisiondocPrintRequestRegistration_Initiation_Approval_Print_310V.mainDocUniqueCode;

		TimeUtil.shortWait();

		waitForElementVisibile(docsiQIcon);

		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");

		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");

		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");

		click2(eleMyTask, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task");

		switchToBodyFrame(driver);

		click2(printlbl, "Click on Print Task.",
				"</div><b>*</b> Print Task should be clicked.</div><div><b>*</b> Print List Documents screen should be displayed.</div>",
				"Print Task.</div><div><b>*</b> Print List Documents screen is displayed.</div>", "Print Task");

		click2(ddSearchBy, "Click on Search By Dropdown.",
				"<div><b>*</b> Search by dropdown should be clicked.</div><div></b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' should be displayed.</div>",
				"Search by dropdown.</div><div><b>*</b> Options to select 'Top 250 Records', 'Print Id', 'Print Request Unique Code' and 'Initiated Between' are displayed.</div>",
				"Search By Dropdown");

		click2(lblPrintRequestUniquecode, "Click on Print Request Unique Code option.",
				"<div><b>*</b> Print Request Unique Code option should be clicked.</div><div><b>*</b> Print Request Unique Code textbox should be displayed.</div>",
				"Print Request Unique Code option.</div><div><b>*</b> Print Request Unique Code textbox is displayed.</div>",
				"Print Request Unique Code option");

		sendKeys(txtboxPrintRequestUniquecode, "Enter valid Print Request Unique Code into textbox.", uniquecode,
				"Print Request Unique Code should be entered and displayed into Print Request Unique Code textbox.",
				"Print Request Unique Code", "Print Request Unique Code Textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");

		click2(buttonTotalRecord, "Click on ‘TotalRecords Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records icon");

		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");

		click2(printhyperlink, "Click on Print hyperlink.",
				"<div><b>*</b> Print hyperlink should be clicked.</div><div><b>*</b> Document Preview should be displayed.</div>",
				"Print hyperlink.</div><div><b>*</b> Document Preview is displayed.</div>", "Print hyperlink");

		TimeUtil.mediumWait();

		driver.switchTo().parentFrame();

		driver.switchTo().frame(0);

		TimeUtil.shortWait();

		click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperlink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperlink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document Hyperlink");

		TimeUtil.shortWait();

		scrollDownMethodUsingFor();

		scrollUpMethodUsingFor();

		TimeUtil.shortWait();

		click2(hyperLinkannexurePreviewApproval, "Click on Associate Document hyperlink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Associate Document hyperlink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
				"Associate Document Hyperlink");

		TimeUtil.shortWait();

		scrollDownMethodUsingFor();

		scrollUpMethodUsingFor();

		TimeUtil.shortWait();

		TimeUtil.mediumWait();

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

		Thread.sleep(190000);

		closeWindowApp();

		TimeUtil.longwait();

		WebElement alertOk = driver.findElement(By.xpath("//button[@id='OkBtn']"));

		clickOnElement(alertOk);
	}
}
