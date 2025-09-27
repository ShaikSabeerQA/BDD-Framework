package com.Automation.Pages.DocumentInitaitialRevisionCorrectionFlows_310;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.ADCR_Complete_End_To_End_Flow.ADCR_PreparationRequest_E2E;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

public class CFTTask_310V extends ActionEngine {

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;
	// my task element
//	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
//	WebElement eleMyTask;

	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement myTaskMenu;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement lblMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement lblDocTasks;

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	// search by label
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//li[text()='Doc. Unique Code']")
	WebElement ddAppDocUniqCode;

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;
	// ---------------------------Task type mapping--------------------------------

	@FindBy(xpath = "//button[@class='btn btn-link cftmodal']")
	WebElement hyperlink_WorkAllocation;

	@FindBy(xpath = "//span[@id='select2-WrkTypeDDl-container']")
	WebElement workTypeDropdown;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement workType_SrchTxtBx;

	@FindBy(xpath = "//ul[@id='select2-WrkTypeDDl-results']/child::li")
	WebElement workType_Option;

	@FindBy(xpath = "//button[@id='btnModal_EformIssuance_Eform']")
	WebElement addItem_ActivityDetailsFrom;

	@FindBy(xpath = "//span[@id='EformIssuance_EformbtnClientSearch']")
	WebElement srchThisPg_ActivityDetailsFrom;

	@FindBy(xpath = "//div[@id='eformListTab_filter']/child::label/child::input")
	WebElement srchThisPgTxtBx_ActivityDetailsFrom;

	@FindBy(xpath = "//span[@id='EformIssuance_EformbtnAdvSearch']")
	WebElement advncdSrch_ActivityDetailsFrom;

	@FindBy(xpath = "//span[@id='select2-EformIssuance_Eform_selectDdl-container']")
	WebElement searchByDropDown_ActivityDetailsFrom;

	@FindBy(xpath = "//ul[@id='select2-EformIssuance_Eform_selectDdl-results']/child::li[1]")
	WebElement option_ActivityDetailsFrom;

	@FindBy(xpath = "//ul[@id='select2-EformIssuance_Eform_selectDdl-results']/child::li[2]")
	WebElement option_Review_Approval_Workflow;

	@FindBy(xpath = "//input[@id='EformIssuance_Eform_FindTxt']")
	WebElement findTextBox_ActivityDetailsFrom;

	@FindBy(xpath = "//input[@id='EformIssuance_Eform_DisplayBtn']")
	WebElement applyBtn_ActivityDetailsFrom;

	@FindBy(xpath = "//table[@id='eformListTab']/descendant::button[@class='btn btn-link']")
	WebElement hyperlink_Review_Approval_Workflow;

	@FindBy(xpath = "//span[@id='WorkFlowDetCloseBtn']")
	WebElement closeIcon_workFlowDetails;
	
	@FindBy(xpath = "//button[@id='UserGroupDetcancelBtn']")
	WebElement closeIcon_CFTworkFlowDetails;

	@FindBy(xpath = "//div[@id='eformListTab_wrapper']/descendant::td/child::input")
	WebElement radioBtn_ActivityDetailsFrom;

	@FindBy(xpath = "//button[@id='EformIssuance_Eform_selectBtn']")
	WebElement addBtn_ActivityDetailsFrom;

	@FindBy(xpath = "//input[@id='WrkAllType_2']/following-sibling::label")
	WebElement radioBtn_AssignToGroup;

	@FindBy(xpath = "//button[@id='btnModal_EformIssuance_InchargeGrp']")
	WebElement inchargeGroup_AddItemButton;

	@FindBy(xpath = "//span[@id='EformIssuance_InchargeGrpbtnClientSearch']")
	WebElement srchThisPageIcon_inchargeGroup;

	@FindBy(xpath = "//div[@id='EformIssuance_InchargeGrpUserDetListTab_filter']/child::label/child::input")
	WebElement srchThisPageTxtBx_inchargeGroup;

	@FindBy(xpath = "//span[@id='EformIssuance_InchargeGrpbtnAdvSearch']")
	WebElement advancedSrchIcon_inchargeGroup;

	@FindBy(xpath = "//span[@id='select2-EformIssuance_InchargeGrp_selectDdl-container']")
	WebElement searchByDropdown_inchargeGroup;

	@FindBy(xpath = "//ul[@id='select2-EformIssuance_InchargeGrp_selectDdl-results']/child::li[1]")
	WebElement optionUniqCode_inchargeGroup;

	@FindBy(xpath = "//ul[@id='select2-EformIssuance_InchargeGrp_selectDdl-results']/child::li[2]")
	WebElement optionName_inchargeGroup;

	@FindBy(xpath = "//input[@id='EformIssuance_InchargeGrp_FindTxt']")
	WebElement findTxtBx_inchargeGroup;

	@FindBy(xpath = "//input[@id='EformIssuance_InchargeGrp_DisplayBtn']")
	WebElement applyBtn_inchargeGroup;

	@FindBy(xpath = "//div[@id='modalBody_EformIssuance_InchargeGrp']/descendant::a[@id='UserGrpDetBtn_0']")
	WebElement hyperlinkUserGrp_inchargeGroup;
	
	@FindBy(xpath = "//a[@id='UserGrpDetBtn_0']")
	WebElement hyperlinkCFTUserGrp_inchargeGroup;

	// input[@name='recordSelection']/following-sibling::a[@id='UserGrpDetBtn_0']
	@FindBy(xpath = "//span[@id='UserGroupDetCloseBtn']")
	WebElement closeIcon_inchargeGroup;
	
	@FindBy(xpath = "//div[@id='EformIssuance_InchargeGrpUserDetListTab_wrapper']/descendant::a[@id='UserGrpDetBtn_0']/preceding-sibling::input")
	WebElement radioBtn_inchargeGroup;

	@FindBy(xpath = "//button[@id='EformIssuance_InchargeGrp_selectBtn']")
	WebElement addButton_inchargeGroup;

	@FindBy(xpath = "//button[@id='EformIssuance_StartDate_btn']")
	WebElement calenderIcon_StartDate;

	@FindBy(xpath = "(//div[@class='ranges']/ul/li[2])[1]")
	WebElement btnYesterday_StartDateCalender;

	@FindBy(xpath = "(//div[@class='ranges']/ul/li[1])[1]")
	WebElement btnToday_StartDateCalender;

	@FindBy(xpath = "//button[@id='EformIssuance_TargetDate_btn']")
	WebElement calenderIcon_TargetDate;

