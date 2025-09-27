package com.Automation.Pages.RandD_Pages;

import java.util.HashMap;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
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

public class ReviewApproval_WF_epiq320_RAndD extends ActionEngine {
	String ExcelPath = "./TestData320/RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V_TestData.xlsx";
	/*
	 * This Page class is for flow of Review/Approval Workflow with zero Approval
	 * having registration with 1 Review and 1 Approval with the 1 user Group with
	 * Proper Audit trails validation
	 */

	// ----------Method for Generating Random Unique Code ----------------------
	ESign esign = PageFactory.initElements(driver, ESign.class);
	String uniqueCode;

	int s;
	int d;
	String workflowUniqueCode;
	public static String initWorkFlowUniqueCode = "";

	public static String getWorkFlowCode() {
		return initWorkFlowUniqueCode;
	}

	public static void setWorkFlowCode(String workflowUniqueCode) {
		initWorkFlowUniqueCode = workflowUniqueCode;
	}

	// ----------Method for Generating Random Title-----------------------

	String workflowCodeTitle;

	public static String initWorkFlowTitle = "";

	public static String getWorkFlowTitle() {
		return initWorkFlowTitle;
	}

	public static void setWorkFlowTitle(String workflowCodeTitle) {
		initWorkFlowTitle = workflowCodeTitle;
	}

