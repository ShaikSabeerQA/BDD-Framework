package com.Automation.Pages.View_PrintFlow;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.TimeUtil;

public class VerificationOf100MBDocumentPreviewatView_PrintAt320 extends ActionEngine {

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transactionMenu;

	@FindBy(xpath = LocatorsRepository.btnMytasks)
	WebElement btnMytasks;

	@FindBy(xpath = LocatorsRepository.btnDocumentTasks)
	WebElement btnDocumentTasks;

	@FindBy(xpath = LocatorsRepository.btnAdvanceSearch)
	WebElement btnAdvanceSearch;

	@FindBy(xpath = LocatorsRepository.globalSearch_Area)
	WebElement globalSearch_Area;

	@FindBy(xpath = LocatorsRepository.btnSearchIcon)
	WebElement btnSearchIcon;

	@FindBy(xpath = LocatorsRepository.btnCloseTotal_RecordsCount)
	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = LocatorsRepository.btnTotal_Records_Count)
	WebElement btnTotal_Records_Count;

	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement btnTotalRecordCountMsg;

	@FindBy(xpath = LocatorsRepository.ddSelect_Top250Records)
	WebElement ddSelect_Top250Records;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Unique_Code)
	WebElement ddSelect_Doc_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Title)
	WebElement ddSelect_Doc_Title;

	@FindBy(xpath = LocatorsRepository.btnApply_Calendar_Date)
	WebElement btnApply_Calendar_Date;

	@FindBy(xpath = LocatorsRepository.btnCalendar_Icon)
	WebElement btnCalendar_Icon;

	@FindBy(xpath = LocatorsRepository.ddSelect_Initiated_Between)
	WebElement ddSelect_Initiated_Between;

	@FindBy(xpath = LocatorsRepository.ddSelect_Prepration_requestInitiated_Btwn)
	WebElement ddSelect_Prepration_requestInitiated_Btwn;

	// verify dropdown date with all option----
	@FindBy(xpath = LocatorsRepository.searchFilter)
	WebElement searchFilter;

	@FindBy(xpath = LocatorsRepository.searchByNew)
	WebElement searchByNew;

	@FindBy(xpath = LocatorsRepository.commonGlobalSearch)
	WebElement commonGlobalSearch;

	@FindBy(xpath = LocatorsRepository.globalSearchTextEnter)
	WebElement globalSearchTextEnter;

