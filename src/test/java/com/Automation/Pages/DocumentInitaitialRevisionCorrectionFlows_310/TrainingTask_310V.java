package com.Automation.Pages.DocumentInitaitialRevisionCorrectionFlows_310;

import java.time.Duration;
import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Pages.ADCR_Complete_End_To_End_Flow.ADCR_PreparationRequest_E2E;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

public class TrainingTask_310V extends ActionEngine {
	String associateUniqueCode;

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;

	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement myTaskMenu;

	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement MyTaskDashbaord;

	// This Training Task dash board X-path will vary based on task selected
	@FindBy(xpath = "//span[@title='Training Task_AT Initiation']")
	WebElement trainingTaskInitiationDashboard;

	@FindBy(xpath = "//span[@title='Training Task_AT Approval']")
	WebElement trainingTaskApprovalDashboard;

	// WorkItem List Screen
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

	@FindBy(xpath = "(//input[@id='DocAllowComment_0']/preceding-sibling::a")
	WebElement hyperlinkmainDocument;

	// Training Task Registration Screen
	@FindBy(xpath = "//div[@id='MainTRN']/descendant::label[text()='External Document']/following-sibling::div/a")
	WebElement view_DocumentHyperlink;

	@FindBy(id = "PreviewCloseBtn")
	WebElement btnCloseExternalDocAuditTrails2;

	@FindBy(xpath = "//textarea[@id='TrainingDetails1_11']")
	WebElement textArea;

	@FindBy(xpath = "//button[@id='DateSelect_1_btn']")
	WebElement selectDate;

	@FindBy(xpath = "//div[@id='loadingBar']/following-sibling::div/div/child::ul/child::li[text()='Today']")
	WebElement selectDateToday;

	@FindBy(xpath = "//div[@id='loadingBar']/following-sibling::div/div/child::ul/child::li[text()='Yesterday']")
	WebElement selectDateYesterday;

//	@FindBy(xpath = "//td[@class='today active start-date active end-date available']")
//	WebElement currentDateToday;

	@FindBy(xpath = "//td/button[@id='btnSubmit']")
	WebElement button_Submit;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;

	// Training Task Approval Elements

	@FindBy(xpath = "//a[text()='Click For Details']")
	WebElement clickForDetailsHyperlink;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']")
	WebElement backButtonTrainingDetails;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement radiobuttonApprove;

	// Remarks text area

	@FindBy(xpath = "//textarea[@id='Remarks']")
	WebElement textBoxRemarks;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement buttonSubmitt;

	// =====Preparation Audit Trails==========
	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement docPreparationAuditTrails;

	@FindBy(id = "DMS_Document Manager_Audit Trails_MENU0106")
	WebElement docPreparationSubMenu;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[text()='Document Unique Code']")
	WebElement label_DocumentUniquecode;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/child::li[text()='Doc. Unique Code']")
	WebElement labelAudit_DocumentUniquecode;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[text()='Document Title']")
	WebElement label_Documenttitle;

	@FindBy(xpath = "//label[@id='RepDomainNameLbl']")
	WebElement label_DepartmentName;

	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span")
	WebElement hyperlink_Format;

	@FindBy(xpath = "//span[@id='FormatPreviewCloseBtn']")
	WebElement format_CloseIcon;

	@FindBy(xpath = "//label[contains(text(),'External Document')]/following-sibling::span")
	WebElement hyperlink_View;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td[1]")
	WebElement value_MaindocUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr[2]/child::td[1]")
	WebElement value_AssociatedocUniqueCode;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr[3]/child::td[1]")
	WebElement value_AssociatedocUniqueCode2;

	@FindBy(id = "Preparation_WorkItemXML")
	WebElement Workiteamtype;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement buttonDonePopUpRevision;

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