	// ------------Navigation Objects

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.configuration)
	WebElement configuration;

	@FindBy(xpath = LocatorsRepository.configuration_Initiate)
	WebElement configuration_Initiate;

	@FindBy(xpath = "//parent::ul[@id='DMS_Configuration_Initiate']/child::li/child::a[@id='DMS_Configuration_Initiate_MENU0139']")
	WebElement subMenu_ReviewApproval_Workflow;// Review Approval Menu

	@FindBy(xpath = LocatorsRepository.configuration_AudiTrails)
	WebElement configuration_AudiTrails;

	@FindBy(xpath = "//parent::ul[@id='DMS_Configuration_Audit Trails']/parent::li/child::a[@class='sub-menu']/following-sibling::ul/child::li/child::a[@id='DMS_Configuration_Audit Trails_MENU0139']")
	WebElement configuration_AudiTrails_RevApprovalWorkflow;

	// ------------WF Registration Objects

	// Headings
	@FindBy(xpath = "//span[@id='MainTitle']")
	WebElement workflow_registration_heading;
	@FindBy(xpath = "//span[@id='SubTitle' or text()='Registration Initiation']")
	WebElement workflow_registration_SubHeading;

	// Input Fields
	@FindBy(xpath = "//label[contains(text(),'Unique Code')]/following-sibling::input")
	WebElement textBox_UniqueCode;
	@FindBy(xpath = "//input[@id='WorkFlow_WorkFlowDesc']")
	WebElement textBox_Title;

	// ----------------No of Reviews Review 1
	@FindBy(xpath = "//input[@id='WorkFlow_NumOfReviewers']")
	WebElement textBox_NoOfReviews;

	@FindBy(xpath = "//div[@id='ReviewerDiv']/descendant::button[@id='btnModal_WorkFlow_ReviewSectionList0_UserGroup']")
	WebElement addItem_UserGroup_Review_1;
	@FindBy(xpath = "//button[@id='WorkFlow_ReviewSectionList0_UserGroup_selectBtn']")
	WebElement addButtonSelected_UserGroup_Review1;

	@FindBy(xpath = "//button[@id='WorkFlow_ApprovalSectionList0_UserGroup_selectBtn']")
	WebElement addButtonSelected_UserGroup_Approval1;

	@FindBy(xpath = "//button[@id='btnModal_WorkFlow_ReviewColLst0']")
	WebElement addItem_Color_Review_1;
	@FindBy(xpath = "(//div[@id='WorkFlow_ReviewColLst0_TDDev']/child::div[@rgb='#00008B'])[1]")
	WebElement selectedColor_DarkBlue;
	@FindBy(xpath = "//button[@id='WorkFlow_ReviewColLst0_selectBtn']")
	WebElement addButton_SelectedColor_Review1;
	@FindBy(xpath = "//input[@id='WorkFlow_ReviewSectionList0_Duration']")
	WebElement textBox_DurationInDaysReview_1;
	@FindBy(xpath = "//div[@id='ReviewerDiv']/descendant::label[contains(text(),'Duration')]/parent::div/descendant::span[@class='select2-selection__arrow']")
	WebElement toggleButton_DurationReview_1;

	@FindBy(xpath = "//input[@id='ReviewDomFilReq_0_0']/following-sibling::label")
	WebElement departmentFilterRequired_Yes_Review_1;
	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Day(s)')]")
	WebElement ddSelect_Days;

	// -------------No of approvals Approval-1

	@FindBy(xpath = "//input[@id='WorkFlow_NumOfApprovers']")
	WebElement textBox_NoOfApprovals;

	@FindBy(xpath = "//button[@id='btnModal_WorkFlow_ApprovalSectionList0_UserGroup']")
	WebElement addItem_UserGroup_Approval_1;
	@FindBy(xpath = "//div[@id='ApproverDiv']/descendant::button[@id='btnModal_WorkFlow_ApprovalSectionList0_UserGroup']")
	WebElement addButton_UserGroup_Approval_1;
	@FindBy(xpath = "//button[@id='btnModal_WorkFlow_ApprovalColLst0']")
	WebElement addItem_ColorApproval_1;
	@FindBy(xpath = "(//div[@id='WorkFlow_ApprovalColLst0_TDDev']/child::div[@rgb='#A52A2A'])[1]")
	WebElement selectedColor_Brown_Approval_1;
	@FindBy(xpath = "//button[@id='WorkFlow_ApprovalColLst0_selectBtn']")
	WebElement addButton_SelectedColor_Approval_1;
	@FindBy(xpath = "//input[@id='WorkFlow_ApprovalSectionList0_Duration']")
	WebElement textBox_DurationInDaysApproval_1;
	@FindBy(xpath = "//div[@id='ApproverDiv']/descendant::label[contains(text(),'Duration')]/parent::div/descendant::span[@class='select2-selection__arrow']")
	WebElement toggleButton_DurationApproval_1;

	@FindBy(xpath = "//input[@id='ApprovalDomFilReq_0_0']/following-sibling::label")
	WebElement departmentFilterRequired_Yes_approval_1;

	@FindBy(xpath = "//button[@id='btnSubmit_1']")
	WebElement button_Submit1;// Submit Review Approval WorkFlow
	@FindBy(xpath = "//a[@id='cfnMsg_Next']")
	WebElement btnDone_ConfirmMessage;// Done button at confirmation

	// --------User Group List Screen

	@FindBy(xpath = "//div[@id='WorkFlow_ReviewSectionList0_UserGroup']/descendant::span")
	WebElement screenName_UserGroupList;

	@FindBy(xpath = "//input[@id='WorkFlow_ReviewSectionList0_UserGroup_FindTxt']")
	WebElement textBox_SearchBY_UniqueCode_UserListGroupScreen_Review1;

	@FindBy(xpath = "//input[@id='WorkFlow_ApprovalSectionList0_UserGroup_FindTxt']")
	WebElement textBox_SearchBY_UniqueCode_UserListGroupScreen_Approval1;

	@FindBy(xpath = "//input[@id='WorkFlow_ReviewSectionList0_UserGroup_DisplayBtn']")
	WebElement button_Apply_review1;

	@FindBy(xpath = "//input[@id='WorkFlow_ApprovalSectionList0_UserGroup_DisplayBtn']")
	WebElement button_Apply_Approval1;

	@FindBy(xpath = "//button[@id='UserGrpDetBtn_0']/preceding-sibling::input")
	WebElement radioButton_select_UserGroup;

	@FindBy(xpath = "//button[@id='WorkFlow_ReviewSectionList0_UserGroup_selectBtn']")
	WebElement button_add_UserGroup;

	// ---------Color List Screen---

	@FindBy(xpath = "//div[@id='TraineeAckModal']/descendant::span[@id='pageTitle']/child::span")
	WebElement screenName_colorList;

	@FindBy(xpath = "//div[@id='WorkFlow_ReviewColLst0_TDDev']/child::div[@title='Blue']")
	WebElement selectColor_blue;

	// ------------View Existing screen

	@FindBy(xpath = "//button[@id='btnSubmit_1']/following-sibling::button")
	WebElement button_ViewExisting_ReviewApprovalWorkflow;
	@FindBy(xpath = "//div[@id='pageTitle']/child::span[@class='caliber-sub-title-1 mt-2']")
	WebElement ScreenName_ViewExisting_ReviewApprovalWorkflow;
	@FindBy(xpath = "//span[@id='select2-SearchType-container']")
	WebElement dropDown_searchBy;

	// Top 250 search filter
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropDown_Top_250records;

	// Unique code search filter
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement dropDown_searchBy_UniqueCode;
	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement textBox_searchBy_UniqueCode;

	// Title
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[3]")
	WebElement dropDown_searchBy_Title;
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement textBox_searchBy_Title;

	// Initiated Between
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement dropDown_searchBy_initiatedBetween;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;
	@FindBy(xpath = LocatorsRepository.initiatedBtwnCalenderIcon)
	WebElement initiatedBtwnCalenderIcon;
	@FindBy(xpath = "//div[@class='daterangepicker ltr show-ranges show-calendar opensleft']/descendant::li[1]")
	WebElement currentDate_initiatedBetween;

	@FindBy(xpath = "//button[@class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement Apply_initiatedBetween;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement button_Apply;
	@FindBy(xpath = "//span[@id='btnTtlRcrds']/following-sibling::span")
	WebElement button_close_viewExistingScreen;
	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/tr")
	WebElement Existing_ReviewApprovalWF;

	// ----------Review/Approval WorkFlow -Particulars screen

	@FindBy(xpath = "//span[@id='MainTitle' and contains(text(),'Review/Approval Workflow ')]/parent::div[@class='sub-page-layout-header-title']")
	WebElement headingSpecificWorkflow;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/parent::div")
	WebElement subHeadingSpecificWorkflow;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']/child::i")
	WebElement backButton_ReviewApproval_ParticularsScreen;

	// -------------Review Approval Audit trails----------

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement screenName_AuditTrails;// Highlighting Header

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement screeName_SpecificWF_auditTrails;

	// Search Filters------

	@FindBy(xpath = "//span[@id='btnClientSearch']/i")
	WebElement searchThisPage;

	@FindBy(xpath = "//span[@id='btnAdvSearch']/i")
	WebElement advancedSearchIcon;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/i")
	WebElement totalRecordsCount;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement totalRecordsCountClose;

	@FindBy(xpath = "//div[@id='ListTab_filter']/descendant::input")
	WebElement searchThisPageTextBox;

	@FindBy(xpath = "//span[@id='select2-SearchType-container']")
	WebElement dropDown_searchBy_Audittrails;

	// dropDown_searchBy_UniqueCode
	// button_Apply
	// textBox_searchBy_UniqueCode
	// Existing_ReviewApprovalWF

	// Highlight

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblDocRecordPerPage;
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblDocPageNumBoxtxt;

	@FindBy(xpath = "//td[@class='recPerPage']/child::input[@id='PageSize']")
	WebElement inputTxtRecordPerPage;

	@FindBy(xpath = "//label[text()='Page No.']/following::input[@id='PageNo']")
	WebElement inputTxtPageNumBox;

	@FindBy(xpath = "//parent::div[@class='form-group']/child::label[text()='Unique Code']/parent::div/child::span")
	WebElement Value_UniqueCode_WorkflowAuditTrails;

	@FindBy(xpath = "//parent::div[@class='form-group']/child::label[text()='Title']/parent::div/child::span")
	WebElement Value_Title_WorkflowAuditTrails;

	@FindBy(xpath = "//parent::div[@class='form-group']/child::label[contains(text(),'No. of Reviews')]/parent::div/child::span")
	WebElement value_NoOfReviews_WorkflowAuditTrails;

	@FindBy(xpath = "((//h6[contains(text(),'Review  - 1')]/parent::div/following-sibling::div/descendant::label[contains(text(),'User Group')])[1])/following-sibling::span/child::button[@id='UserIncGrpDetBtn']")
	WebElement value_UserGroup_Review_WorkflowAt;

	@FindBy(xpath = "((//h6[contains(text(),'Review  - 1')]/parent::div/following-sibling::div/descendant::label[contains(text(),'Duration')])[1])/following-sibling::div/child::span")
	WebElement value_Duration_Review_WorkflowAt;

	@FindBy(xpath = "//h6[contains(text(),'Review  - 1')]/parent::div/following-sibling::div[4]/descendant::span")
	WebElement value_DepartmentFilterRequired_Review1_WorkflowAt;

	@FindBy(xpath = "//parent::div[@class='form-group']/child::label[contains(text(),'No. of Reviews')]/parent::div/child::span")
	WebElement value_NoOfApprovals_Review1_WorkflowAuditTrails;

	@FindBy(xpath = "(//button[@id='UserIncGrpDetBtn'])[2]")
	WebElement value_UserGroup_Approval1_WorkflowAt;

	@FindBy(xpath = "((//h6[contains(text(),'Approval  - 1')]/parent::div/following-sibling::div/descendant::label[contains(text(),'Duration')])[1])/following-sibling::div/child::span")
	WebElement value_Duration_Approval1_WorkflowAt;

	@FindBy(xpath = "//h6[contains(text(),'Approval  - 1')]/parent::div/following-sibling::div[4]/descendant::span")
	WebElement value_DepartmentFilterRequired_Approval1_WorkflowAt;

	// -----------------Validations Labels and Values

	@FindBy(xpath = "//h6[@id='status_heading']")
	WebElement label_FinalStatus;

	@FindBy(xpath = "//span[@class='inline-block caliber-sub-title-1']")
	WebElement lbl_Events;

	@FindBy(xpath = "//p[@class='status-message' and text()='Initiated']")
	WebElement lbl_Initiated;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated']/following-sibling::p)[1]")
	WebElement value_InitiatedBy;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated']/following-sibling::p)[2]")
	WebElement value_InitiatedOn;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated']/following-sibling::p)[3]")
	WebElement value_remarks;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[1]")
	WebElement lbl_ValNoOfApprovalRequird1_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[1]/child::span")
	WebElement ValNoOfApprovalRequird1_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[1]")
	WebElement lbl_ValNoOfApprovalCompleted0_1;
	
	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[1]/child::span")
	WebElement ValNoOfApprovalCompleted_1;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-actions']/child::span")
	WebElement btnClose_AuditTrails;

	@FindBy(xpath = "//ul[@id='DMS_Configuration_Approval']/preceding-sibling::a")
	WebElement cofiguration_approval_Menu;

	@FindBy(xpath = "//a[@id='DMS_Configuration_Approval_MENU0139']")
	WebElement review_or_Approval_Menu;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//li[text()='Unique Code']")
	WebElement ddAppDocUniqCode;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxuniqCode;// Document Unique Code

	// apply button
	@FindBy(xpath = "//button[text()='Apply']")
	WebElement btnApplyApp;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;

	@FindBy(xpath = "//input[@id='SelectedDecision_2']")
	WebElement radioButton_Approved;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button")
	WebElement submit_Button;

//-------------------------------------------------------------------------------------------------------------

	/*
	 * This Method is for flow of Review/Approval Workflow with zero Approval having
	 * registration with 1 Review and 1 Approval with the 1 user Group with Proper
	 * Audit trails validation
	 */

	public void reviewApprovalWorkFlowWithAuditTrail(HashMap<String, String> testData) throws InvalidFormatException, Throwable {
		prop = com.Automation.Utils.ConfigsReader.readProperties("./configs/configuration.properties");

		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {

			s = com.Automation.Utils.TextUtils.randomNumber(3);
			d = com.Automation.Utils.TextUtils.randomNumber(3);

		}
		workflowUniqueCode = "1Rev-1Approval-";
		setWorkFlowCode(initWorkFlowUniqueCode = workflowUniqueCode + d);
		 uniqueCode = initWorkFlowUniqueCode;

		workflowCodeTitle = "1Rev-1Approval-";
		setWorkFlowTitle(initWorkFlowTitle = workflowCodeTitle + s);

		TimeUtil.shortWait();
		// -------Navigate to Review Approval Work Flow Menu
		click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
				"DocsIq Icon");
		TimeUtil.shortWait();
		click4(configuration, "", "", "Configuration");
		TimeUtil.shortWait();
		click4(configuration_Initiate, "", "", "Initiate Menu");
		TimeUtil.shortWait();
		click4(subMenu_ReviewApproval_Workflow,
				"<div><b>*</b> ‘Review/Approval Workflow Registration Initiation’ screen should be displayed. </div>",
				"<div><b>*</b> ‘Review/Approval Workflow Registration Initiation’ screen is displayed. </div>",
				"Review/Approval Workflow sub menu.");

		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		highLightElement(driver, workflow_registration_heading, "Review/Approval Workflow Screen", test);
		highLightElement(driver, workflow_registration_SubHeading, "Registration Initiation Screen", test);

//		click4(dropDown_searchBy, "<div><b>*</b>Available search filters should be displayed. </div> ",
//				" <div><b>*</b> Available search filters are displayed. </div>", "'Search By' dropdown");

		// Input
		sendKeys(textBox_UniqueCode, "Enter valid 'Unique Code' into unique code text box.", initWorkFlowUniqueCode,
				"Entered value should be dislayed in the 'Unique Code' textbox",
				"Entered value is dislayed in the 'Unique Code' textbox", "Unique Code input field");
		TimeUtil.shortWait();
		sendKeys(textBox_Title, "Enter valid 'Title' into title text box.", uniqueCode,
				"Entered value should be dislayed in the 'Title' textbox",
				"Entered value is dislayed in the 'Title' textbox", "Title input field");
		TimeUtil.shortWait();
		// No. Of Reviews with 1 review
		sendKeys(textBox_NoOfReviews, "Enter valid 'No of reviews' into textbox", testData.get("noOfRevApproval"),
				"Entered valid value should be displayed in 'No of reviews' textbox"
						+ "<div> <b>*</b> 'Review-1' fields should be displayed.</div> ",
				"Entered valid value is displayed in 'No of reviews' textbox"
						+ "<div> <b>*</b> 'Review-1' fields are displayed.</div> ",
				"'No of reviews' input field");

		textBox_NoOfApprovals.click();

		TimeUtil.shortWait();
		click4(addItem_UserGroup_Review_1, "<div><b>*</b> A window ‘User Group List’ should be displayed.</div>"
				+ "<div><b>*</b>"
				+ " The screen should contain list of all active ‘User Groups’ with ‘Unique Code’ and ‘Name’ as column headers.",
				"<div><b>*</b> A window ‘User Group List’ is displayed.</div>"
						+ " <div><b>*</b> The screen contains list of all active ‘User Groups’ with ‘Unique Code’ and ‘Name’ as column headers.",
				"User Group Add item button");
		TimeUtil.shortWait();

		highLightElement(driver, screenName_UserGroupList, "User Group List", test);
		TimeUtil.shortWait();
		sendKeys(textBox_SearchBY_UniqueCode_UserListGroupScreen_Review1, "Search with valid ‘Unique Code'",
				testData.get("userGroupUniqueCode").trim(),
				"Entered ‘Unique Code' should be displayed in unique code search text box",
				"Entered ‘Unique Code' is displayed in unique code search text box", "‘Unique Code search text box'");

		TimeUtil.shortWait();
		click4(button_Apply_review1, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();
		click4(radioButton_select_UserGroup, "<div><b>*</b> Required user group should be selected.",
				"<div><b>*</b> Required user group is selected.", "User Group radio button");
		TimeUtil.shortWait();

		click4(addButtonSelected_UserGroup_Review1,
				"<div><b>*</b> 'User Group List' screen should be closed and User Group should be selected against 'Review-1 User Group' Field",
				"<div><b>*</b> 'User Group List' screen is closed and User Group should be selected against 'Review-1 User Group' Field",
				"Review-1 User Group");

		TimeUtil.shortWait();

		click4(addItem_Color_Review_1,
				"<div><b>*</b> ‘Color List’ window should be displayed.</div>"
						+ "<div><b>*</b> The screen should contain color Type as ‘Named Colors’ and ‘Web Colors’",
				"<div><b>*</b> ‘Color List’ window is displayed." + "</div>"
						+ "<div><b>*</b> The screen contains color Type as ‘Named Colors’ and ‘Web Colors’",
				"Add item color ");

		TimeUtil.shortWait();
		click4(selectedColor_DarkBlue, "selected color should be clicked.", "selected color", "color");
		scrollToViewElement(addButton_SelectedColor_Review1);
		TimeUtil.shortWait();
		click4(addButton_SelectedColor_Review1,
				"<div><b>*</b> Selected color should be displayed against the ‘Review-1 Color’.",
				"<div><b>*</b> Selected color is displayed against the ‘Review -1 Color’.", "‘Add’ button");

		sendKeys(textBox_DurationInDaysReview_1, "Enter duration into duration text box",
				testData.get("durationInDays"), "Entered duration should be displayed in duration input field.",
				"Entered duration should be displayed in duration input field.", "'Duration' input field");

		click4(toggleButton_DurationReview_1, "<div><b>*</b> Available duration options should be displayed. ",
				"<div><b>*</b> Available duration options is displayed.", "Duration toggle button");

		click4(ddSelect_Days, "<div><b>*</b> 'Days' options should be selected.",
				"<div><b>*</b> 'Days' options is selected.", "Duration in 'days'");

		scrollToViewElement(departmentFilterRequired_Yes_Review_1);
		TimeUtil.shortWait();
		click4(departmentFilterRequired_Yes_Review_1,
				"<div><b>*</b> 'Department Filter Required' should be selected as 'Yes'",
				"<div><b>*</b> 'Department Filter Required' is selected as 'Yes'",
				"Department Filter Required as 'Yes'");
		TimeUtil.shortWait();
		// Approval-1 Flow---------------------------

		scrollToViewElement(textBox_NoOfApprovals);
		TimeUtil.shortWait();
		sendKeys(textBox_NoOfApprovals, "Enter valid 'No of approvals' into textbox", testData.get("noOfRevApproval"),
				"Entered 'No of approvals' value should be displayed in the text box.",
				"Entered 'No of approvals' value is displayed in the text box", "'No of approvals' input field");
		textBox_NoOfReviews.click();

		TimeUtil.shortWait();
		// ---------------------------------------------

		click4(addItem_UserGroup_Approval_1, "<div><b>*</b> A window ‘User Group List’ should be displayed.</div>"
				+ "<div><b>*</b>"
				+ " The screen should contain list of all active ‘User Groups’ with ‘Unique Code’ and ‘Name’ as column headers.",
				"<div><b>*</b> A window ‘User Group List’ is displayed.</div>"
						+ " <div><b>*</b> The screen contains list of all active ‘User Groups’ with ‘Unique Code’ and ‘Name’ as column headers.",
				"User Group Add item button");
		TimeUtil.shortWait();

		highLightElement(driver, screenName_UserGroupList, "User Group List", test);
		TimeUtil.shortWait();
		sendKeys(textBox_SearchBY_UniqueCode_UserListGroupScreen_Approval1, "Search with valid ‘Unique Code'",
				testData.get("userGroupUniqueCode").trim(),
				"Entered ‘Unique Code' should be displayed in unique code search text box",
				"Entered ‘Unique Code' is displayed in unique code search text box", "‘Unique Code search text box'");

		TimeUtil.shortWait();
		click4(button_Apply_Approval1, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();
		click4(radioButton_select_UserGroup, "<div><b>*</b> Required user group should be selected.",
				"<div><b>*</b> Required user group is selected.", "User Group radio button");
		TimeUtil.shortWait();

		click4(addButtonSelected_UserGroup_Approval1,
				"<div><b>*</b> 'User Group List' screen should be closed and User Group should be selected against 'Review-1 User Group' Field",
				"<div><b>*</b> 'User Group List' screen is closed and User Group should be selected against 'Review-1 User Group' Field",
				"Review-1 User Group");

		TimeUtil.shortWait();

		click4(addItem_ColorApproval_1,
				"<div><b>*</b> ‘Color List’ window should be displayed.</div>"
						+ "<div><b>*</b> The screen should contain color Type as ‘Named Colors’ and ‘Web Colors’",
				"<div><b>*</b> ‘Color List’ window is displayed." + "</div>"
						+ "<div><b>*</b> The screen contains color Type as ‘Named Colors’ and ‘Web Colors’",
				"Add item color ");

		TimeUtil.shortWait();
		click4(selectedColor_Brown_Approval_1, "selected color should be clicked.", "selected color", "color");
		TimeUtil.shortWait();
		scrollToViewElement(addButton_SelectedColor_Approval_1);
		click4(addButton_SelectedColor_Approval_1,
				"<div><b>*</b> Selected color should be displayed against the ‘Review-1 Color’.",
				"<div><b>*</b> Selected color is displayed against the ‘Review -1 Color’.", "‘Add’ button");

		sendKeys(textBox_DurationInDaysApproval_1, "Enter duration into duration text box",
				testData.get("durationInDays"), "Entered duration should be displayed in duration input field.",
				"Entered duration should be displayed in duration input field.", "'Duration' input field");

		click4(toggleButton_DurationApproval_1, "<div><b>*</b> Available duration options should be displayed. ",
				"<div><b>*</b> Available duration options is displayed.", "Duration toggle button");

		click4(ddSelect_Days, "<div><b>*</b> 'Days' options should be selected.",
				"<div><b>*</b> 'Days' options is selected.", "Duration in 'days'");
		TimeUtil.shortWait();
		scrollToViewElement(departmentFilterRequired_Yes_approval_1);
		TimeUtil.shortWait();
		click4(departmentFilterRequired_Yes_approval_1,
				"<div><b>*</b> 'Department Filter Required' should be selected as 'Yes'",
				"<div><b>*</b> 'Department Filter Required' is selected as 'Yes'",
				"Department Filter Required as 'Yes'");

		click4(button_Submit1, CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd1_320_YD"),
				CommonStrings.confimation_Msg_DocPrepReqApp_Ac.getValue(),
				CommonStrings.confimation_Msg_DocPrepReqApp_AR.getValue());
		TimeUtil.mediumWait();
		click4(btnDone_ConfirmMessage, "", "", CommonStrings.Submitbutton_DSC.getValue());

		TimeUtil.shortWait();

		switchToDefaultContent(driver);

//-------------------------------------------------------------------------
//
//		// -- view existing flow--------------------------------------------
//
//		TimeUtil.shortWait();
//		click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
//				"DocsIq Icon");
//		TimeUtil.shortWait();
//		click4(configuration, "", "", "Configuration");
//		click4(configuration_Initiate, "", "", "Initiate Menu");
//		TimeUtil.shortWait();
//		click4(subMenu_ReviewApproval_Workflow,
//				"<div><b>*</b>‘Review/Approval Workflow Registration Initiation’ screen should be displayed</div>",
//				"<div><b>*</b>‘Review/Approval Workflow Registration Initiation’ screen is displayed.</div>",
//				"Review/Approval Workflow sub menu.");
//		switchToBodyFrame(driver);
//
//		click4(button_ViewExisting_ReviewApprovalWorkflow,
//				"<div><b>*</b>list of available 'Review/Approval Workflow'records should be available.</div>",
//				"<div><b>*</b> list of available 'Review/Approval Workflow'records are available.</div>",
//				"'View Existing 'button'.");
//		TimeUtil.shortWait();
//		driver.switchTo().frame(0);
//		TimeUtil.shortWait();
//
//		waitForElementVisibile(ScreenName_ViewExisting_ReviewApprovalWorkflow);// Review Approval view existing
//		highLightElement(driver, ScreenName_ViewExisting_ReviewApprovalWorkflow,
//				"Clicked on " + ScreenName_ViewExisting_ReviewApprovalWorkflow.getText(), test);
//		TimeUtil.shortWait();
//		click4(dropDown_searchBy, CommonStrings.ClientSearchIcon_AC.getValue(),
//				CommonStrings.ClientSearchIcon_AR.getValue(), CommonStrings.ClientSearchIcon_DSC.getValue());
//
//		click4(dropDown_searchBy_UniqueCode, "<div><b>*</b> Unique code search filter should be selected.</div>",
//				"<div><b>*</b> Unique code search filter is selected.", "Unique Code Search Filter");
//		TimeUtil.shortWait();
//		sendKeys(textBox_searchBy_UniqueCode, "<div><b>*</b> Enter the valid data into Search text box</div>",
//				initWorkFlowUniqueCode, "<div><b>*</b> Entered data should be displayed in Search text box</div>",
//				"<div><b>*</b> Entered data is displayed in Search text box</div>", "Unique code text box");
//
//		click4(button_Apply, "<div><b>*</b> Respective record should be displayed based on search criteria.</div>",
//				"<div><b>*</b> Respective record is displayed based on search criteria.</div>", "Apply Button");
//
//		TimeUtil.shortWait();
//		highLightElement(driver, Existing_ReviewApprovalWF, "Valid record should be displayed.", test);
//		TimeUtil.shortWait();
//
//		// -----------------------------------------
//		// highlightDisplayedElementsInRow();
//		click4(Existing_ReviewApprovalWF,
//				"<div><b>*</b> 'Review/Approval workflow- Particulars' screen should be displayed. </div>",
//				"<div><b>*</b> 'Review/Approval workflow- Particulars' screen is displayed. </div>",
//				"Existing Review/ Approval Workflow");
//
//		TimeUtil.shortWait();
//
//		highLightElement(driver, headingSpecificWorkflow, headingSpecificWorkflow.getText(), test);
//		highLightElement(driver, subHeadingSpecificWorkflow, subHeadingSpecificWorkflow.getText(), test);
//
//		TimeUtil.shortWait();
//		click4(backButton_ReviewApproval_ParticularsScreen,
//				"<div><b></div> Screen should be navigates to 'Review/Approval workflow' screen.</div>.",
//				"<div><b></div> Screen is navigates to 'Review/Approval workflow' screen.</div>.", "Back arrow");
//		TimeUtil.shortWait();
//		click4(button_close_viewExistingScreen,
//				"<div><b></div> Screen should be navigates to 'Review/Approval workflow Registration Initiation screen.</div>.",
//				"<div><b></div> Screen is navigates to 'Review/Approval workflow Registration Initiation screen.</div>.",
//				"Close Icon");
		switchToDefaultContent(driver);

		// Review-Approval workflow Audit trails---------------------

		TimeUtil.shortWait();
		click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
				"DocsIq Icon");
		TimeUtil.shortWait();
		click4(configuration, "", "", "");
		TimeUtil.shortWait();
		click4(configuration_AudiTrails, "", "", "");
		click4(configuration_AudiTrails_RevApprovalWorkflow,
				"<div><b>*</b> Workflow Audit Trails’ screen should be displayed.</div>",
				"<div><b>*</b> Workflow Audit Trails’ screen is displayed.</div>",
				"Review/Approval Workflow Audi Trails");
		switchToBodyFrame(driver);

		TimeUtil.shortWait();

		highLightElement(driver, screenName_AuditTrails, "Review Approval Work Flow Registration Audit Trails Screen",
				test);

		highLightElement(driver, searchThisPage, searchThisPage.getText(), test);
		highLightElement(driver, advancedSearchIcon, advancedSearchIcon.getText(), test);
		highLightElement(driver, totalRecordsCount, totalRecordsCount.getText(), test);
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);

		// Search This page
		click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(),
				CommonStrings.ClientSearchIcon_AR.getValue(), CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendKeys(searchThisPageTextBox, CommonStrings.ClientSearchIcon_DSC.getValue(), initWorkFlowUniqueCode,
				CommonStrings.ClientSearchInputField_AC.getValue(), "Unique Code", "Search This Page textbox");
		TimeUtil.shortWait();
		highLightElement(driver, Existing_ReviewApprovalWF, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		searchThisPageTextBox.clear();
		click4(searchThisPage, CommonStrings.ClientSearchIcon_AC.getValue(), "", "Search This Page Icon");

		// Advanced Search Top 250

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_Top_250records, CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 records seacrh filter");

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// Advanced Search Unique Code

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_UniqueCode, "", "", "Top 250 records seacrh filter");

		sendKeys(textBox_searchBy_UniqueCode, "Search with valid‘Doc. Unique Code'", initWorkFlowUniqueCode,
				"Entered value should displayed in 'uniquecode text box'", "Review Approval Unique Code text box",
				"Unique Code text box'");

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// Advanced Search Title

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_Title, "", "", "Top 250 records seacrh filter");

		sendKeys(textBox_searchBy_Title, "Search with valid‘Doc. Unique Code'", initWorkFlowTitle,
				"Entered value should displayed in 'uniquecode text box'", "Review Approval Unique Code text box",
				"Unique Code text box'");

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		TimeUtil.shortWait();

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		// InitiatedBetween

		click4(dropDown_searchBy_Audittrails, CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), "Search By dropdown");

		click4(dropDown_searchBy_initiatedBetween, "", "", "Initiated between search filter");

		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		selectDateInitiatedBtwn(btnApplyCal);

		click4(button_Apply, CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				"Apply button");

		// Total Records Count
		click4(totalRecordsCount, CommonStrings.TotalRecordCountButton_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click4(totalRecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();

		highlightDisplayedElementsInRow();

		// switchToDefaultContent(driver);
		// -----------------------Audit Trails Validations------------------

		// Review-1
		TimeUtil.shortWait();

		click4(Existing_ReviewApprovalWF, CommonStrings.SelectedRecord_AC.getValue(),
				CommonStrings.SelectedRecord_AR.getValue(), "Existing Record Unique CodeS");

		TimeUtil.mediumWait();

		driver.switchTo().frame(0);
		TimeUtil.mediumWait();

//		highLightElement(driver, screeName_SpecificWF_auditTrails, "Review/Approval Work Flow Audit trails screen ",
//				test);
		TimeUtil.shortWait();
//		verifyExactCaption(Value_UniqueCode_WorkflowAuditTrails, initWorkFlowUniqueCode, "Unique Code");
		TimeUtil.shortWait();
//		verifyExactCaption(Value_Title_WorkflowAuditTrails, initWorkFlowTitle, "Title");
		TimeUtil.shortWait();
//		verifyExactCaption(value_NoOfReviews_WorkflowAuditTrails, testData.get("noOfRevApproval"),
//				testData.get("noOfRevApproval"));
		TimeUtil.shortWait();
//		verifyExactCaption(value_UserGroup_Review_WorkflowAt, testData.get("userGroupUniqueCode"),
//				testData.get("userGroupUniqueCode"));
		TimeUtil.shortWait();
		verifyExactCaption(value_Duration_Review_WorkflowAt, testData.get("durationInDaysAT"),
				testData.get("durationInDaysAT"));
		TimeUtil.shortWait();
		// scrollToViewElement(value_DepartmentFilterRequired_Review_WorkflowAt);

		verifyExactCaption(value_DepartmentFilterRequired_Review1_WorkflowAt, testData.get("departmentFilterRequired"),
				testData.get("departmentFilterRequired"));
		TimeUtil.shortWait();

		verifyExactCaption(value_NoOfApprovals_Review1_WorkflowAuditTrails, testData.get("noOfRevApproval"),
				testData.get("noOfRevApproval"));
		// ------Approval1
		scrollToViewElement(value_UserGroup_Approval1_WorkflowAt);
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		verifyExactCaption(value_UserGroup_Approval1_WorkflowAt, testData.get("userGroupUniqueCode"),
				testData.get("userGroupUniqueCode"));
		TimeUtil.shortWait();
		verifyExactCaption(value_Duration_Approval1_WorkflowAt, testData.get("durationInDaysAT"),
				testData.get("durationInDaysAT"));
		TimeUtil.shortWait();
		verifyExactCaption(value_DepartmentFilterRequired_Approval1_WorkflowAt,
				testData.get("departmentFilterRequired"), testData.get("departmentFilterRequired"));
		TimeUtil.mediumWait();
		scrollToViewElement(label_FinalStatus);
		TimeUtil.mediumWait();
		highLightElement(driver, label_FinalStatus, label_FinalStatus.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events, lbl_Events.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Initiated, lbl_Initiated.getText(), test);
//		verifyCaptionContains(value_InitiatedBy, value_InitiatedBy.getText(), "");
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1,"2" 
//				Constants.NoOF_APPROVALS_REQUIREDAS1,
				,Constants.NoOF_APPROVALS_REQUIREDAS1);
		String approvals_required = ValNoOfApprovalRequird1_1.getText();
		System.out.println("no of app required"+approvals_required);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		TimeUtil.mediumWait();
		scrollToViewElement(btnClose_AuditTrails);
		TimeUtil.shortWait();
		highlightElement(driver, btnClose_AuditTrails);
		TimeUtil.shortWait();
//		approvalForObjectFlow2(ValNoOfApprovalRequird1_1);
//		String noOfApprovalsRequitred=ValNoOfApprovalRequird1_1.getText();
//		String noOfApprovalsCompleted=ValNoOfApprovalCompleted_1.getText();
		@SuppressWarnings("unused")
		String[] noOfApprovalsRequiredArray = {ValNoOfApprovalRequird1_1.getText(), ValNoOfApprovalCompleted_1.getText()};
//		ExcelWriter.writeToExcel(noOfApprovalsRequiredArray, ExcelPath, "Approval1");
		
		click4(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_AC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.AuditTrailsCloseButtonString.getValue());
	

	}


	public void Flow_For_approval_no1() {
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),
				ConfigsReader.getPropValue("ApproverId_320_YD").trim(),
				ConfigsReader.getPropValue("Approverpwd_320_YD").trim());
		plantSelection.plant1_320();
		approval();
		

	}
	
	public void Flow_For_approval_no2() {
		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("company_320").trim(),
				ConfigsReader.getPropValue("ApproverId_320_YD1").trim(),
				ConfigsReader.getPropValue("Approverpwd_320_YD1").trim());
		plantSelection.plant1_320();
		approval();

	}
	public void approval() {
		click4(docsiqIcon, CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(),
				"DocsIq Icon");
		TimeUtil.shortWait();
		click4(configuration, "", "", "configuration");
		click4(cofiguration_approval_Menu, "", "", "cofiguration_approval_Menu");
		click4(review_or_Approval_Menu, "", "", "review_or_Approval_Menu");
		switchToBodyFrame(driver);
		click2(ddSearchBy, "Click on Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> Top 250 Records, Doc. Unique Code, Doc. Title, Initiated Between options are displayed.</div>",
				"Search By Dropdown");

		click2(ddAppDocUniqCode, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked and textbox should be displayed.</div>",
				"Doc. Unique Code option and textbox is displayed.", "Doc.Unique Code option");
		// ------------------------------------------------------------------
		sendKeys(textBox_searchBy_UniqueCode, "Search with valid‘Doc. Unique Code'",uniqueCode,
				"Entered value should displayed in 'uniquecode text box'", "Review Approval Unique Code text box",
				"Unique Code text box'");
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(selectingDoc, "Click on Document Unique Code.",

				"<div><b>*</b> Document Unique Code should be clicked.</div>"
						+ "<div><b>*</b> Document Preparation Request Registration Approval screen should be displayed.</div>",

				"Document Unique Code."
						+ "<div><b>*</b> Document Preparation Request Registration Approval screen is displayed.</div>",
				"Document Unique Code");
		click4(radioButton_Approved, "", "", "radio button approved");
		click4(submit_Button, "", "", "submit Button");
		esign.e_Sign(ConfigsReader.getPropValue("Approverpwd_320_YD"),
				CommonStrings.confimation_Msg_DocPrepReqApp_Ac.getValue(),
				CommonStrings.confimation_Msg_DocPrepReqApp_AR.getValue());// epiqpwd
		click4(btnDone_ConfirmMessage, "", "","done button");
		Docsloginpage.docsiqlogout();
	}
	
	
	

}