//	@FindBy(xpath = LocatorsRepository.displayedRecord)
//	WebElement displayedRecord;

	@FindBy(xpath = LocatorsRepository.searchFilterApplyBtn)
	WebElement searchFilterApplyBtn;

	@FindBy(xpath = LocatorsRepository.searchByInitiatedBetweenDropdown)
	WebElement searchByInitiatedBetweenDropdown;

	@FindBy(xpath = LocatorsRepository.initiatedBtwnCalenderIcon)
	WebElement initiatedBtwnCalenderIcon;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Unique_Code)
	WebElement ddSelect_Document_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Title)
	WebElement ddSelect_Document_Title;

	@FindBy(xpath = LocatorsRepository.ddSelect_DocumentType)
	WebElement ddSelect_DocumentType;

	@FindBy(className = "select2-selection__arrow")
	WebElement searchArea;

	@FindBy(className = "select2-search__field")
	WebElement searchBox;

	@FindBy(xpath = "//td[@class='applyBtn']")
	WebElement btnApply;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtBoxDescription;// Document Title

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxMainDocType;// Document Unique Code

	// View/print search box.

	@FindBy(xpath = "//input[@id='SrhDocTitle']")
	WebElement txtBoxDocumentTitle;// Document Title

	@FindBy(xpath = "//input[@id='SrhDocUniqueCode']")
	WebElement txtBoxDocumentUniqueCode;// Document Unique Code

	@FindBy(xpath = "//input[@id='SrhDocType']")
	WebElement txtBoxDocumentType;// Document Type

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement displayedRecord_1;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[2]")
	WebElement displayedRecord_2;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Transactions']//a[@id='DMS_Document Manager_Transactions_MENU0141']")
	WebElement view_PrintSubMenu;

	@FindBy(xpath = "//i[@class='ft-eye'][1]")
	WebElement icon_PrintView;

	@FindBy(xpath = "//i[@class='ft-message-circle'][1]")
	WebElement icon_ViewComment;

	@FindBy(xpath = "//i[@class='ft-printer'][1]")
	WebElement icon_Printer;

	@FindBy(xpath = "//i[@class='ft-list'][1]")
	WebElement icon_CompleteAuditTrails;

	@FindBy(xpath = "//html[1]/body[1]/form[1]/div[1]/div[1]/div[1]/div[1]/span[1]")
	WebElement printViewCloseButton;

	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a") // 1
	WebElement linkFormat;

	@FindBy(xpath = "//span[@id='FormatPreviewCloseBtn']") // 2
	WebElement btnFormatPreviewClose; // close btn

	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a") // 3
	WebElement link_ExternalDocument;

	@FindBy(xpath = "//div[@style='height:520px']/../div/span") // 4
	WebElement btnPreview_CloseExternalDocument;// close btn

	@FindBy(xpath = "//a[@class='back-button audit-back-button']") // 5
	WebElement btnBack_View_CompleteAuditTrails; // arrow back btn

	@FindBy(css = "a[class='back-button audit-back-button'] > i")
	WebElement backButton;

	@FindBy(xpath = "//input[@id='PreviewBtn']")
	WebElement btnPreview_Document;

	// external button
	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement hyperLinkInsideMainDocPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLink_ChangeHistoryPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[3]/td/a")
	WebElement hyperLinkAssociatePreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[4]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAuditAssociate;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[5]/td/a")
	WebElement hyperLinkAssociatePreviewApprovalAuditAssociate;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[6]/td/a")
	WebElement hyperLinkChangeHistoryAssociatePreviewApprovalAuditAssociate;

	@FindBy(xpath = "//button[@class='btn btn-link']")
	WebElement link_ViewReviewComment;

	@FindBy(xpath = "//tbody/tr[1]/td[7]/a")
	WebElement link_MainDocViewReviewComment_td7;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[1]/div[1]/div[1]/div[1]/span[1]")
	WebElement btnClose_MainPreviewWithEsign;

	@FindBy(xpath = "//tbody/tr[1]/td[6]/a")
	WebElement btn_View_CompleteAuditTrails_Main_Doc;

	@FindBy(xpath = "/html/body/form/div[2]/div/div/div[1]/span")
	WebElement btn_CloseViewReviewComment;

	@FindBy(xpath = "/html/body/form/div[3]/div/div/div[1]/span")
	WebElement btn_Close_ReviewCommentsMain_Doc;

	@FindBy(xpath = "/html/body/form/div[1]/div/div/div[1]/span")
	WebElement btn_Close_ReviewComments_Doc;

//	Review-comments icon elements
	@FindBy(xpath = "//span[text()=' Review Comments TrackSheet ']")
	WebElement heading_ReviewComment_TrackSheet;// Highlight

	@FindBy(xpath = "//th[contains(text(),'Main Document')]")
	WebElement headingMainDocument; // Highlight

	@FindBy(id = "//span[@id='select2-CycleNo-container']")
	WebElement all_Cycles; // Highlight

	// label cycle numbers
	@FindBy(xpath = "//label[text()='Cycle No.']")
	WebElement lblCycleNo;

	// drop down cycle numbers
	@FindBy(xpath = "//span[text()='All Cycles']/following-sibling::span")
	WebElement ddCycleNumber;

	// drop down all cycles
	@FindBy(xpath = "//li[text()='All Cycles']")
	WebElement ddAllCycles;

	// drop down cycle0
	@FindBy(xpath = "//li[text()='All Cycles']/following-sibling::li")
	WebElement ddCycle0;

	// label main document
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::th")
	WebElement lblMainDocTitle;

	// label document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tr[2]/th[contains(text(),'Document Unique Code')]")
	WebElement lblDocument_UniqueCode;

	// label document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tr[2]/th[contains(text(),'Document Title')]")
	WebElement lblDocument_Title;

	// value document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tbody[1]/tr/td[1]")
	WebElement valDocument_UniqueCode;

	// value document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::tbody[1]/tr/td[2]")
	WebElement valDocument_Title;

	// label associate document
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/tr/th[contains(text(),'Associated Documents')]")
	WebElement lblassociateDocument;

	// label associate document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/tr[2]/th[contains(text(),'Document Unique Code')]")
	WebElement lblDocument_UniqueCode_Associate;

	// label associate document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/tr[2]/th[contains(text(),'Document Title')]")
	WebElement lblDocument_Title_Associate;

	// value associate document unique code
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/following-sibling::tbody/tr[1]/td[1]")
	WebElement valDocument_UniqueCode_Associate;

	// value associate document title
	@FindBy(xpath = "//div[@class='col-sm-12 table-responsive']/descendant::thead[2]/following-sibling::tbody/tr[1]/td[2]")
	WebElement valDocument_Title_Associate;

	// export to excel button
	@FindBy(id = "ExportExcelBtn")
	WebElement btnExportToExcel;

	@FindBy(xpath = "//span[@id='ReviewCommentCloseBtn']")
	WebElement BtnReviewCommentClose;// click
