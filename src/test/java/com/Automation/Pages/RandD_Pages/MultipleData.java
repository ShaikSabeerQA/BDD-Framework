package com.Automation.Pages.RandD_Pages;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

public class MultipleData extends ActionEngine {
	String document_Type;
	String description;

	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.configuration)
	WebElement configurationMenu;

	@FindBy(xpath = LocatorsRepository.configuration_Initiate)
	WebElement initiateMenu;

	@FindBy(xpath = LocatorsRepository.documentType_Menu)
	WebElement documentTypeMenu;

	@FindBy(xpath = LocatorsRepository.searchThisPageTxtBx)
	WebElement searchThisPg_TxtBx;

	@FindBy(xpath = LocatorsRepository.radioButton)
	WebElement radioButton;

	@FindBy(xpath = "//a[text()='Single Document Type']")
	WebElement singleDocType;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_CopyFrmExst']")
	WebElement importFromExistingdoc_AddItem;

	@FindBy(id = "DocumentType_CopyFrmExstbtnClientSearch")
	WebElement clientSrch_importFromExistingdoc;

	@FindBy(id = "DocumentType_CopyFrmExstbtnAdvSearch")
	WebElement advanceSrch_importFromExistingdoc;

	@FindBy(id = "DocumentType_CopyFrmExst_FindTxt")
	WebElement docTypeTxtBx_importFromExistingdoc;

	@FindBy(id = "DocumentType_CopyFrmExst_DisplayBtn")
	WebElement applyBtn_importFromExistingdoc;

	@FindBy(id = "DocumentType_CopyFrmExst_selectBtn")
	WebElement addBtn_importFromExistingdoc;

	@FindBy(xpath = "//span[@class='popup-value-item-close DocumentType_CopyFrmExstremove-singlepopup']")
	WebElement deselect_importFromExistingdoc;

	@FindBy(id = "DocumentType_DocumentTypeCode")
	WebElement docType_TextBx;

	@FindBy(id = "DocumentType_DocumentTypeDesc")
	WebElement description_TextBx;