	@FindBy(xpath = "/html[1]/body[1]/form[1]/div[3]/div[1]/div[1]/div[1]/span[1]")
	WebElement btnCloseExternalDocAuditTrails;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement btnCloseAudit;

//		@FindBy(xpath = "/html[1]/body[1]/form[1]/div[1]/div[1]/div[1]/div[1]/span[1]")
//		WebElement btnCloseExternalDocAuditTrails2;

	@FindBy(xpath = "//div[@style='height:520px']/preceding-sibling::div/span[@id='PreviewCloseBtn']")
	WebElement btnCloseCmpltAuditTrailsExternal;

	@FindBy(xpath = "//div[@id='PreviewModal']/div[@role='document']/descendant::span")
	WebElement btnCloseExternalDocAuditTrailsInside;

	// value fromat approval
	@FindBy(xpath = "//label[contains(text(),'Format')]/following-sibling::span/a")
	WebElement valFormatApproval;
	//
	@FindBy(id = "FormatPreviewCloseBtn")
	WebElement btnCrossFormat;

	@FindBy(xpath = "//input[@id='ChangeExtDoc_0']")
	WebElement externaldocumentyes;

	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	// Doc.unique code label
	@FindBy(xpath = "//th[text()='Doc. Unique Code']")
	WebElement lblDocumentUniqCode;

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

	// Search by drop down in repository/section
	@FindBy(id = "select2-PreparationRequest_Repository_selectDdl-container")
	WebElement dDSearchbyRepositoryOrSection;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement btnRcrdsCountCls;

	// total records button
	@FindBy(id = "btnTtlRcrds")
	WebElement btnTotalRecord;
//search by Drop down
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

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDocAT;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/parent::tr/parent::thead/following-sibling::tbody/tr[1]/td/a")
	WebElement mainDocHyperLink;

	// Training Task Audi Trails

	@FindBy(xpath = "//button[@class='btn btn-link']")
	WebElement workItemHyperLink;

	@FindBy(xpath = "//label[text()='External Document']/parent::div/div/a")
	WebElement viewHyperLink;

	@FindBy(id = "WorkItemDetailscancelBtn")
	WebElement workItemAuditTrailsClose;

	@FindBy(xpath = "//span[text()='Training Task_AT Initiation']")
	WebElement trainingTaskInitiationMenu;

	@FindBy(xpath = "//span[text()='Training Task_AT Approval']")
	WebElement trainingTaskApprovalMenu;