//	------------------------------------------------------------------
	@FindBy(xpath = "//table[@class='table']/tbody/tr[1]/td[1]")
	WebElement departmentTableVal1;

	@FindBy(xpath = "//table[@class='table']/tbody/tr[1]/td[2]")
	WebElement departmentTableVal2;

	@FindBy(xpath = "//table[@class='table']/tbody/tr[1]/td[3]")
	WebElement departmentTableVal3;
	// ------------------------------------------------------------------------
	// Elements for Document Preparation Under complete Audit trails levels at
	// View-Print.

	@FindBy(xpath = "//span[@id='MainTitle']/..")
	WebElement lbl_Heading_CompleteAuditTrails;

	@FindBy(xpath = "//label[contains(text(),'Document Type')]")
	WebElement lbl_DocumentType;

	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement val_DocumentType;

	@FindBy(xpath = "//label[contains(text(),'Department Type')]")
	WebElement lbl_DepartmentType;

	@FindBy(xpath = "//label[contains(text(),'Department Type')]/following-sibling::span")
	WebElement valDepartmentType;

	@FindBy(xpath = "//label[contains(text(),'Repository / Section')]")
	WebElement lbl_DocumentRepositorySection;

	@FindBy(xpath = "//label[contains(text(),'Repository / Section')]/following-sibling::span")
	WebElement val_DocumentRepositorySection;

	@FindBy(xpath = "//label[contains(text(),'Department Name')]")
	WebElement lbl_DepartmentName;

	@FindBy(xpath = "//label[contains(text(),'Department Name')]/following-sibling::span")
	WebElement val_DepartmentName;

	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]")
	WebElement lbl_DocumentVersionType;

	@FindBy(xpath = "//label[contains(text(),'Document Version Type')]/following-sibling::span")
	WebElement val_DocumentVersionType;

	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]")
	WebElement lbl_InitialDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Initial Document Title')]/following-sibling::span")
	WebElement val_InitialDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]")
	WebElement lbl_FinalDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Final Document Title')]/following-sibling::span")
	WebElement val_FinalDocumentTitle;

	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]")
	WebElement lbl_UniqueCodeDefinition;

	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]/following-sibling::span")
	WebElement val_UniqueCodeDefinition;

	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]")
	WebElement lbl_DocumentBaseCode;

	@FindBy(xpath = "//label[contains(text(),'Document Base Code')]/following-sibling::span")
	WebElement val_DocumentBaseCode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]")
	WebElement lbl_DocumentUniqueCode;

	@FindBy(xpath = "//label[contains(text(),'Document Unique Code')]/following-sibling::span")
	WebElement val_DocumentUniqueCode;

	@FindBy(xpath = "//label[contains(text(),'Product')]")
	WebElement lbl_Product;

	@FindBy(xpath = "//label[contains(text(),'Product')]/following-sibling::span")
	WebElement val_Product;

	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]")
	WebElement lbl_DocumentVersionNumber;

	@FindBy(xpath = "//label[contains(text(),'Document Version Number')]/following-sibling::span")
	WebElement val_DocumentVersionNumber;

	@FindBy(xpath = "//label[contains(text(),'Remarks / Reasons')]")
	WebElement lbl_Remark_sReason_s;

	@FindBy(xpath = "//label[contains(text(),'Remarks / Reasons')]/following-sibling::span")
	WebElement val_Remark_sReason_s;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[1]")
	WebElement lbl_Department_InAT_Table;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[2]")
	WebElement lbl_NoOfCopies_InAT_Table;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[3]")
	WebElement lbl_AllowToView_InAT_Table;

	@FindBy(xpath = "(//table[@class='table']/child::thead/following::tbody/tr)[1]/child::td[1]")
	WebElement val_Department_InAT_Table;

	@FindBy(xpath = "(//table[@class='table']/child::thead/following::tbody/tr)[1]/child::td[2]")
	WebElement val_NoOfCopies_InAT_Table;

	@FindBy(xpath = "(//table[@class='table']/child::thead/following::tbody/tr)[1]/child::td[3]")
	WebElement val_AllowToView_InAT_Table;

	@FindBy(xpath = "//label[contains(text(),'Page Size')]")
	WebElement lbl_PageSize;

	@FindBy(xpath = "//label[contains(text(),'Page Size')]/following-sibling::span")
	WebElement val_PageSize;

	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]")
	WebElement lbl_WorkFlowAT;

	@FindBy(xpath = "//label[contains(text(),'WorkFlow')]/following-sibling::span")
	WebElement val_WorkFlowAT;

	@FindBy(xpath = "//label[contains(text(),'Format')]")
	WebElement lbl_Format;

	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a")
	WebElement hyperLink_Format;// click

	@FindBy(xpath = "//label[contains(text(),'External Document')]")
	WebElement lbl_ExternalDocument;

	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a")
	WebElement hyperLink_ExternalDocument;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]")
	WebElement lbl_DocumentWriterTask_eSignedBy;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed By')]/following-sibling::span")
	WebElement val_DocumentWriterTask_eSignedBy;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]")
	WebElement lbl_DocumentWriterTask_eSignedOn;

	@FindBy(xpath = "//label[contains(text(),'Document Writer Task e-Signed On')]/following-sibling::span")
	WebElement val_DocumentWriterTask_eSignedOn;

	// Elements for Complete Audit trails at preparation Registration

	@FindBy(xpath = "(//div[@class='audit-revision-region-main'])[1]")
	WebElement lbl_CompleteATSubHeading_1;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main'])[2]")
	WebElement lbl_CompleteATSubHeading_2;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main'])[3]")
	WebElement lbl_CompleteATSubHeading_3;

	@FindBy(xpath = "//span[text()='Document Publish']")
	WebElement lbl_CompleteATSubHeadingPublish;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main'])[4]")
	WebElement lbl_CompleteATSubHeading_4;

	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[3]")
	WebElement lbl_DocumentTitle;

	@FindBy(xpath = "(//label[contains(text(),'Document Title')])[3]/following-sibling::span")
	WebElement val_DocumentTitle;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[3]")
	WebElement lbl_UniqueCode;

	@FindBy(xpath = "(//label[contains(text(),'Unique Code')])[3]/following-sibling::span")
	WebElement val_UniqueCode;

	@FindBy(xpath = "(//label[contains(text(),'Revision/Change Details')])")
	WebElement lbl_RevisionChangeDetails;

	@FindBy(xpath = "(//label[contains(text(),'Revision/Change Details')])/following-sibling::span")
	WebElement val_RevisionChangeDetails;

	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])")
	WebElement lbl_DistributionDepartments;

	@FindBy(xpath = "(//label[contains(text(),'Distribution - Departments')])/following-sibling::span")
	WebElement val_DistributionDepartments;