	@FindBy(xpath = "(//div[@class='ranges']/ul/li[2])[2]")
	WebElement yesterday_TargetDate;

	@FindBy(xpath = "(//div[@class='ranges']/ul/li[1])[2]")
	WebElement today_TargetDate;

	@FindBy(xpath = "//textarea[@id='EformIssuance_WorkItemDesc']")
	WebElement workDescription_TextBx;

	@FindBy(xpath = "//input[@id='btnConfirm']")
	WebElement submitButton_WorkAllocation;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

//value fromat approval
	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a")
	WebElement valFormatApproval;
	//
	@FindBy(id = "FormatPreviewCloseBtn")
	WebElement btnCrossFormat;
	// -------------------------work allocation initiation and
	// approval--------------------------

	@FindBy(xpath = "//span[@title='CFT TASK_AT Initiation']")
	WebElement CFTInitiation_dashboard;

	@FindBy(xpath = "//span[@title='CFT TASK_AT Approval']")
	WebElement CFTApproval_dashboard;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement searchThisPgIcon_workAllocationInitiaton;

	@FindBy(xpath = "//input[@placeholder='Search This Page']")
	WebElement searchThisPgTxtBx_workAllocationInitiaton;

	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement advancedSrch_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[1]")
	WebElement topRecords250_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[2]")
	WebElement WorkItemId_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[3]")
	WebElement reviewORApproval_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[4]")
	WebElement targetDate_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[5]")
	WebElement uniqueCode_workAllocationInitiaton;

	@FindBy(xpath = "//ul[@class='select2-results__options']/child::li[6]")
	WebElement title_workAllocationInitiaton;

	@FindBy(xpath = "//input[@id='SrhWorkItemId']")
	WebElement workItemID_TextBox;

	@FindBy(xpath = "//input[@id='SrhWorkFlowUcode']")
	WebElement reviewORApproval_LikeTextBox;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement uniqCode_TextBox;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement title_TextBox;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement applyButton;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::tr[2]/td[2]")
	WebElement getWorkDescription;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::tr[2]/td[4]")
	WebElement getTitle;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::tr[2]/td[6]")
	WebElement getTargetDate;

	@FindBy(xpath = "//a[text()='View / Comments']")
	WebElement externalDocument_HyperLink;

	@FindBy(xpath = "//div[@class='table-responsive left-navgation']/descendant::tr[3]/td[1]/a")
	WebElement mainDocHyperlink;

	@FindBy(xpath = "//div[@class='table-responsive left-navgation']/descendant::tr[5]/td[1]/a")
	WebElement associate1_DocHyperLink;

	@FindBy(xpath = "//div[@class='table-responsive left-navgation']/descendant::tr[7]/td[1]/a")
	WebElement associate2_DocHyperLink;

	@FindBy(xpath = "//div[@class='table-responsive left-navgation']/descendant::tr[8]/td[1]/a")
	WebElement associate2_ChngHistoryHyperLink;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/section[1]/section[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[1]/div[2]/div[1]/div[11]/div[1]/div[1]/div[1]/span[1]")
	WebElement closeIcon_externalDocument;

	@FindBy(xpath = "//p[text()='Task Details']/parent::div/parent::div/following-sibling::div/descendant::label[1]/following-sibling::div/textarea")
	WebElement textbox_TaskDetails;

	@FindBy(xpath = "(//button[@Id='btnSubmit_1'])[1]")
	WebElement submitButton;

	// apply button
	@FindBy(xpath = "//button[text()='Apply']")
	WebElement btnApplyApp;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Codes

	// Work Item List Screen
	@FindBy(xpath = "//span[@id='select2-SearchType-container']")
	WebElement dropdown_SearchBy;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[text()='Document Unique Code']")
	WebElement documentUniqueCode_searchOption;

	@FindBy(id = "SrhUniqueCode")
	WebElement documentUniqueCode_searchTextBox;

	@FindBy(id = "displayBtn")
	WebElement button_Apply;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr")
	WebElement displayed_Record;

	// CFT Task Registration Screen
	@FindBy(xpath = "//div[@id='MainTRN']/descendant::label[text()='External Document']/following-sibling::div/a")
	WebElement view_DocumentHyperlink;
	
	
	@FindBy(id = "PreviewCloseBtn")
	WebElement btnCloseExternalDocAuditTrails2;

	@FindBy(xpath = "//textarea[@id='CFTDetails1_11']")
	WebElement textArea;

	@FindBy(xpath = "//button[@id='DateSelect_1_btn']")
	WebElement selectDate;

	@FindBy(xpath = "//div[@class='daterangepicker ltr auto-apply show-ranges single openscenter']/child::div/descendant::li[text()='Today']']/child::div/child::ul/li[text()='Today']")
	WebElement selectDateToday;

	@FindBy(xpath = "//div[@class='daterangepicker ltr auto-apply show-ranges single openscenter']/child::div/child::ul/li[text()='Yesterday']")
	WebElement selectDateYesterday;

	// label format
	@FindBy(xpath = "//label[contains(text(),'Format')]")
	WebElement lblFormatAuditTrails;

	// value format
	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a")
	WebElement valFormatAuditTrails;

	// label external document
	@FindBy(xpath = "//label[contains(text(),'External Document')]")
	WebElement lblExternalDocAuditTrails;

	// value external document
	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span/a")
	WebElement valExternalDocAuditTrails;

	@FindBy(id = "btnSubmit_1")
	WebElement button_Submit;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement radiobuttonApprove;

	// Remarks text area

	@FindBy(xpath = "//textarea[@id='Remarks']")
	WebElement textBoxRemarks;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement buttonSubmitt;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDonePopUpRevision;

	// CFT TASK Approval an Audit Trails

	// =====Preparation Audit Trails==========
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docPreparationAuditTrails;

	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0106")
	WebElement docPreparationSubMenu;

	@FindBy(xpath = "//button[@class='btn btn-link']")
	WebElement workItemHyperLink;

	@FindBy(xpath = "//label[text()='External Document']/parent::div/div/a")
	WebElement viewHyperLink;

	@FindBy(id = "WorkItemDetailscancelBtn")
	WebElement workItemAuditTrailsClose;

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[3]/div[1]/div[1]/div[1]/span[1]")
	WebElement btnCloseExternalDocAuditTrails;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement btnCloseAudit;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/parent::tr/parent::thead/following-sibling::tbody/tr[1]/td/a")
	WebElement mainDocHyperLink;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr[2]/child::td[1]")
	WebElement value_AssociatedocUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr[3]/child::td[1]")
	WebElement value_AssociatedocUniqueCode2;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[text()='Doc. Unique Code']")
	WebElement labelAudit_DocumentUniquecode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocAT;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement value_MaindocUniqueCode;

	@FindBy(xpath = "//button[@class='EformIssuance_InchargeGrpAddRemoveBtn btn btn-sm  notselected']")
	WebElement addUserGroup;

	// View/Comments Preview

	@FindBy(xpath = "//input[@id='DocAllowComment_0']/preceding-sibling::a")
	WebElement hyperLink_main;

	@FindBy(xpath = "//input[@id='DocAllowComment_2']/preceding-sibling::a")
	WebElement hyperLink_associate;

	@FindBy(xpath = "//input[@id='DocAllowComment_4']/preceding-sibling::a")
	WebElement hyperLink_associate2;

	// CFT Task Initiation Form Fields ' Dynamically Changing Locators based on
	// configurations'

	@FindBy(xpath = "//textArea[@id='MultiText_11']")
	WebElement multiLineTextBox;

	@FindBy(id = "StartDate_1_btn")
	WebElement calenderSelection;

	@FindBy(xpath = "//div[@id='toast-container']/child::div/child::button")
	WebElement workItemPopup;
	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[text()='External Document']/following-sibling::div/a")
	WebElement viewCFT_DocumentHyperlink;

	public void workAllocation_CFTTask(HashMap<String, String> testData) {
		List<WebElement> workAllocation = driver.findElements(By.xpath("//button[@class='btn btn-link cftmodal']"));

		// Preparation Approver Work Allocation
		try {
			if (workAllocation.isEmpty()) {
				TimeUtil.shortWait();
				waitForElementVisibile(docsiQIcon);
				click2(docsiQIcon, "Click on docs-iq Icon.",
						"<div><b>*</b> Docs-iq icon should be clicked.</div>"
								+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
						"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>",
						"docs-iq Icon");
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
				click2(myTaskMenu, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
						"My Task menu");
				switchToBodyFrame(driver);
				TimeUtil.shortWait();
				click2(lblDocTasks, "Click on Document Task Menu.", CommonStrings.DocumentTaskMenu_AC.getValue(),
						CommonStrings.DocumentTaskMenu_AR.getValue(), "Document Task Menu");
				TimeUtil.shortWait();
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
						"Doc. Unique Code option.</div> "
								+ "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
						"Doc. Unique Code option");
				sendKeys(txtBoxuniqCode, "Enter valid Document unique code into the textbox.", uniqueCode,
						"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
						"Document Unique Code");
				click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
						CommonStrings.ApplyButton_AR.getValue(), "Apply button");
				TimeUtil.shortWait();
				click2(selectingDocument, "Click on Record displayed based on search criteria.",
						"<div><b>*</b> Record displayed based on search criteria should be clicked.</div>"
								+ "<div><b>*</b> Document Preparation Under Approval Documents List screen should be displayed.</div>",
						"Record displayed based on search criteria."
								+ "<div><b>*</b> Document Preparation Under Approval Documents List screen is displayed.</div>",
						"Record appeared based on search criteria");

				TimeUtil.shortWait();

			}

		}

