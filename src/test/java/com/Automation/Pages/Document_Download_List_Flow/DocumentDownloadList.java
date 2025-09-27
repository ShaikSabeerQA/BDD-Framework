package com.Automation.Pages.Document_Download_List_Flow;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.TimeUtil;

public class DocumentDownloadList extends ActionEngine {

	/*
	 * This class is for Document DownLoad list (Revision)
	 */

//	JavascriptExecutor js = (JavascriptExecutor) driver;
	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.documentManagermenu)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.transactionMenu)
	WebElement transMenu;

	@FindBy(xpath = LocatorsRepository.selectingDoc)
	WebElement selectingDocument;

	@FindBy(xpath = LocatorsRepository.btnClosePreview2)
	WebElement btnclosepreview;

	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='Document Download List']")
	WebElement documentDownloadListSubMenu;

	@FindBy(xpath = "//span[@id='pageTitle']/span[@class='caliber-sub-title-1' and text()='Document List']")
	WebElement pageHeading;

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

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[1]")
	WebElement dd_Ddl_top250Rec;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[2]")
	WebElement dd_Ddl_uniqCode;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[3]")
	WebElement dd_Ddl_docTitle;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[4]")
	WebElement dd_Ddl_documentType;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement applyButton;

	@FindBy(xpath = "//input[@id='SrhDocUniqueCode']")
	WebElement likeTextBox1;

	@FindBy(xpath = "//input[@id='SrhDocType']")
	WebElement likeTextBox2;

	@FindBy(xpath = "//input[@id='SrhDocTitle']")
	WebElement likeTextBox3;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::a")
	WebElement hyperLink;

	@FindBy(xpath = "//input[@class='btn btn-primary']")
	WebElement btndownload;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[1]/td/a")
	WebElement hyperLinkMainDocPreviewApprovalAudit;

	@FindBy(xpath = "//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[2]/td/a")
	WebElement hyperLinkChangeHistoryPreviewApprovalAudit;

	@FindBy(xpath = "//span[@class='caliber-sub-title-1' and text()='Remarks/Reasons']")
	WebElement lblremarksReasons;

	@FindBy(xpath = "//label[@id='LBLRemarks']")
	WebElement lblremarksReasons2;

	@FindBy(xpath = "//textarea[@id='Remarks']")
	WebElement txtBoxRemarksReasons;

	@FindBy(xpath = "//button[@id='VUserAccStatus_cancelBtn']")
	WebElement btnCancel;

	@FindBy(xpath = "//button[@id='VUserAccStatus_selectBtn']")
	WebElement btnOk;

	@FindBy(xpath = "//span[@id='VUserAccStatus_CloseBtn']")
	WebElement btnCross;

	@FindBy(xpath = "(//ul[@id='DMS_Document Manager_Reports']/preceding-sibling::a)[1]")
	WebElement subMenuReports;

	@FindBy(xpath = "(//ul[@id='DMS_Document Manager_Reports'])[1]/descendant::a[@id='DMS_Document Manager_Reports_MENU0098']")
	WebElement menu;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Reports']/descendant::li/a[text()='Document Download Report']")
	WebElement documentDownloadReports;

	@FindBy(xpath = "//input[@id='ReportViewerControl_ToggleParam_img']")
	WebElement btnMaximize;

	@FindBy(xpath = "//label[@for='ReportViewerControl_ctl04_ctl03_txtValue']")
	WebElement lblDocumentUniqueCode;

	@FindBy(xpath = "//input[@id='ReportViewerControl_ctl04_ctl03_txtValue']")
	WebElement txtBoxDocumentUniqueCode;

	@FindBy(xpath = "//label[@for='ReportViewerControl_ctl04_ctl05_txtValue']")
	WebElement lblDocumentTitle;

	@FindBy(xpath = "//input[@id='ReportViewerControl_ctl04_ctl05_txtValue']")
	WebElement txtBoxDocumentTitle;

	@FindBy(xpath = "//input[@id='ReportViewerControl_ctl04_ctl00']")
	WebElement btnVeiwReport;

	@FindBy(xpath = "//ancestor::table/descendant::span[@id='ReportViewerControl_ctl05_ctl00_Previous_ctl00_ctl00']")
	WebElement btnBackWard;

	@FindBy(xpath = "//ancestor::table/descendant::span[@id='ReportViewerControl_ctl05_ctl00_Next_ctl00_ctl00']")
	WebElement btnForWard;

	@FindBy(xpath = "//select[@id='ReportViewerControl_ctl05_ctl02_ctl00']")
	WebElement btnDropDown;

	@FindBy(xpath = "//span[@id='ReportViewerControl_ctl05_ctl04_ctl00_ButtonImgDown']")
	WebElement printDropDown;

	@FindBy(xpath = "//div[@id='ReportViewerControl_ctl05_ctl04_ctl00_Menu']/div[1]/a")
	WebElement ddPrint_Word;

	@FindBy(xpath = "//div[@id='ReportViewerControl_ctl05_ctl04_ctl00_Menu']/div[2]/a")
	WebElement ddPrint_Excel;

	@FindBy(xpath = "//div[@id='ReportViewerControl_ctl05_ctl04_ctl00_Menu']/div[3]/a")
	WebElement ddPrint_PowerPoint;

	@FindBy(xpath = "//div[@id='ReportViewerControl_ctl05_ctl04_ctl00_Menu']/div[4]/a")
	WebElement ddPrint_Pdf;

	@FindBy(xpath = "//div[@id='ReportViewerControl_ctl05_ctl04_ctl00_Menu']/div[5]/a")
	WebElement ddPrint_TiffFile;

	@FindBy(xpath = "//div[@id='ReportViewerControl_ctl05_ctl04_ctl00_Menu']/div[6]/a")
	WebElement ddPrint_Mhtml;

	@FindBy(xpath = "//div[@id='ReportViewerControl_ctl05_ctl04_ctl00_Menu']/div[7]/a")
	WebElement ddPrint_csv;

	@FindBy(xpath = "//div[@id='ReportViewerControl_ctl05_ctl04_ctl00_Menu']/div[8]/a")
	WebElement ddPrint_xml;

	@FindBy(xpath = "//div[@id='ReportViewerControl_ctl05_ctl04_ctl00_Menu']/div[9]/a")
	WebElement ddPrint_datafeed;

	@FindBy(xpath = "//span[@id='ReportViewerControl_ctl05_ctl06_ctl00_ctl00_ctl00']")
	WebElement printDropDown2;

	@FindBy(xpath = "//label[@id='msrs-printdialog-label-pagesize']")
	WebElement labelPrintSize;

	@FindBy(xpath = "//select[@id='msrs-printdialog-list-pagesize']")
	WebElement printSize_dd;

	@FindBy(xpath = "//label[@id='msrs-printdialog-label-pageorientation']")
	WebElement labelPrintOrientation;

	@FindBy(xpath = "//select[@id='msrs-printdialog-list-pageorientation']")
	WebElement pageOrientation_dd;

	@FindBy(xpath = "//p[@class='msrs-printdialog-pprintbutton']")
	WebElement btnPrint;

	@FindBy(xpath = "//p[@class='msrs-printdialog-pcancelbutton' and text()='Done']")
	WebElement btnDone;

	@FindBy(xpath = "//p[text()='Cancel']")
	WebElement btnCancelPrint;

	@FindBy(xpath = "//input[@class='aspNetDisabled']")
	WebElement txtBoxFionfOrNext;

	@FindBy(xpath = "//a[@id='ReportViewerControl_ctl05_ctl03_ctl01']")
	WebElement btnFind;

	@FindBy(xpath = "//a[@id='ReportViewerControl_ctl05_ctl03_ctl03']")
	WebElement btnNext;
	/*
	 * This Method is for Document DownLoad list (Revision)
	 */

	public void documentDownloadList(HashMap<String, String> testData) throws Throwable {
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
						+ "<div><b>*</b> Document Download List menu should be displayed.</div>",
				"Transactions Menu.</div>" + "<div><b>*</b> List of menus are displayed.</div>"
						+ "<div><b>*</b> My Task menu is displayed.</div>",
				"Transactions Menu");
		scrollToViewElement(documentDownloadListSubMenu);
		click4(documentDownloadListSubMenu, "<div><b>*</b> Document List screen should be displayed.</div>",
				"<div><b>*</b> Document List screen is displayed.</div>", "Document Download List menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		click2(ddSearchBy, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div>"
						+ "<div><b>*</b> The options to search with Top 250 Records, Document Unique code, "
						+ "Document Title and Document Type should be displayed.",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with Top 250 Records, Document Unique code,"
						+ " Document Title and Document Type is displayed.",
				"Search By Dropdown");
		click2(dd_Ddl_uniqCode, "Click on Document Unique code option.",
				"<div><b>*</b> Document Unique code option should be clicked.</div>"
						+ "<div><b>*</b> Like textbox should be displayed.</div>",
				"Document Unique code option." + "<div><b>*</b> Like textbox is displayed.</div>",
				"Document Unique code option");
		sendKeys(likeTextBox1, "Enter valid data into the Like textbox.", testData.get("uniquecode"),
				"Entered data should be displayed in the Like textbox.", "Document Unique Code",
				"Document Unique Code");
		click2(applyButton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(hyperLink, "Click on Document Unique Code hyperLink.",
				"<div><b>*</b> Document Unique Code hyperLink should be clicked."
						+ "<div><b>*</b> Document preview should be displayed.",
				"Document Unique Code hyperLink." + "<div><b>*</b> Document preview is displayed.",
				"Document Unique Code hyperLink");
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.longwait();
				click2(hyperLinkMainDocPreviewApprovalAudit, "Click on Main Document hyperlink.",
				"<div><b>*</b> Main Document hyperlink sould be clicked."
						+ "<div><b>*</b> Main Document preview should be displayed.",
				"Main Document hyperlink." + "<div><b>*</b> Main Document preview is displayed.",
				"Main Document hyperlink");
		TimeUtil.longwait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		driver.switchTo().parentFrame();
		click2(btnclosepreview, "Click on Preview close icon.",
				"<div><b>*</b> Preview close icon should be clicked."
						+ "<div><b>*</b> Document preview should be closed."
						+ "<div><b>*</b> Document List screen should be displayed.",
				"Preview close icon" + "<div><b>*</b> Document preview is closed."
						+ "<div><b>*</b> Document List screen is displayed.",
				"Preview close icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		click2(btndownload, "Click on Download button.",
				"<div><b>*</b> Download button should be clicked."
						+ "<div><b>*</b> Remarks/Reasons window should be displayed.",
				"Download button." + "<div><b>*</b> Remarks/Reasons window is displayed.", "Download button");
		TimeUtil.shortWait();
		sendKeys(txtBoxRemarksReasons, "Enter valid data into the Remarks/Reasons textbox.",
				testData.get("textmessage"), "Entered data should be displayed in the Remarks/Reasons textbox.",
				"Remarks/Reasons", "Remarks/Reasons");
		click2(btnOk, "Click on Ok button.",
				"<div><b>*</b> Ok button should be clicked." + "<div><b>*</b> Document should be downloaded.",
				"Ok button." + "<div><b>*</b> Document is downloaded.", "Ok button");
		TimeUtil.longwait();
	}

}