//	publish stage complete audit trails elements

	@FindBy(xpath = "(//div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement val_DocumentTypePublish;

	@FindBy(xpath = "(//div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Unique Code')]/following-sibling::span")
	WebElement val_UniqueCodePublish;

	@FindBy(xpath = "(//div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Document Title')]/following-sibling::span")
	WebElement val_DocumentTitlePublish;

	@FindBy(xpath = "	(//div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Version Number')]/following-sibling::span")
	WebElement val_VersionNumberPublish;

	@FindBy(xpath = "(//div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Effective From')]/following-sibling::span")
	WebElement val_EffectiveFromDatePublish;

	@FindBy(xpath = "(//div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Review Required')]/following-sibling::span")
	WebElement val_ReviewRequiredPublish;

	@FindBy(xpath = "(//div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Review Before')]/following-sibling::span")
	WebElement val_ReviewBeforeDatePublish;

	@FindBy(xpath = "(//div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Auto Publish Associated Document(s) with Same Effective Date, Review Date (If Required)')]/following-sibling::span")
	WebElement val_AutoPublishAssociateDocPublish;

	@FindBy(xpath = "(// div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Auto Distribute/Auto Print Request After Publish')]/following-sibling::span")
	WebElement val_PrintRequestAfterPublish;

	@FindBy(xpath = "(// div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Distribution - Departments')]/following-sibling::span")
	WebElement val_DistributionDepartmentsPublish;

	@FindBy(xpath = "(// div[@data-title='Initiator'])[3]/descendant::label[contains(text(),'Print Reason')]/following-sibling::span")
	WebElement val_PrintReasonPublish;

	@FindBy(xpath = "//input[@id='PreviewBtn']")
	WebElement preview_ButtonAtPublish;

	// Final Status labels for all complete AT and Audit Trails

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[1]")
	WebElement lbl_FinalStatus_1;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[2]")
	WebElement lbl_FinalStatus_2;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[3]")
	WebElement lbl_FinalStatus_3;

	// Events Status labels for all complete AT and Audit Trails

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[1]")
	WebElement lbl_Events_1;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[2]")
	WebElement lbl_Events_2;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[3]")
	WebElement lbl_Events_3;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[1]")
	WebElement lbl_ValNoOfApprovalRequird1_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[1]")
	WebElement lbl_ValNoOfApprovalCompleted0_1;

	// -----------------Label initiated---------------------------------------------

	@FindBy(xpath = "//p[@id='status-message-1-0']")
	WebElement lblInitiated_1;

	// p[@id='status-message-1-0']

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]")
	WebElement lblInitiated_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]")
	WebElement lblInitiated_3;

	// ---------------------User initiator-----------------------

	@FindBy(xpath = "//p[@id='approve-name-1-0']")
	WebElement val_Initiator_User_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[1]")
	WebElement val_Initiator_User_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[1]")
	WebElement val_Initiator_User_3;

	// -------------------- Date and Time Initiated ------------------

	@FindBy(xpath = "//p[@id='approve-date-1-0']")
	WebElement val_Initiated_Date_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[2]")
	WebElement val_Initiated_Date_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[2]")
	WebElement val_Initiated_Date_3;

	// ---------------label remarks reasons initiated ---------------

	@FindBy(xpath = "//span[@id='event-text-1-0']")
	WebElement lblRemarks_Initiate_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::span")
	WebElement lblRemarks_Initiate_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::span")
	WebElement lblRemarks_Initiate_3;

	// ---------Initiated Remarks Value-------------------

	@FindBy(xpath = "//p[@id='progress-reports-1-0']")
	WebElement val_Initiated_Remarks_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[3]")
	WebElement val_Initiated_Remarks_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[3]")
	WebElement val_Initiated_Remarks_3;

	// ---------------------User Approved-----------------------

	@FindBy(xpath = "(// p[@class='status-message' and text()='Approved'])[2]")
	WebElement lblApproved_2;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Approved'])[3]")
	WebElement lblApproved_3;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Approved'])[1]")
	WebElement lblApproved_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[1]")
	WebElement val_Approved_User_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[1]")
	WebElement val_Approved_User_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[1]")
	WebElement val_Approved_User_3;

	// -------------------- Date and Time Approved------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[2]")
	WebElement val_Approved_Date_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[2]")
	WebElement val_Approved_Date_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[2]")
	WebElement val_Approved_Date_3;

	// ---------------label remarks reasons Approved ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::span")
	WebElement lblRemarks_Approved_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::span")
	WebElement lblRemarks_Approved_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::span")
	WebElement lblRemarks_Approved_3;

	// ---------Returned Remarks Value-------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[3]")
	WebElement val_Approved_Remarks_3;

	// -----------------Label Returned---------------------------------------------

	@FindBy(xpath = "(// p[@class='status-message' and text()='Returned'])[1]")
	WebElement lblReturned_1;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Returned'])[2]")
	WebElement lblReturned_2;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Returned'])[3]")
	WebElement lblReturned_3;

	// ---------------------User Returned-----------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[1]/following-sibling::p[1]")
	WebElement val_Returned_User_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[2]/following-sibling::p[1]")
	WebElement val_Returned_User_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[3]/following-sibling::p[1]")
	WebElement val_Returned_User_3;

	// -------------------- Date and Time Returned------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[1]/following-sibling::p[2]")
	WebElement val_Returned_Date_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[2]/following-sibling::p[2]")
	WebElement val_Returned_Date_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[3]/following-sibling::p[2]")
	WebElement val_Returned_Date_3;

	// ---------------label remarks reasons Returned ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[1]/following-sibling::span")
	WebElement lblRemarks_Returned_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[2]/following-sibling::span")
	WebElement lblRemarks_Returned_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[3]/following-sibling::span")
	WebElement lblRemarks_Returned_3;

	// ---------Returned Remarks Value-------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[1]/following-sibling::p[3]")
	WebElement val_Returned_Remarks_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[2]/following-sibling::p[3]")
	WebElement val_Returned_Remarks_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Returned'])[3]/following-sibling::p[3]")
	WebElement val_Returned_Remarks_3;

	// -----------------Label Re-Initiation-----------------

	@FindBy(xpath = "(// p[@class='status-message' and text()='Re-Initiated'])[1]")
	WebElement lblRe_Initiation_1;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Re-Initiated'])[2]")
	WebElement lblRe_Initiation_2;

	@FindBy(xpath = "(// p[@class='status-message' and text()='Re-Initiated'])[3]")
	WebElement lblRe_Initiation_3;

	// ---------------------User Re-Initiation-----------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[1]/following-sibling::p[1]")
	WebElement val_Re_Initiation_User_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[2]/following-sibling::p[1]")
	WebElement val_Re_Initiation_User_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[3]/following-sibling::p[1]")
	WebElement val_Re_Initiation_User_3;

	// -------------------- Date and Time Re-Initiation------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[1]/following-sibling::p[2]")
	WebElement val_Re_Initiation_Date_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[2]/following-sibling::p[2]")
	WebElement val_Re_Initiation_Date_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[3]/following-sibling::p[2]")
	WebElement val_Re_Initiation_Date_3;

	// ---------------label remarks reasons Re-Initiation ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[1]/following-sibling::span")
	WebElement lblRemarks_Re_Initiation_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[2]/following-sibling::span")
	WebElement lblRemarks_Re_Initiation_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[3]/following-sibling::span")
	WebElement lblRemarks_Re_Initiation_3;

	// ---------Re-Initiation Remarks Value-------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[1]/following-sibling::p[3]")
	WebElement val_Re_Initiation_Remarks_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[2]/following-sibling::p[3]")
	WebElement val_Re_Initiation_Remarks_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Re-Initiated'])[3]/following-sibling::p[3]")
	WebElement val_Re_Initiation_Remarks_3;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[2]")
	WebElement lbl_ValNoOfApprovalRequird1_2;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[3]")
	WebElement lbl_ValNoOfApprovalRequird1_3;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[2]")
	WebElement lbl_ValNoOfApprovalCompleted0_2;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[3]")
	WebElement lbl_ValNoOfApprovalCompleted0_3;

	// --Margins Elemnets for audit Trails
	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]")
	WebElement lbl_HeadingMargins;// Hightlight Table Heading

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[1]/td[1]")
	WebElement marginTop;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[1]/td[2]")
	WebElement marginTop_Val; // Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[1]/td[3]")
	WebElement marginBottom;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[1]/td[4]")
	WebElement marginBottom_Val;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[2]/td[1]")
	WebElement margin_Left;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[2]/td[2]")
	WebElement marginLeft_Val;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[2]/td[3]")
	WebElement marginRight;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[2]/td[4]")
	WebElement marginRight_Val;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[3]/td[1]")
	WebElement margin_HeaderFromTop;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[3]/td[2]")
	WebElement Margin_HeaderFromTop_Val;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[3]/td[3]")
	WebElement Margin_FooterFromBottom;// Hightlight

	@FindBy(xpath = "//label[contains(text(),'Margins (Inches):')]/../descendant::tr[3]/td[4]")
	WebElement Margin_FooterFromBottom_Val;// Hightlight