	public void trainingTaskInititaion(HashMap<String, String> testData, boolean AdcrFlow) throws Throwable {
		associateUniqueCode = Document_PreparationFlow_2R1A_310.associateUniqueCode;
		if (AdcrFlow) {
			associateUniqueCode = ADCR_PreparationRequest_E2E.associateUniqueCode;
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
		TimeUtil.mediumWait();
		switchToBodyFrame(driver);

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(180));
		wait.until(ExpectedConditions.visibilityOf(trainingTaskInitiationMenu));

		scrollToViewElement(trainingTaskInitiationMenu);
		click2(trainingTaskInitiationMenu, "<div><b>*</b> Click on 'Training Task' dashboard in my tasks.</div>",
				"<div><b>*</b>'Training Task Dashbaord should be clicked.</div>",
				"<div><b>*</b> Training Task Dashbaord is clicked.</div>", "Training Task Dashbaord");
		if (!AdcrFlow) {
			click2(dropdown_SearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
					+ "<div><b>*</b> The options to search with Top 250 Records, Workitem ID, Review/Approval Workflow, Target Date, Doc. Unique Code, Doc. Title should be displayed"
					+ " should be displayed.</div>",
					"Search By Dropdown."
							+ "<div><b>*</b> The options to search with Top 250 Records, Workitem ID, Review/Approval Workflow, Target Date, Doc. Unique Code, Doc. Title should be displayed"
							+ " are displayed.</div>",
					"Search By Dropdown");
			TimeUtil.shortWait();
			click2(documentUniqueCode_searchOption, "Click on Doc. Unique Code option.",
					"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
							+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
					"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
					"Doc. Unique Code option");
			TimeUtil.shortWait();
			System.out.println("Main Doc Unique Code: " + uniqueCode);
			sendKeys(documentUniqueCode_searchTextBox, "Enter valid Document unique code into the textbox.", uniqueCode,
					"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
					"Document Unique Code");
			click3(button_Apply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
			TimeUtil.mediumWait();
			click2(displayed_Record, "Click on workitem id value.",
					"<div><b>*</b> '<Training Task> Registration Initiation' screen should be displayed.</div>",
					"<div><b>*</b> '<Training Task> Registration Initiation' screen is displayed.</div>",
					"Workitem id");
			TimeUtil.mediumWait();
		
			scrollToViewElement(view_DocumentHyperlink);
			click2(view_DocumentHyperlink, "Click on Hyperlink of External Document.",
					"<div><b>*</b> Hyperlink of External Document Should be clicked.</div>"
							+ "<div><b>*</b> Document Preview should be displayed.</div>",
					"Hyperlink of External Document.</div>" + "<div><b>*</b> Document Preview is displayed.</div>",
					"Hyperlink of External Document");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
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
			TimeUtil.mediumWait();
			sendKeys(textArea, "Enter valid data in the text box", testData.get("TraininingDetailsTextbox"),
					"Entered data should be displayed in the text box", "Entered data is displayed in the text box",
					"Text Area");
			TimeUtil.mediumWait();
			click2(selectDate, "Click on calendar icon.", "<div><b>*</b> Calendar icon should be clicked.</div>",
					"Calendar icon" + "<div><b>*</b> Calendar is displayed.</div>", "Calendar icon");
			TimeUtil.shortertWait();
			click2(selectDateYesterday, "Click on Yesterday button.",
					"<div><b>*</b> Yesterday button should be clicked.</div>"
							+ "<div><b>*</b> Current date should be selected.</div>",
					"Yesterday button" + "<div><b>*</b> Yesterday date is selected.</div>", "Yesterday button");
			TimeUtil.shortWait();
			click2(selectDate, "Click on calendar icon.", "<div><b>*</b> Calendar icon should be clicked.</div>",
					"Calendar icon" + "<div><b>*</b> Calendar is displayed.</div>", "Calendar icon");
			TimeUtil.shortertWait();
			click2(selectDateToday, "Click on today button.",
					"<div><b>*</b> Today button should be clicked.</div>"
							+ "<div><b>*</b> Current date should be selected.</div>",
					"Today button" + "<div><b>*</b> Current date is nselected.</div>", "Today button");

			TimeUtil.shortWait();
			click2(button_Submit, "Click on submit button.",
					"<div><b>*</b> Submit button should be clicked.</div>"
							+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
					"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
			TimeUtil.shortWait();
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
					CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
			TimeUtil.shortWait();
			click2(btnDonePopUp, "Click on Done button",
					"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
					"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
					"Done button");
		}
		// ...................For Associate.........................

		click2(dropdown_SearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with Top 250 Records, Workitem ID, Review/Approval Workflow, Target Date, Doc. Unique Code, Doc. Title should be displayed"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Workitem ID, Review/Approval Workflow, Target Date, Doc. Unique Code, Doc. Title should be displayed"
						+ " are displayed.</div>",
				"Search By Dropdown");
		TimeUtil.shortWait();
		click2(documentUniqueCode_searchOption, "Click on Doc. Unique Code option.",
				"<div><b>*</b> Doc. Unique Code option should be clicked.</div>"
						+ "<div><b>*</b> Doc. Unique Code textbox should be displayed.</div>",
				"Doc. Unique Code option.</div> " + "<div><b>*</b> Doc. Unique Code textbox is displayed.</div>",
				"Doc. Unique Code option");
		TimeUtil.shortWait();
		System.out.println("Associate Doc Unique Code: " + associateUniqueCode);
		sendKeys(documentUniqueCode_searchTextBox, "Enter valid Document unique code into the textbox.",
				associateUniqueCode, "Entered Document Unique Code should be displayed in the textbox.",
				"Document Unique Code", "Document Unique Code");
		click3(button_Apply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		click2(displayed_Record, "Click on workitem id value.",
				"<div><b>*</b> '<Training Task> Registration Initiation' screen should be displayed.</div>",
				"<div><b>*</b> '<Training Task> Registration Initiation' screen is displayed.</div>", "Workitem id");
		waitForElementVisibile(view_DocumentHyperlink);
		click2(view_DocumentHyperlink, "Click on Hyperlink of External Document.",
				"<div><b>*</b> Hyperlink of External Document Should be clicked.</div>"
						+ "<div><b>*</b> Document Preview should be displayed.</div>",
				"Hyperlink of External Document.</div>" + "<div><b>*</b> Document Preview is displayed.</div>",
				"Hyperlink of External Document");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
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
		TimeUtil.mediumWait();
		sendKeys(textArea, "Enter valid data in the text box", testData.get("TraininingDetailsTextbox"),
				"Entered data should be displayed in the text box", "Entered data is displayed in the text box",
				"Text Area");
		TimeUtil.mediumWait();
		click2(selectDate, "Click on calendar icon.", "<div><b>*</b> Calendar icon should be clicked.</div>",
				"Calendar icon" + "<div><b>*</b> Calendar is displayed.</div>", "Calendar icon");
		TimeUtil.shortertWait();
	
		click2(selectDateYesterday, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div>"
						+ "<div><b>*</b> Current date should be selected.</div>",
				"Yesterday button" + "<div><b>*</b> Yesterday date is selected.</div>", "Yesterday button");
		TimeUtil.shortWait();
		click2(selectDate, "Click on calendar icon.", "<div><b>*</b> Calendar icon should be clicked.</div>",
				"Calendar icon" + "<div><b>*</b> Calendar is displayed.</div>", "Calendar icon");
		TimeUtil.shortertWait();
		click2(selectDateToday, "Click on today button.",
				"<div><b>*</b> Today button should be clicked.</div>"
						+ "<div><b>*</b> Current date should be selected.</div>",
				"Today button" + "<div><b>*</b> Current date is nselected.</div>", "Today button");
		TimeUtil.mediumWait();
		click2(button_Submit, "Click on submit button.",
				"<div><b>*</b> Submit button should be clicked.</div>"
						+ "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
				"Submit button" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
				CommonStrings.confimation_Msg_docPreparationreggroupsubmit_Ac1.getValue(),
				CommonStrings.confimation_Msg_DocPreparationReggroupsubmit_AR1.getValue());
		TimeUtil.shortWait();
		click2(btnDonePopUp, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Document Tasks Document List screen is displayed.</div>",
				"Done button");
		switchToDefaultContent(driver);

	}

	public void trainingTask_Approval(HashMap<String, String> testData, boolean AdcrFlow) throws Throwable {

		associateUniqueCode = Document_PreparationFlow_2R1A_310.associateUniqueCode;
		if (AdcrFlow) {
			associateUniqueCode = ADCR_PreparationRequest_E2E.associateUniqueCode;
		}
		// Main Work Item ID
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
		TimeUtil.mediumWait();
		switchToBodyFrame(driver);
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
//		wait.until(ExpectedConditions.visibilityOf(trainingTaskApprovalMenu));
		scrollToViewElement(trainingTaskApprovalMenu);
		click2(trainingTaskApprovalMenu, "<div><b>*</b> Click on 'Training Task Approval' dashboard in my tasks.</div>",
				"<div><b>*</b>'Training Task Approval' Dashbaord should be clicked.</div>",
				"<div><b>*</b> Training Task Approval' Dashbaord is clicked.</div>", "Training Task Dashbaord");
		if (!AdcrFlow) {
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
			System.out.println(uniqueCode);
			sendKeys(documentUniqueCode_searchTextBox, "Enter valid Document unique code into the textbox.", uniqueCode,
					"Entered Document Unique Code should be displayed in the textbox.", "Document Unique Code",
					"Document Unique Code");
			click3(button_Apply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
					CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
			TimeUtil.mediumWait();
			click2(displayed_Record, "Click on workitem id value.",
					"<div><b>*</b> '<Training Task> Registration Initiation' screen should be displayed.</div>",
					"<div><b>*</b> '<Training Task> Registration Initiation' screen is displayed.</div>",
					"Workitem id");
			TimeUtil.mediumWait();
//			click2(clickForDetailsHyperlink, "Click on 'Click for Details Hyperlink'.",
//					"<div><b>*</b> 'Training Details' screen should be displayed.</div>",
//					"<div><b>*</b> 'Training Details' Registration Initiation' screen is displayed.</div>",
//					"Training Details");
//			TimeUtil.shortWait();
//			click2(backButtonTrainingDetails, "Click on 'Back navigate' button.",
//					"<div><b>*</b> '<Training Task> Registration Approval' screen should be displayed.</div>",
//					"<div><b>*</b> '<Training Task> Registration Approval' screen is displayed.</div>",
//					"Back navigate button");
//			TimeUtil.shortWait();
			waitForElementVisibile(view_DocumentHyperlink);
			scrollToViewElement(view_DocumentHyperlink);
			click2(view_DocumentHyperlink, "Click on Hyperlink of External Document.",
					"<div><b>*</b> Hyperlink of External Document Should be clicked.</div>"
							+ "<div><b>*</b> Document Preview should be displayed.</div>",
					"Hyperlink of External Document.</div>" + "<div><b>*</b> Document Preview is displayed.</div>",
					"Hyperlink of External Document");
			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);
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
			TimeUtil.mediumWait();
			sendKeys(textBoxRemarks,
					"Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
					ConfigsReader.getPropValue("ApproveRemarks"), "Entered value should be displayed for the field.",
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
		}
		// Associate Work Item ID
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
		sendKeys(documentUniqueCode_searchTextBox, "Enter valid Document unique code into the textbox.",
				associateUniqueCode, "Entered Document Unique Code should be displayed in the textbox.",
				"Document Unique Code", "Document Unique Code");
		click3(button_Apply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.mediumWait();
		click2(displayed_Record, "Click on workitem id value.",
				"<div><b>*</b> '<Training Task> Registration Initiation' screen should be displayed.</div>",
				"<div><b>*</b> '<Training Task> Registration Initiation' screen is displayed.</div>", "Workitem id");

//		click2(clickForDetailsHyperlink, "Click on 'Click for Details Hyperlink'.",
//				"<div><b>*</b> 'Training Details' screen should be displayed.</div>",
//				"<div><b>*</b> 'Training Details' Registration Initiation' screen is displayed.</div>",
//				"Training Details");
//
//		TimeUtil.shortWait();
//		click2(backButtonTrainingDetails, "Click on 'Back navigate' button.",
//				"<div><b>*</b> '<Training Task> Registration Approval' screen should be displayed.</div>",
//				"<div><b>*</b> '<Training Task> Registration Approval' screen is displayed.</div>",
//				"Back navigate button");
//		TimeUtil.shortWait();
//		waitForElementVisibile(view_DocumentHyperlink);
		TimeUtil.mediumWait();
		scrollToViewElement(view_DocumentHyperlink);
		click2(view_DocumentHyperlink, "Click on Hyperlink of External Document.",
				"<div><b>*</b> Hyperlink of External Document Should be clicked.</div>"
						+ "<div><b>*</b> Document Preview should be displayed.</div>",
				"Hyperlink of External Document.</div>" + "<div><b>*</b> Document Preview is displayed.</div>",
				"Hyperlink of External Document");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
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
		TimeUtil.shortWait();
		sendKeys(textBoxRemarks,
				"Enter the value less than or equals to 250 characters in 'Remark(s)/Reason(s)' field.",
				ConfigsReader.getPropValue("ApproveRemarks"), "Entered value should be displayed for the field.",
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

		// Training Task Audit Trails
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
		if (!AdcrFlow) {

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
			click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
					"Preview close(X) icon");
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			driver.switchTo().frame(0);
			scrollToViewElement(workItemHyperLink);
			TimeUtil.shortWait();
			click2(workItemHyperLink, "Click on work item id hyperlink.",
					"<div><b>*</b> Work Item ID should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> WorkItem Audit Trails screen should be displayed.</div>",
					"WorkItem Audit Trails screen is displayed.", "Work Item ID hyperlink");
			TimeUtil.mediumWait();
			scrollToViewElement(viewHyperLink);
			TimeUtil.mediumWait();
			click2(viewHyperLink, "Click on External Document View hyperlink.",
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
			click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
					"Preview close(X) icon");
			driver.switchTo().frame(0);
			TimeUtil.shortWait();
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
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			driver.switchTo().frame(0);
			scrollToViewElement(workItemHyperLink);
			TimeUtil.shortWait();
			click2(workItemHyperLink, "Click on work item id hyperlink.",
					"<div><b>*</b> Work Item ID should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> WorkItem Audit Trails screen should be displayed.</div>",
					"WorkItem Audit Trails screen is displayed.", "Work Item ID hyperlink");
			TimeUtil.mediumWait();
			scrollToViewElement(viewHyperLink);
			TimeUtil.shortWait();
			click2(viewHyperLink, "Click on External Document View hyperlink.",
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
			TimeUtil.mediumWait();
			click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
					"Preview close(X) icon");
			driver.switchTo().frame(0);
			TimeUtil.shortWait();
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
		}
		if (AdcrFlow) {
			associateUniqueCode = ADCR_PreparationRequest_E2E.associateUniqueCode;

			// ===========Associate Document======================//
			click2(value_AssociatedocUniqueCode2, "Click on Unique Code.",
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
			switchToDefaultContent(driver);
			switchToBodyFrame(driver);
			driver.switchTo().frame(0);
			scrollToViewElement(workItemHyperLink);
			TimeUtil.shortWait();
			click2(workItemHyperLink, "Click on work item id hyperlink.",
					"<div><b>*</b> Work Item ID should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> WorkItem Audit Trails screen should be displayed.</div>",
					"WorkItem Audit Trails screen is displayed.", "Work Item ID hyperlink");
			TimeUtil.mediumWait();
			scrollToViewElement(viewHyperLink);
			TimeUtil.shortWait();
			click2(viewHyperLink, "Click on External Document View hyperlink.",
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
			click2(btnCloseExternalDocAuditTrails, "Click on preview Close(X) icon.",
					"<div><b>*</b> Preview close(X) icon should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen should be displayed.</div>",
					"Preview close(X) icon.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Complete Audit Trails - Audit Trails screen is displayed.</div>",
					"Preview close(X) icon");
			driver.switchTo().frame(0);
			TimeUtil.shortWait();
			click2(workItemAuditTrailsClose, "Click on close button.", "<div><b>*</b> Close button should be clicked.",
					"Close button.</div><div><b>*</b> Close button is closed.</div><div><b>*</b> Preparation audit trails screen is displayed.</div>",
					"Close button");
			scrollToViewElement(btnCloseAudit);
			click2(btnCloseAudit, "Click on Close icon.",
					"<div><b>*</b> Close icon should be clicked.</div>"
							+ "<div><b>*</b> Screen should redirect to Document Preparation Audit Trails screen.</div>",
					"Close icon."
							+ "<div><b>*</b> Screen redirected to Document Preparation Request Audit Trails screen.</div>",
					"Close icon");
			TimeUtil.mediumWait();
		}

	}

}