// -------------------------common configurations------------------------
	@FindBy(xpath = "//h6[text()='Common Configurations']")
	WebElement commonCofiguration_Btn;

	@FindBy(xpath = "//label[@for='UniCodeTypeRD_0']")
	WebElement userDefined_btn;

	@FindBy(xpath = "//label[@for='UniCodeTypeRD_1']")
	WebElement partiallyUserDefined_btn;

	@FindBy(xpath = "//span[@id='select2-DocumentType_NoOfDigitsForRunningNumber-container']")
	WebElement noOfDigitsRunningNum_dd;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']")
	WebElement noOfDigitsRunningNum_txtBox;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_NoOfDigitsForRunningNumber-results']/child::li[1]")
	WebElement noOfDigitsRunningNum_option;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_Prefix']")
	WebElement prefixAddItemBtn;

	@FindBy(xpath = "//span[@id='pageTitle' and text()='Unique Code Binding Fields']")
	WebElement prefixPageTitle;

	@FindBy(xpath = "//span[@id='DocumentType_PrefixbtnClientSearch']")
	WebElement clientSearchBtn_prefix;

	@FindBy(xpath = "//div[@id='DocumentType_Prefixquick-search-div']/descendant::input")
	WebElement clientSearchTxtBox_prefix;

	@FindBy(xpath = "//div[@id='modalBody_DocumentType_Prefix']/descendant::button")
	WebElement addButton_Prefix;

	@FindBy(xpath = "//tbody[@id='DocumentType_Prefix_tblSelectedItems']/ancestor::div[@class='multi-popup-row-panel2']/descendant::th")
	WebElement selectedItems_Label;

	@FindBy(xpath = "//tbody[@id='DocumentType_Prefix_tblSelectedItems']/ancestor::div[@class='multi-popup-row-panel2']/descendant::th[2]")
	WebElement clearAll_Label;

	@FindBy(xpath = "//button[@id='DocumentType_Prefix_selectBtn']")
	WebElement addButton_prefix;

	@FindBy(xpath = "//span[@id='select2-DocumentType_NoOfDigitsForVersionNumber-container']")
	WebElement noOfDigitsVersionNum_dd;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement noOfDigitsVersionNum_txtBox;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_NoOfDigitsForVersionNumber-results']/child::li[1]")
	WebElement noOfDigitsVersionNum_option;

	@FindBy(xpath = "//span[@id='select2-DocumentType_VersionStart-container']")
	WebElement versionNumStratsFrom_dd;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement versionNumStratsFrom_TxtBox;

	
	public void documentTypeConfi_With_0Approval(HashMap<String, String> testData) {
		int s = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(6);
		}
		document_Type = testData.get("documentType") + s;
		description = testData.get("description") + s;
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click4(configurationMenu, "<div><b>*</b> List of menus should be displayed.",
				"<div><b>*</b> List of menus are displayed.", "Configuration menu");
		click4(initiateMenu, "<div><b>*</b> List of menus should be displayed.",
				"<div><b>*</b> List of menus are displayed.", "Initiate menu");
		click4(documentTypeMenu,
				"<div><b>*</b> Document Category Selection screen along with 'Single Document Type' "
						+ "and 'Mutli Document Type' buttons should be displayed.",
				"<div><b>*</b> Document Category Selection screen along with 'Single Document Type' "
						+ "and 'Mutli Document Type' buttons is displayed.",
				"Document Type");
		switchToBodyFrame(driver);
		click4(singleDocType, "<div><b>*</b> Document Type Registration Initiation screen should be displayed.",
				"<div><b>*</b> Document Type Registration Initiation screen is displayed.",
				"Single Document Type button");
		click4(importFromExistingdoc_AddItem, "<div><b>*</b> Document Type window should be displayed.",
				"<div><b>*</b> Document Type window is displayed.",
				"Add Item Button of Import From Existing Document Properties");
		click4(clientSrch_importFromExistingdoc, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
				"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
		sendKeys(searchThisPg_TxtBx, "Enter valid Document Type into ‘Search this Page’ search textbox.",
				testData.get("documentTypeExisting"),
				"<div><b>*</b> Document Type should be entered and displayed into ‘Search this Page’ search textbox.</div>",
				"Document Type", "‘Search this Page’ search textbox");
		sendKeys(docTypeTxtBx_importFromExistingdoc, "Enter valid Document Type into Document Type textbox.",
				testData.get("documentTypeExisting"),
				"<div><b>*</b> Document Type should be entered and displayed into Document Type textbox.</div>",
				"Document Type", "Document Type textbox");

		click4(applyBtn_importFromExistingdoc, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply Button");
		click4(radioButton, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				"Radio button of Document Type");
		click4(addBtn_importFromExistingdoc, "<div><b>*</b> Document Type window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected Document Type should be displayed against Import From Existing Document Properties field.",
				"<div><b>*</b> Document Type window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected Document Type is getting displayed against Import From Existing Document Properties field.",
				"Add button");
		TimeUtil.mediumWait();
		click4(deselect_importFromExistingdoc,
				"<div><b>*</b> The selected document type against Import "
						+ "From Existing Document Properties field should be deselected.",
				"<div><b>*</b> The selected document type against Import From"
						+ " Existing Document Properties field is deselected.",
				"Deselect icon against" + " Import From Existing Document Properties field");
		TimeUtil.mediumWait();

		sendKeys(docType_TextBx, "Enter valid Document Type into Document Type textbox.", document_Type,
				"<div><b>*</b> Document Type should be entered and displayed into the Document Type textbox.</div>",
				"Document Type", "Document Type textbox");
		sendKeys(description_TextBx, "Enter valid Document Type into Document Type textbox.", description,
				"<div><b>*</b> Document Type should be entered and displayed into the Document Type textbox.</div>",
				"Document Type", "Document Type textbox");
		click4(commonCofiguration_Btn, "<div><b>*</b> All the available fields should be displayed.",
				"<div><b>*</b> All the available fields are displayed.", "Common Configurations Tab");
		click4(noOfDigitsVersionNum_dd, "<div><b>*</b> Digit options along with textbox should be displayed.",
				"<div><b>*</b> Digit options along with textbox is displayed.",
				"No. Of Digits For Version Number Dropdown");
		sendKeys(noOfDigitsVersionNum_txtBox, "Enter valid digit into textbox.", testData.get("versionDigits"),
				"<div><b>*</b> Digit should be entered and displayed into the textbox.</div>",
				"No. Of Digits For Version Number textbox", "No. Of Digits For Version Number textbox");
		click4(noOfDigitsVersionNum_option,
				"<div><b>*</b> The selected option should be displayed against "
						+ "No. Of Digits For Version Number field.",
				"<div><b>*</b> The selected option is getting displayed against "
						+ "No. Of Digits For Version Number field",
				"appearded option.");
		click4(versionNumStratsFrom_dd,
				"<div><b>*</b> The selected option should be displayed against " + "Version No. Starts From field.",
				"<div><b>*</b> The selected option is getting displayed against " + "Version No. Starts From field.",
				"appearded option" + testData.get("versionNumStartsWith"));
		sendKeys(versionNumStratsFrom_TxtBox, "Enter valid digit into textbox.", testData.get("versionNumStartsWith"),
				"<div><b>*</b> Digit should be entered and displayed into the textbox.</div>",
				"Version No. Starts From textbox", "Version No. Starts From textbox");
	
	}

}