//	------------------------------------------------------------------

	public void verify100MBDocumentPreviewatView_Print(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiqIcon);

//		highLightElement(driver, docsiqIcon, "docsiQIcon", test);
		TimeUtil.mediumWait();
		click2(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document managerMenu");

		click3(transactionMenu, CommonStrings.TransactionMenu_DSC.getValue(),
				CommonStrings.TransactionMenu_AC.getValue(), CommonStrings.TransactionMenu_AR.getValue(),
				"Transaction Menu");

		TimeUtil.shortWait();
		click3(view_PrintSubMenu, CommonStrings.MyTaskMenu_DSC.getValue(), CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "Mytasks menu");

		switchToBodyFrame(driver);
		TimeUtil.shortWait();

		// -------------------------------------------------

		if (testClassName.equals("VerificationOf50MBDocumentPreviewatView_PrintAt310_TestCase")) {
			TimeUtil.shortWait();
			click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(),
					CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
					CommonStrings.searchByDropdown_String.getValue());
			click3(ddSelect_Document_Unique_Code, "'Document Unique Code' Options.",
					"'Document Unique Code' Menus should be clicked.", "'Document Unique Code' Menu",
					"Document Unique Code");
			sendKeys(txtBoxDocumentUniqueCode, "Enter with valid 'Document Unique Code'",
					testData.get("documentUniqueCode").trim(), "Should be Enter with valid 'Document Unique Code'",
					"'Document Unique Code' .</div>" + "</div>" + "<div><b>*</b> " + "getting required record",
					"Document Unique Code");
			click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		} else if (testClassName.equals("VerificationOf100MBDocumentPreviewatView_PrintAt320_TestCase")) {
			TimeUtil.shortWait();
			click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(),
					CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
					CommonStrings.searchByDropdown_String.getValue());
			click3(ddSelect_Document_Unique_Code, "'Document Unique Code' Options.",
					"'Document Unique Code' Menus should be clicked.", "'Document Unique Code' Menu",
					"Document Unique Code");
			sendKeys(txtBoxDocumentUniqueCode, "Enter with valid 'Document Unique Code'",
					testData.get("documentUniqueCode").trim(), "Should be Enter with valid 'Document Unique Code'",
					"'Document Unique Code' .</div>" + "</div>" + "<div><b>*</b> " + "getting required record",
					"Document Unique Code");
			click3(btnApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			highLightElement(driver, displayedRecord_1, "displayedRecord_1", test);
		}

		TimeUtil.shortWait();
		if (testClassName.equals("VerificationOf50MBDocumentPreviewatView_PrintAt310_TestCase")) {
			// ---------Print View For 50MB Epiq310 Test Build--------
			click3(icon_PrintView, "'print/view' icon", "'print/view' icon should be clicked." + "<div><b>*</b> "
					+ "Complete document preview should be appear by opening new document preview window with necessary hyperlink.",
					"'print/view' icon is clicked." + "<div><b>*</b> "
							+ "Complete document preview is appeared by opening new document preview with necessary hyperlink.",
					"'print/view' icon");

			driver.switchTo().frame(0);
			TimeUtil.longwait();
			TimeUtil.longwait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			click3(printViewCloseButton, "Close External Document", "Close External Document",
					"Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
			TimeUtil.shortWait();

		} else if (testClassName.equals("VerificationOf100MBDocumentPreviewatView_PrintAt320_TestCase")) {
			// ---------Print View For 100MB Epiq320 Test Build------
			click3(icon_PrintView, "'print/view' icon", "'print/view' icon should be clicked." + "<div><b>*</b> "
					+ "Complete document preview should be appear by opening new document preview window with necessary hyperlink.",
					"'print/view' icon is clicked." + "<div><b>*</b> "
							+ "Complete document preview is appeared by opening new document preview with necessary hyperlink.",
					"'print/view' icon");

			driver.switchTo().frame(0);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.longwait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.shortWait();
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			click3(printViewCloseButton, "Close External Document", "Close External Document",
					"Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
			TimeUtil.shortWait();
		}

		// --Complete Audit Trails--------------------------------------------
		TimeUtil.mediumWait();
		waitForElementVisibile(icon_CompleteAuditTrails);
		click3(icon_CompleteAuditTrails,
				"Click 'View' hyperlink under'Complete Audit Trails' column of 'Main Document'.",
				"'Audit Trails'and screen should be displayed.<div><b>*</b> the 'No. of Approvals Required' should be read as '1' and 'No. of Approvals Completed' should be read as '0'.",
				" Audit Trails'and screen is displayed.<div><b>*</b>, the 'No. of Approvals Required' is read as '1' and 'No. of Approvals Completed' is read as '0'.",
				"View hyperlink");
		highLightElement(driver, lbl_Heading_CompleteAuditTrails, "lbl_Heading_CompleteAuditTrails", test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_CompleteATSubHeading_1, "lbl_CompleteATSubHeading_1", test);

		scrollToViewElement(linkFormat);
		click3(linkFormat, "Link Format", "Link Format should be clicked", "Link Format", "Link Format");
		TimeUtil.shortWait();
		click3(btnFormatPreviewClose, "Format preview close button", "Format preview close button should be clicked",
				"Format preview close button", "close button");
		TimeUtil.shortWait();
		if (testClassName.equals("VerificationOf50MBDocumentPreviewatView_PrintAt310_TestCase")) {
			// External Preview for Epiq310 TestBuild for 50MB file
			scrollToViewElement(link_ExternalDocument);
			click3(link_ExternalDocument, "Preview document button",
					"'Preview' of the document should be clicked and display with changes made.",
					"'Preview' of the document and displayed with changes made.", "Document preview");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);

			TimeUtil.longwait();
			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
							+ "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			click3(btnPreview_CloseExternalDocument, "Close External Document",
					"Close External Document should be clicked", "Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);

		} else if (testClassName.equals("VerificationOf100MBDocumentPreviewatView_PrintAt320_TestCase")) {
			// External Preview for Epiq310 TestBuild for 100MB file
			scrollToViewElement(link_ExternalDocument);
			click3(link_ExternalDocument, "Preview document button",
					"'Preview' of the document should be clicked and display with changes made.",
					"'Preview' of the document and displayed with changes made.", "Document preview");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
							+ "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			click3(btnPreview_CloseExternalDocument, "Close External Document",
					"Close External Document should be clicked", "Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
		}

		// Event section at preparation registration

		scrollToViewElement(lbl_FinalStatus_2);
		if (testClassName.equals("VerificationOf50MBDocumentPreviewatView_PrintAt310_TestCase")) {
			// Publish document preview for 50MB Epiq310 TestBuild---
			scrollToViewElement(preview_ButtonAtPublish);
			TimeUtil.shortWait();
			click3(preview_ButtonAtPublish, "Preview document button",
					"'Preview' of the document should be clicked and display with changes made.",
					"'Preview' of the document and displayed with changes made.", "Document preview");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
							+ "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			click3(btnPreview_CloseExternalDocument, "Close External Document",
					"Close External Document should be clicked", "Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();

		} else if (testClassName.equals("VerificationOf100MBDocumentPreviewatView_PrintAt320_TestCase")) {
			// Publish document preview for 100MB Epiq320 TestBuild---
			scrollToViewElement(preview_ButtonAtPublish);
			TimeUtil.shortWait();
			click3(preview_ButtonAtPublish, "Preview document button",
					"'Preview' of the document should be clicked and display with changes made.",
					"'Preview' of the document and displayed with changes made.", "Document preview");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.longwait();
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			click3(hyperLinkInsideMainDocPreviewApprovalAudit, "Main document preview",
					"Main document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
							+ "document Preview should appeared",
					"Main document preview .</div>" + "</div>" + "<div><b>*</b>" + "document Preview is appeared",
					"Main Docuemnt preview");
			TimeUtil.longwait();
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor100MB();
			scrollUpMethodUsingFor100MB();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			click3(hyperLink_ChangeHistoryPreviewApprovalAudit, "change history document preview",
					"change history document preview  should be clicked.</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview should appeared",
					"change history document preview .</div>" + "</div>" + "<div><b>*</b>"
							+ "change history document Preview is appeared",
					"change history docuemnt preview");
			TimeUtil.mediumWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			driver.switchTo().parentFrame();
			click3(btnPreview_CloseExternalDocument, "Close External Document",
					"Close External Document should be clicked", "Close External Document", "Close button");
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
			TimeUtil.mediumWait();
		}

		for (int i = 1; i <= 1; i++) {
			List<WebElement> PrintreqElements = driver
					.findElements(By.xpath("//div[@id='ListTab_wrapper']/descendant::tbody/descendant::td"));

			if (!PrintreqElements.isEmpty()) {

				int j;

				for (j = 1; j <= PrintreqElements.size(); j++) {

					System.out.println("Names of PrintRequestValues:");
					for (WebElement element : PrintreqElements) {
						System.out.println(element.getText());
					}
					System.out.println(PrintreqElements.size());
					WebElement printReqEle = driver.findElement(
							By.xpath("//div[@id='ListTab_wrapper']/descendant::tbody/descendant::td[" + j + "]"));

					highLightElement(driver, printReqEle, "printReqEle", test);
				}
			}
		}

		TimeUtil.shortWait();
		List<WebElement> noOfHyperlinks = driver.findElements(By.tagName("a"));
		int NumberOfHyperLinks = noOfHyperlinks.size();
		System.out.println("No Of Links:-" + NumberOfHyperLinks);
		for (WebElement ele : noOfHyperlinks) {
			System.out.println("Link Url:-" + ele.getText());
		}

		scrollToViewElement(backButton);
		TimeUtil.shortWait();
		highLightElement(driver, backButton, "backButton", test);
		TimeUtil.mediumWait();
		click3(backButton, "'Back' button", "'Back' button should be clicked.", "'Back' button", "'Back' button");
		TimeUtil.shortWait();
		Actions act = new Actions(driver);
		act.moveToElement(backButton).build().perform();
		TimeUtil.mediumWait();

	}

}