		catch (Exception e) {

			e.printStackTrace();

		}

		// ------------CFT Work Allocation Mapping--------

		TimeUtil.mediumWait();
		click4(hyperlink_WorkAllocation, "<div><b>*</b> Work Item Registration window should be displayed.",
				"<div><b>*</b> Work Item Registration window is displayed.", "Work Allocation Hyperlink");
		TimeUtil.mediumWait();
		TimeUtil.mediumWait();
		WebElement element = driver.findElement(By.xpath("//div[@id='CFTModal']/descendant::iframe"));
		driver.switchTo().frame(element);
		TimeUtil.mediumWait();
		click4(workTypeDropdown, "<div><b>*</b> The options under the dropdown should be displayed.",
				"<div><b>*</b> The options under the dropdown is displayed.", "Work Type Dropdown");
		sendKeys(workType_SrchTxtBx, "Enter valid data into the Work Type search textbox.", testData.get("workType"),
				"<div><b>*</b> Entered data should be displayed in the Work Type search textbox.</div>", "Work Type",
				"Work Type");
		click4(workType_Option, "<div><b>*</b> The selected option should be displayed against the Work Type dropdown.",
				"<div><b>*</b> The selected option is displayed against the Work Type dropdown.",
				"Option based on the search criteria");
		// Activity Details
		click4(addItem_ActivityDetailsFrom, "<div><b>*</b> Activity Details Form List window should be displayed.",
				"<div><b>*</b> Activity Details Form List window is displayed.",
				"Add Item button of Activity Details Form");
		click4(searchByDropDown_ActivityDetailsFrom,
				"<div><b>*</b> The options to search with Activity Details Form and"
						+ " Review/Approval Workflow should be displayed.",
				"<div><b>*</b> The options to search with Activity Details Form and"
						+ " Review/Approval Workflow are displayed.",
				"Search by dropdown");
		click4(option_ActivityDetailsFrom, "", "", "Activity Details Form option");
		sendKeys(findTextBox_ActivityDetailsFrom, "Enter valid data into the Find textbox.",
				testData.get("activtyDetailsFrom"),
				"<div><b>*</b> Entered data should be displayed in the Find textbox.</div>", "Activity Details Form",
				"Activity Details Form");
		click4(applyBtn_ActivityDetailsFrom, "<div><b>*</b> The records based on search criteria should be dislayed.",
				"<div><b>*</b> The records based on search criteria are dislayed.", "Apply button");
		click4(hyperlink_Review_Approval_Workflow, "<div><b>*</b> Workflow Details window should be displayed.",
				"<div><b>*</b> Workflow Details window is displayed.", "Review/Approval Workflow hyperlink");
		click4(closeIcon_workFlowDetails,
				"<div><b>*</b> Workflow Details window should be closed."
						+ "<div><b>*</b> Activity Details Form List window should be displayed.",
				"<div><b>*</b> Workflow Details window is closed."
						+ "<div><b>*</b> Activity Details Form List window is displayed.",
				"Workflow Details window close icon");
		TimeUtil.shortWait();
		click4(radioBtn_ActivityDetailsFrom,
				"<div><b>*</b> The radio button of appeared record should be clicked."
						+ "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> The radio button of appeared record is clicked."
						+ "<div><b>*</b> Add button is enabled.",
				"Radio button of record appeared");
		click4(addBtn_ActivityDetailsFrom,
				"<div><b>*</b> Activity Details Form List window should be closed."
						+ "<div><b>*</b> Work Item Registration screen should be displayed.",
				"<div><b>*</b> Activity Details Form List window is closed."
						+ "<div><b>*</b> Work Item Registration screen is displayed.",
				"Add button");
		click4(radioBtn_AssignToGroup,
				"<div><b>*</b> Incharge Group label along with Add item field should be displayed.",
				"<div><b>*</b> Incharge Group label along with Add item field is displayed.",
				"Assign To Group radio button");
		click4(inchargeGroup_AddItemButton, "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User Group List window is displayed.", "Add item button of Inchare group");
		TimeUtil.shortWait();
		click4(searchByDropdown_inchargeGroup,
				"<div><b>*</b> The options to search with Unique Code and" + " Name should be displayed.",
				"<div><b>*</b> The options to search with Unique Code and" + " Name are displayed.",
				"Search by dropdown");
		click4(optionUniqCode_inchargeGroup, "", "", "Unique Code option");
		sendKeys(findTxtBx_inchargeGroup, "Enter valid data into the Find textbox.",
				testData.get("inchargGroupUniquCode"),
				"<div><b>*</b> Entered data should be displayed in the Find textbox.</div>", "Unique Code",
				"Unique Code");
		click4(applyBtn_inchargeGroup, "<div><b>*</b> The records based on search criteria should be dislayed.",
				"<div><b>*</b> The records based on search criteria are dislayed.", "Apply button");
		click4(hyperlinkCFTUserGrp_inchargeGroup, "<div><b>*</b> User List window should be displayed.",
				"<div><b>*</b> User List window is displayed.", "Incharge Group hyperlink");
		click4(closeIcon_inchargeGroup,
				"<div><b>*</b> User List window should be closed."
						+ "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User List window is closed." + "<div><b>*</b> User Group List window is displayed.",
				"User List window close icon");
//		click4(radioBtn_inchargeGroup,
//				"<div><b>*</b> The radio button of appeared record should be clicked."
//						+ "<div><b>*</b> Add button should be enabled.",
//				"<div><b>*</b> The radio button of appeared record is clicked."
//						+ "<div><b>*</b> Add button is enabled.",
//				"Radio button of record appeared");
		TimeUtil.shortWait();
		click4(addUserGroup, "<div><b>*</b> User Group should be added.", "<div><b>*</b> User Group is selected.",
				"Add button");
		TimeUtil.shortWait();
		click4(addButton_inchargeGroup,
				"<div><b>*</b> User Group List window should be closed."
						+ "<div><b>*</b> Work Item Registration screen should be displayed.",
				"<div><b>*</b> User Group List window is closed."
						+ "<div><b>*</b> Work Item Registration screen is displayed.",
				"Add button");
		TimeUtil.shortWait();
		click4(calenderIcon_StartDate, "<div><b>*</b> Start Date calender should be displayed.",
				"<div><b>*</b> Start Date calender is displayed.", "Start Date Calender Icon");
		click4(btnYesterday_StartDateCalender,
				"</div><div><b>*</b> Date should be selected." + "</div><div><b>*</b> Calender should be closed.",
				"</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.", "Yesterday button");
		click4(calenderIcon_StartDate, "<div><b>*</b> Start Date calender should be displayed.",
				"<div><b>*</b> Start Date calender is displayed.", "Start Date Calender Icon");
		click4(btnToday_StartDateCalender,
				"</div><div><b>*</b> Date should be selected." + "<div><div><b>*</b> Calender should be closed.",
				"</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.", "Today button");
		TimeUtil.shortWait();
		scrollToViewElement(calenderIcon_TargetDate);
		click4(calenderIcon_TargetDate,
				"<div><b>*</b> Target Date calender icon should be clicked."
						+ "</div><div><b>*</b> Target Date calender should be displayed.</div>",
				"</div><div><b>*</b> Target Date calender is displayed.</div>", "Target Date calender Icon");
		click4(yesterday_TargetDate,
				"</div><div><b>*</b> Date should be selected." + "</div><div><b>*</b> Calender should be closed.",
				"</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.", "Yesterday button");
		click4(calenderIcon_TargetDate, "<div><b>*</b> Target Date calender should be displayed.",
				"<div><b>*</b> Target Date calender is displayed.", "Target Date Calender Icon");
		click4(today_TargetDate,
				"</div><div><b>*</b> Date should be selected." + "<div><div><b>*</b> Calender should be closed.",
				"</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.", "Today button");
		TimeUtil.shortWait();
		sendKeys(workDescription_TextBx, "Enter valid data into the Work Description textbox.",
				testData.get("workDescription"),
				"<div><b>*</b> Entered data should be displayed in the Work Description textbox.</div>",
				"Work Description", "Work Description");
		click4(submitButton_WorkAllocation, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");

		E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
				"<div><b>*</b> Work Item Generated Successfully alert should be displayed.",
				"<div><b>*</b> Work Item Generated Successfully alert is displayed.");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(workItemPopup, "<div><b>*</b> Click on WorkItem popup close icon</div>",
				"<div><b>*</b> WorkItem popup close icon should be clicked</div><div><b>*</b> WorkItem popup should be closed</div>",
				"<div><b>*</b> WorkItem popup close icon is clicked</div><div><b>*</b> WorkItem popup is closed</div>",
				"WorkItem Popup Close icon");

	}


	
	public void taskInitiation_CFT(HashMap<String, String> testData, boolean ADCRFlow) throws Throwable {
		 
		if (ADCRFlow) {
			String associateUniqueCode =ADCR_PreparationRequest_E2E.associateUniqueCode;
			uniqueCode = associateUniqueCode;
		}
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu  is displayed.</div>", "docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.",
 
				"<div><b>*</b> Document Manager Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>" + "<div><b>*</b> Transactions"
						+ "</br>" + "menu should be displayed.</div>",
				"Document Manager Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Transactions menu is displayed.</div>",
 
				"Document" + "</br>" + "Manager Menu");
		click2(transMenu, "Click On Transactions Menu.",
				"<div><b>*</b> Transactions Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request menu should be displayed.</div>" + "</br>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request menu is displayed.</div>",
				"Transactions Menu");
		click2(myTaskMenu, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		//switchToBodyFrame(driver);
		//Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		click4(CFTInitiation_dashboard, "<div><b>*</b> Work Item List screen should be displayed.",
				"<div><b>*</b> Work Item List screen should be displayed.", "Work Allocation Initiation menu");
		TimeUtil.mediumWait();
		click2(dropdown_SearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Workitem ID, Review/Approval Workflow, Target Date, Doc. Unique Code, Doc. Title should be displayed"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Workitem ID, Review/Approval Workflow, Target Date, Doc. Unique Code, Doc. Title should be displayed"
						+ " are displayed.</div>",
				"Search By Dropdown");
		TimeUtil.shortWait();
		// Main Document Work Item
		click2(documentUniqueCode_searchOption, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
		TimeUtil.shortWait();
	//	System.out.println("Main Doc Unique Code: " + uniqueCode);
		sendKeys(documentUniqueCode_searchTextBox, "Enter valid Document unique code into the textbox.", uniqueCode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		click3(button_Apply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		waitForElementVisibile(displayed_Record);
		click2(displayed_Record, "Click on workitem id value.",
				"<div><b>*</b> '<CFT Task> Registration Initiation' screen should be displayed.</div>",
				"<div><b>*</b> '<CFT Task> Registration Initiation' screen is displayed.</div>", "Workitem id");
		TimeUtil.mediumWait();
 
		// Work item Registration initiation screen
		click2(view_DocumentHyperlink, "Click on Hyperlink of External Document.",
				"<div><b>*</b> Hyperlink of External Document Should be clicked.</div>"
						+ "<div><b>*</b> Document Preview should be displayed.</div>",
				"Hyperlink of External Document.</div>" + "<div><b>*</b> Document Preview is displayed.</div>",
				"Hyperlink of External Document");
		driver.switchTo().frame(0);
		click2(hyperLink_main, "Click on Hyperlink of main Document.",
				"<div><b>*</b> Hyperlink of main Document Should be clicked.</div>"
						+ "<div><b>*</b> Main Document Preview should be displayed.</div>",
				"Hyperlink of main Document.</div>" + "<div><b>*</b> Main Document Preview is displayed.</div>",
				"Hyperlink of main Document");
		TimeUtil.shortWait();
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		click2(hyperLink_associate, "Click on Hyperlink of associate Document.",
				"<div><b>*</b> Hyperlink of associate Document Should be clicked.</div>"
						+ "<div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Hyperlink of associate Document.</div>"
						+ "<div><b>*</b> Associate Document Preview is displayed.</div>",
				"Hyperlink of associate Document");
		TimeUtil.shortWait();
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
 
		checkIsElemetPresent(hyperLink_associate2);
		if (isElemetPresent) {
			click2(hyperLink_associate2, "Click on Hyperlink of associate Document.",
					"<div><b>*</b> Hyperlink of associate Document Should be clicked.</div>"
							+ "<div><b>*</b> Associate Document Preview should be displayed.</div>",
					"Hyperlink of associate Document.</div>"
							+ "<div><b>*</b> Associate Document Preview is displayed.</div>",
					"Hyperlink of associate Document");
			TimeUtil.shortWait();
			runTimePreviewScrollUpAndDown();
			TimeUtil.shortWait();
		}
 
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click2(btnCloseExternalDocAuditTrails2, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>"
						+ "<div><b>*</b> Document Preparation Registration Re-initiation "
						+ "screen is displayed.</div>",
				"Preview close icon");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		
//		sendKeys(multiLineTextBox, "Enter valid data in the text box", testData.get("CFTData"),
//				"Entered data should be displayed in the text box", "Entered data is displayed in the text box",
//				"Text Area");
		
		sendKeys(multiLineTextBox, "Enter valid data in the text box", testData.get("MultilineTextData"),
				"Entered data should be displayed in the text box", "Entered data is displayed in the text box",
				"Text Area");
		click4(calenderSelection, "<div><b>*</b> Start Date calender should be displayed.",
				"<div><b>*</b> Start Date calender is displayed.", "Start Date Calender Icon");
		click4(btnYesterday_StartDateCalender,
				"</div><div><b>*</b> Date should be selected." + "</div><div><b>*</b> Calender should be closed.",
				"</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.", "Yesterday button");
		click4(calenderSelection, "<div><b>*</b> Start Date calender should be displayed.",
				"<div><b>*</b> Start Date calender is displayed.", "Start Date Calender Icon");
		click4(btnToday_StartDateCalender,
				"</div><div><b>*</b> Date should be selected." + "<div><div><b>*</b> Calender should be closed.",
				"</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.", "Today button");
		TimeUtil.shortWait();
		click2(buttonSubmitt, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Publish Registration Approved along with Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Publish Registration Approved along with Unique Code and Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();
		click2(buttonDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");
 
	}
	

	
	
	public void taskApproval_CFT(HashMap<String, String> testData, boolean ADCRFlow) throws InterruptedException {
		 
		if (ADCRFlow) {
			String associateUniqueCode =ADCR_PreparationRequest_E2E.associateUniqueCode;
			uniqueCode = associateUniqueCode;
		}
 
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
		click2(myTaskMenu, "Click on My Task menu.", CommonStrings.MyTaskMenu_AC.getValue(), "My Task menu.",
				"My Task menu");
		//Document_PreparationRequestFlow_0R1A_310version.MyTaskCondition();
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		waitForElementVisibile(CFTApproval_dashboard);
		scrollToViewElement(CFTApproval_dashboard);
		
		click2(CFTApproval_dashboard, "<div><b>*</b> Click on 'CFT Task Approval' dashboard in my tasks.</div>",
				"<div><b>*</b>'CFT Task Approval' Dashbaord should be clicked.</div>",
				"<div><b>*</b> CFT Task Approval' Dashbaord is clicked.</div>", "CFT Task Dashbaord");
		click2(dropdown_SearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Workitem ID, Review/Approval Workflow, Target Date, Doc. Unique Code, Doc. Title should be displayed"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Workitem ID, Review/Approval Workflow, Target Date, Doc. Unique Code, Doc. Title should be displayed"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(documentUniqueCode_searchOption, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");

		sendKeys(documentUniqueCode_searchTextBox, "Enter valid Document unique code into the textbox.", uniqueCode,
				"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
				"Document Unique Code");
		TimeUtil.mediumWait();click3(button_Apply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		click2(displayed_Record, "Click on workitem id value.",
				"<div><b>*</b> '<CFT Task> Registration Initiation' screen should be displayed.</div>",
				"<div><b>*</b> '<CFT Task> Registration Initiation' screen is displayed.</div>", "Workitem id");
		TimeUtil.shortWait();
		waitForElementVisibile(view_DocumentHyperlink);
		scrollToViewElement(view_DocumentHyperlink);
 
		// Work item Registration approval screen
		click2(view_DocumentHyperlink, "Click on Hyperlink of External Document.",
				"<div><b>*</b> Hyperlink of External Document Should be clicked.</div>"
						+ "<div><b>*</b> Document Preview should be displayed.</div>",
				"Hyperlink of External Document.</div>" + "<div><b>*</b> Document Preview is displayed.</div>",
				"Hyperlink of External Document");
		driver.switchTo().frame(0);
		click2(hyperLink_main, "Click on Hyperlink of main Document.",
				"<div><b>*</b> Hyperlink of main Document Should be clicked.</div>"
						+ "<div><b>*</b> Main Document Preview should be displayed.</div>",
				"Hyperlink of main Document.</div>" + "<div><b>*</b> Main Document Preview is displayed.</div>",
				"Hyperlink of main Document");
		TimeUtil.shortWait();
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		click2(hyperLink_associate, "Click on Hyperlink of associate Document.",
				"<div><b>*</b> Hyperlink of associate Document Should be clicked.</div>"
						+ "<div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Hyperlink of associate Document.</div>"
						+ "<div><b>*</b> Associate Document Preview is displayed.</div>",
				"Hyperlink of associate Document");
		TimeUtil.shortWait();
		runTimePreviewScrollUpAndDown();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.shortWait();
		click2(btnCloseExternalDocAuditTrails2, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked.</div>"
						+ "<div><b>*</b> Document preview should be closed.</div>"
						+ "<div><b>*</b> Document Preparation "
						+ "Registration Re-initiation screen should be displayed.</div>",
				"Preview close icon." + "<div><b>*</b> Document preview is closed.</div>"
						+ "<div><b>*</b> Document Preparation Registration Re-initiation "
						+ "screen is displayed.</div>",
				"Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
				CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		sendKeys(textBoxRemarks,
				"Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
				testData.get("ApproveRemarks"), "Entered value should be displayed for the field.",
				"Entered value is getting displayed for the field.", "'Remark(s)/Reason(s)' field.");
		click2(buttonSubmitt, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("ApproverPWD"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Document Publish Registration Approved along with Unique Code and Done button.</div>",
				"Proceed button.</div>"
						+ "<div><b>*</b> Confirmation Message is displayed as Document Publish Registration Approved along with Unique Code and Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();
		click2(buttonDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");
		switchToDefaultContent(driver);
 
		// CFT Task Audit Trails
		switchToDefaultContent(driver);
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
		click2(docPreparationAuditTrails, "Click on Audit Trails Menu.",
				"<div><b>*</b> Audit Trails Menu should be clicked.</div>"
						+ "<div><b>*</b> List of menus should be displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request Menu should be displayed.",
				"Audit Trails menu" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> Document Preparation Request Menu is displayed.",
				"Audit Trails Menu");
		click2(docPreparationSubMenu, "Click on Document Preparation menu under Audit Trails menu.",
				"<div><b>*</b> Document Preparation menu should be clicked.</div> "
						+ "<div><b>*</b> Document Preparation Document List screen should be displayed.</div>",
				"Document Preparation menu."
						+ "<div><b>*</b> Document Preparation Document List Audit screen is displayed.</div>",
				"Document Preparation menu");
		switchToBodyFrame(driver);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.publishsearchByDropdown_AC.getValue(),
				CommonStrings.publishsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(labelAudit_DocumentUniquecode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique code option should be cliked.</div><div><b>*</b> Uniquecode textbox should be displayed.",
				"Doc. Unique code option.</div><div><b>*</b> Unique Code textbox is displayed.",
				"Doc. Unique Code option");
		if (ADCRFlow) {
			uniqueCode = ADCR_PreparationRequest_E2E.initMainDocUniqueCode;
		}
		sendKeys(txtBoxuniqCode, "Enter valid Unique Code into 'Unique Code'textbox.", uniqueCode,
				"<div><b>*</b> Unique Code should be entered and it should be displayed in a Unique Code textbox.</div>",
				"Unique Code", "Doc. Unique Code Textbox");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(btnRcrdsCountCls, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(selectingDocAT, "Click on Unique Code.",
				"<div><b>*</b> Unique code of the document should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Audit Trails screen should be displayed.</div>",
				"Unique Code of the document."
						+ "<div><b>*</b> Document Preparation Audit Trails screen is displayed.</div>",
				"Unique Code");
		if (!ADCRFlow) {
			click2(value_MaindocUniqueCode, "Click on Unique Code.",
					"<div><b>*</b> Unique code of the document should be clicked.</div>"
							+ "<div><b>*</b> Document Preparation - Audit Trails screen should be displayed along with all the details.</div>",
					"Unique Code of the document."
							+ "<div><b>*</b> Document Preparation Audit Trails screen is displayed along with all the details.</div>",
					"Unique Code value");
			driver.switchTo().frame(0);
			TimeUtil.shortWait();
			scrollToViewElement(valFormatAuditTrails);
			click2(valFormatApproval, "Click on Format hyperlink.",
					"<div><b>*</b> Format hyperlink should be clicked."
							+ "<div><b>*</b> Format Preview window should be displayed.",
					"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			TimeUtil.shortWait();
			click2(btnCrossFormat, "Click on Close icon.",
					"<div><b>*</b> Close icon should be clicked."
							+ "<div><b>*</b> Format Preview window should be closed."
							+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
					"Close icon." + "<div><b>*</b> Format Preview window is closed."
							+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
					"Close icon");
			driver.switchTo().frame(0);
			TimeUtil.mediumWait();
			click2(valExternalDocAuditTrails, "Click on External Document View hyperlink.",
					"<div><b>*</b> External Document View hyperlink should be clicked.</div><div><b>*</b> Document preview should be displayed.</div>",
					"External Document View hyperlink.</div><div><b>*</b> Document preview is displayed.</div>",
					"External Document View hyperlink");
			TimeUtil.mediumWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.shortWait();
			click2(mainDocHyperLink, "Click on Main Document hyperLink.",
					"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
					"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
					"Main Document hyperlink");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
					"Preview close(X) icon");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			driver.switchTo().frame(0);
			scrollToViewElement(workItemHyperLink);
			TimeUtil.shortWait();
			TimeUtil.mediumWait();
			click2(workItemHyperLink, "Click on work item id hyperlink.",
					"<div><b>*</b> Work Item ID should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> WorkItem Audit Trails screen should be displayed.</div>",
					"WorkItem Audit Trails screen is displayed.", "Work Item ID hyperlink");
			click2(workItemAuditTrailsClose, "Click on preview Close(X) icon.",
					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
					"Preview close(X) icon");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			driver.switchTo().frame(0);
			scrollToViewElement(btnCloseAudit);
			click2(btnCloseAudit, "Click on Close icon.",
					"<div><b>*</b> Close icon should be clicked.</div>"
							+ "<div><b>*</b> Screen should redirect to Document Preparation Audit Trails screen.</div>",
					"Close icon."
							+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
					"Close icon");
			
//			TimeUtil.mediumWait();
//			TimeUtil.mediumWait();
//			scrollToViewElement(view_DocumentHyperlink);
//			TimeUtil.mediumWait();
//			TimeUtil.mediumWait();
//			click2(view_DocumentHyperlink, "Click on Hyperlink of External Document.",
//					"<div><b>*</b> Hyperlink of External Document Should be clicked.</div>"
//							+ "<div><b>*</b> Document Preview should be displayed.</div>",
//					"Hyperlink of External Document.</div>" + "<div><b>*</b> Document Preview is displayed.</div>",
//					"Hyperlink of External Document");
//			driver.switchTo().frame(0);
//			click2(hyperLink_main, "Click on Hyperlink of main Document.",
//					"<div><b>*</b> Hyperlink of main Document Should be clicked.</div>"
//							+ "<div><b>*</b> Main Document Preview should be displayed.</div>",
//					"Hyperlink of main Document.</div>" + "<div><b>*</b> Main Document Preview is displayed.</div>",
//					"Hyperlink of main Document");
//			TimeUtil.shortWait();
//			runTimePreviewScrollUpAndDown();
//			TimeUtil.shortWait();
//			click2(hyperLink_associate, "Click on Hyperlink of associate Document.",
//					"<div><b>*</b> Hyperlink of associate Document Should be clicked.</div>"
//							+ "<div><b>*</b> Associate Document Preview should be displayed.</div>",
//					"Hyperlink of associate Document.</div>"
//							+ "<div><b>*</b> Associate Document Preview is displayed.</div>",
//					"Hyperlink of associate Document");
//			TimeUtil.shortWait();
//			runTimePreviewScrollUpAndDown();
//			TimeUtil.shortWait();
//			driver.switchTo().parentFrame();
//			TimeUtil.shortWait();
//			click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
//					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
//					"Preview close(X) icon");
//			driver.switchTo().frame(0);
//			TimeUtil.shortWait();
//			click2(workItemAuditTrailsClose, "Click on preview Close(X) icon.",
//					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
//					"Preview close(X) icon");
//			switchToDefaultContent(driver);
//			switchToBodyFrame(driver);
//			driver.switchTo().frame(0);
//			scrollToViewElement(btnCloseAudit);
//			click2(btnCloseAudit, "Click on Close icon.",
//					"<div><b>*</b> Close icon should be clicked.</div>"
//							+ "<div><b>*</b> Screen should redirect to Document Preparation Audit Trails screen.</div>",
//					"Close icon."
//							+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
//					"Close icon");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
 
			// ===========Associate Document======================//
			click2(value_AssociatedocUniqueCode, "Click on Unique Code.",
					"<div><b>*</b> Unique code of the document should be clicked.</div>"
							+ "<div><b>*</b> Document Preparation - Audit Trails screen should be displayed along with all the details.</div>",
					"Unique Code of the document."
							+ "<div><b>*</b> Document Preparation Audit Trails screen is displayed along with all the details.</div>",
					"Unique Code value");
			driver.switchTo().frame(0);
			TimeUtil.shortWait();
			scrollToViewElement(valFormatAuditTrails);
			click2(valFormatApproval, "Click on Format hyperlink.",
					"<div><b>*</b> Format hyperlink should be clicked."
							+ "<div><b>*</b> Format Preview window should be displayed.",
					"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			TimeUtil.shortWait();
			click2(btnCrossFormat, "Click on Close icon.",
					"<div><b>*</b> Close icon should be clicked."
							+ "<div><b>*</b> Format Preview window should be closed."
							+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
					"Close icon." + "<div><b>*</b> Format Preview window is closed."
							+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
					"Close icon");
			driver.switchTo().frame(0);
			TimeUtil.mediumWait();
			click2(valExternalDocAuditTrails, "Click on External Document View hyperlink.",
					"<div><b>*</b> External Document View hyperlink should be clicked.</div><div><b>*</b> Document preview should be displayed.</div>",
					"External Document View hyperlink.</div><div><b>*</b> Document preview is displayed.</div>",
					"External Document View hyperlink");
			TimeUtil.mediumWait();
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
			TimeUtil.shortWait();
			click2(mainDocHyperLink, "Click on Associate Document hyperLink.",
					"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document preview should be displayed.</div>",
					"Associate Document hyperlink.</div><div><b>*</b> Associate Document preview is displayed.</div>",
					"Associate Document hyperlink");
			TimeUtil.shortWait();
			scrollDownMethodUsingFor();
			scrollUpMethodUsingFor();
			TimeUtil.shortWait();
			driver.switchTo().parentFrame();
			TimeUtil.mediumWait();
			click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
					"Preview close(X) icon");
//			switchToDefaultContent(driver);
//			switchToBodyFrame(driver);
//			
//			driver.switchTo().frame(0);
//			scrollToViewElement(workItemHyperLink);
//			TimeUtil.shortWait();
//			TimeUtil.mediumWait();
//			click2(workItemHyperLink, "Click on work item id hyperlink.",
//					"<div><b>*</b> Work Item ID should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> WorkItem Audit Trails screen should be displayed.</div>",
//					"WorkItem Audit Trails screen is displayed.", "Work Item ID hyperlink");
//			click2(workItemAuditTrailsClose, "Click on preview Close(X) icon.",
//					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
//					"Preview close(X) icon");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			driver.switchTo().frame(0);
			scrollToViewElement(btnCloseAudit);
			click2(btnCloseAudit, "Click on Close icon.",
					"<div><b>*</b> Close icon should be clicked.</div>"
							+ "<div><b>*</b> Screen should redirect to Document Preparation Audit Trails screen.</div>",
					"Close icon."
							+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
					"Close icon");
//		driver.switchTo().frame(0);
//		scrollToViewElement(workItemHyperLink);
//		TimeUtil.shortWait();
//		click2(workItemHyperLink, "Click on work item id hyperlink.",
//				"<div><b>*</b> Work Item ID should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> WorkItem Audit Trails screen should be displayed.</div>",
//				"WorkItem Audit Trails screen is displayed.", "Work Item ID hyperlink");
//		TimeUtil.mediumWait();
//		scrollToViewElement(viewHyperLink);
//		TimeUtil.shortWait();
//		click2(viewHyperLink, "Click on External Document View hyperlink.",
//				"<div><b>*</b> External Document View hyperlink should be clicked.</div><div><b>*</b> Document preview should be displayed.</div>",
//				"External Document View hyperlink.</div><div><b>*</b> Document preview is displayed.</div>",
//				"External Document View hyperlink");
//		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		TimeUtil.shortWait();
//		click2(mainDocHyperLink, "Click on Main Document hyperLink.",
//				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document preview should be displayed.</div>",
//				"Main Document hyperlink.</div><div><b>*</b> Main Document preview is displayed.</div>",
//				"Main Document hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		TimeUtil.mediumWait();
//			click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
//					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
//					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
//					"Preview close(X) icon");
//			driver.switchTo().frame(0);
//			TimeUtil.shortWait();
//			click2(workItemAuditTrailsClose, "Click on close button.", "<div><b>*</b> Close button should be clicked.",
//					"Close button.</div><div><b>*</b> Close button is closed.</div><div><b>*</b> Preparation audit trails screen is displayed.</div>",
//					"Close button");
//			scrollToViewElement(btnCloseAudit);
//			click2(btnCloseAudit, "Click on Close icon.",
//					"<div><b>*</b> Close icon should be clicked.</div>"
//							+ "<div><b>*</b> Screen should redirect to Document Preparation Audit Trails screen.</div>",
//					"Close icon."
//							+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
//					"Close icon");
//		}
//		
////-----------------------------------For second associate (ADCR flow------------------------)		
//		click2(value_AssociatedocUniqueCode2, "Click on Unique Code.",
//				"<div><b>*</b> Unique code of the document should be clicked.</div>"
//						+ "<div><b>*</b> Document Preparation - Audit Trails screen should be displayed along with all the details.</div>",
//				"Unique Code of the document."
//						+ "<div><b>*</b> Document Preparation Audit Trails screen is displayed along with all the details.</div>",
//				"Unique Code value");
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		scrollToViewElement(valFormatAuditTrails);
//		click2(valFormatApproval, "Click on Format hyperlink.",
//				"<div><b>*</b> Format hyperlink should be clicked."
//						+ "<div><b>*</b> Format Preview window should be displayed.",
//				"Format hyperlink." + "<div><b>*</b> Format Preview window is displayed.", "Format hyperlink");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		TimeUtil.shortWait();
//		click2(btnCrossFormat, "Click on Close icon.",
//				"<div><b>*</b> Close icon should be clicked." + "<div><b>*</b> Format Preview window should be closed."
//						+ "<div><b>*</b> Document Preparation Registration Initiation screen should be displayed.",
//				"Close icon." + "<div><b>*</b> Format Preview window is closed."
//						+ "<div><b>*</b> Document Preparation Registration Initiation screen is displayed",
//				"Close icon");
//		driver.switchTo().frame(0);
//		TimeUtil.mediumWait();
//		click2(valExternalDocAuditTrails, "Click on External Document View hyperlink.",
//				"<div><b>*</b> External Document View hyperlink should be clicked.</div><div><b>*</b> Document preview should be displayed.</div>",
//				"External Document View hyperlink.</div><div><b>*</b> Document preview is displayed.</div>",
//				"External Document View hyperlink");
//		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		TimeUtil.shortWait();
//		click2(mainDocHyperLink, "Click on Associate Document hyperLink.",
//				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document preview should be displayed.</div>",
//				"Associate Document hyperlink.</div><div><b>*</b> Associate Document preview is displayed.</div>",
//				"Associate Document hyperlink");
//		TimeUtil.shortWait();
//		scrollDownMethodUsingFor();
//		scrollUpMethodUsingFor();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		TimeUtil.mediumWait();
//		click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
//				"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
//				"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
//				"Preview close(X) icon");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		driver.switchTo().frame(0);
//		scrollToViewElement(workItemHyperLink);
//		TimeUtil.shortWait();
//		click2(workItemHyperLink, "Click on work item id hyperlink.",
//				"<div><b>*</b> Work Item ID should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> WorkItem Audit Trails screen should be displayed.</div>",
//				"WorkItem Audit Trails screen is displayed.", "Work Item ID hyperlink");
//		TimeUtil.mediumWait();
//		scrollToViewElement(viewCFT_DocumentHyperlink);
//		TimeUtil.mediumWait();
//		click2(viewCFT_DocumentHyperlink, "Click on Hyperlink of External Document.",
//				"<div><b>*</b> Hyperlink of External Document Should be clicked.</div>"
//						+ "<div><b>*</b> Document Preview should be displayed.</div>",
//				"Hyperlink of External Document.</div>" + "<div><b>*</b> Document Preview is displayed.</div>",
//				"Hyperlink of External Document");
//		TimeUtil.mediumWait();
//		driver.switchTo().parentFrame();
//		driver.switchTo().frame(1);
//		TimeUtil.shortWait();
//		click2(hyperLink_main, "Click on Hyperlink of main Document.",
//				"<div><b>*</b> Hyperlink of main Document Should be clicked.</div>"
//						+ "<div><b>*</b> Main Document Preview should be displayed.</div>",
//				"Hyperlink of main Document.</div>" + "<div><b>*</b> Main Document Preview is displayed.</div>",
//				"Hyperlink of main Document");
//		TimeUtil.shortWait();
//		runTimePreviewScrollUpAndDown();
//		TimeUtil.shortWait();
//		driver.switchTo().parentFrame();
//		TimeUtil.shortWait();
//		click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
//				"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
//				"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
//				"Preview close(X) icon");
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//		click2(workItemAuditTrailsClose, "Click on preview Close(X) icon.",
//				"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
//				"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
//				"Preview close(X) icon");
//		switchToDefaultContent(driver);
//		switchToBodyFrame(driver);
//		driver.switchTo().frame(0);
//		scrollToViewElement(btnCloseAudit);
//		click2(btnCloseAudit, "Click on Close icon.",
//				"<div><b>*</b> Close icon should be clicked.</div>"
//						+ "<div><b>*</b> Screen should redirect to Document Preparation Audit Trails screen.</div>",
//				"Close icon."
//						+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
//				"Close icon");
		}
	


	
	}
}
