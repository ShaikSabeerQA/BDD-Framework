package com.Automation.Pages.DCFlow_For_ImportedDocument_DC_Flow320V;

import java.util.HashMap;

import org.openqa.selenium.JavascriptExecutor;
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

public class User_Group_MappingAdding_Remove_320Version_DC extends ActionEngine {

	JavascriptExecutor js = (JavascriptExecutor) driver;
	JavascriptExecutor jse1 = (JavascriptExecutor) driver;
	ESign esign = PageFactory.initElements(driver, ESign.class);
	String SkipThisFieldText = "null";
	WebElement Ele;

	@FindBy(xpath = LocatorsRepository.docsIQIcon)
	WebElement docsiQIcon;

	// search this page txt box
	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBxSearchThisPage;

	@FindBy(xpath = "//div[@class='arrow-left position-absolute']/following-sibling::a[text()='System Manager']")
	WebElement menuSystemManger;

	@FindBy(xpath = "//a[text()='Admin & Security']")
	WebElement menuAdmin_security;

	@FindBy(xpath = "//a[text()='Admin & Security']/following-sibling::ul/child::li/a[text()='Initiate']")
	WebElement menu_Initiatite;

	@FindBy(xpath = "//a[@id='DMS_System Manager_Admin & Security_MENU0152_MENU0095']")
	WebElement webmenu_UsergroupMapping;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement btnClientSearch;

	@FindBy(xpath = "//input[@class='form-control caliber-textbox']")
	WebElement txtBoxClientSearch;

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
	@FindBy(xpath = "//input[@id='PageSize']")
	WebElement txtBoxRecPerPage;

	@FindBy(xpath = "//span[@id='PageSize-error']")
	WebElement errRecPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblpageNo;

	// text box page no
	@FindBy(xpath = "//input[@id='PageNo']")
	WebElement txtBoxPageNo;

	@FindBy(xpath = "//span[@id='PageNo-error']")
	WebElement errPageNNo;

	// search by label
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement ddSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//li[text()='Top 250 Records']")
	WebElement ddAppTopRec;

	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement btnApplyApp;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='User ID']")
	WebElement labelUserId;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement useridTextbox;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='User Name']")
	WebElement labelUserName;

	@FindBy(id = "SrhDescription")
	WebElement textboxUSername;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='Role']")
	WebElement labelRole;

	@FindBy(id = "SrhDescription2")
	WebElement textboxRole;

	@FindBy(xpath = "//table[@id='ListTab']/thead/following-sibling::tbody/tr/child::td/a")
	WebElement useridvalue;

	@FindBy(xpath = "//input[@id='UserGrpMapWithUser_Description']")
	WebElement Descriptiontextbox;

	@FindBy(xpath = "//input[@id='SearchTxt']")
	WebElement uniquecodetextbox;

	@FindBy(xpath = "//input[@id='UserGrpMapWithUser_userGroupLists_150__NewChkSelected']")
	WebElement unicodecheckbox;

	@FindBy(xpath = "//input[@id='UserGrpMapWithUser_userGroupLists_150__OldChkSelected']/preceding-sibling::input")
	WebElement unicodecheckboxOldValue;

	@FindBy(xpath = "//textarea[@id='UserGrpMapWithUser_Remarks']")
	WebElement remarkes_reasonstextbox;

	@FindBy(xpath = "//input[@id='TrnClsJson']/parent::div/child::button[@id='btnSubmit']")
	WebElement usergroupsubmitbutton;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	public static String initUsername = "";

	public void User_Group_MappingRegistration_320V(HashMap<String, String> testData) {

//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
//				ConfigsReader.getPropValue("320InitiatorId_ST"), ConfigsReader.getPropValue("320Initiatorpwd_ST"));
//		plantSelection.plant1_320();
		switchToDefaultContent(driver);
		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.",
				"<div><b>*</b> Docs-iq icon should be clicked.</div>"
						+ "<div><b>*</b> Document Manager menu should be displayed.</div>",
				"docs-iq icon.</div>" + "<div><b>*</b> Document Manager menu is displayed.</div>", "docs-iq Icon");

		click4(menuSystemManger, "</div><b>*</b> List of Available menus should be displayed.</div>",
				"<div><b>*</b> List of Available Menus are displayed.</div>", "System Menager Menu");
		click4(menuAdmin_security,
				"<div><b>*</b> List of available   menus should be displayed.</div> <div><b>*</b> Initiate menu should be available.</div>",
				"<div><b>*</b> List of available   menus are displayed.</div> <div><b>*</b> Initiate menu is available.</div>",
				"Admin & Security menu");

		click4(menu_Initiatite,
				"<div><b>*</b> List of available   menus should be displayed.</div> <div><b>*</b> User Group Mapping menu should be available.</div>",
				"<div><b>*</b> List of available   menus are displayed.</div> <div><b>*</b> User Group Mapping menu is available.</div>",
				"Initiate menu");

		click4(webmenu_UsergroupMapping, "<div><b>*</b> Users List Screen should be displayed.</div>",
				"<div><b>*</b> Users List screen is displayed.</div>", "User Group Mapping menu");
		switchToBodyFrame(driver);
		click2(btnClientSearch, "Click on 'Search This Page' icon.", CommonStrings.SearchThisPageIcon_AC.getValue(),
				CommonStrings.SearchThisPageIcon_AR.getValue(), CommonStrings.SearchThisPageIcon_Sc.getValue());
		waitForElementVisibile(txtBxSearchThisPage);

		String User_name = Constants.users320ID;

		// String user_Name = User_name.substring(0, User_name.length() - 18);
		sendKeys(txtBxSearchThisPage, "Enter valid data into the ‘Search This Page’ search textbox.", User_name + "%",
				"Entered data should be displayed in the ‘Search This Page’ search textbox.", "Unique Code",
				"Unique Code ");

		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced search icon");
		click2(btnAdvancedSearch, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced search icon");
		highLightEle(driver, btnAdvancedSearch, "Advanced Search button", test);
		highLightEle(driver, btnTotalRecord, "Total Records button", test);
		highLightEle(driver, lblRecordsPerPage, "Record Per Page Label", test);
		highLightEle(driver, txtBoxRecPerPage, " Record Per Page Textbox", test);
		highLightEle(driver, lblpageNo, "Page Number Label", test);
		highLightEle(driver, txtBoxPageNo, " Page Number textbox", test);
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		highLightEle(driver, ddSearchBy, "Search By Dropdown", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click2(ddAppTopRec, "Click on Top 250 Records option.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), CommonStrings.Top250Records_AR.getValue());
		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");
		highLightEle(driver, lblSearchBy, "Search By Label", test);
		click2(ddSearchBy, "Click Search By Dropdown.", CommonStrings.searchByDropdown_AR.getValue()
				+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
				+ " should be displayed.</div>",
				"Search By Dropdown."
						+ "<div><b>*</b> The options to search with 'Top 250 Records', 'User Id', 'User Name' and 'Role'"
						+ " are displayed.</div>",
				"Search By Dropdown");
		click4(labelUserId, "<div><b>*</b> User Id textbox should be displayed.</div>",
				"<div><b>*</b> User Id textbox is displayed.</div>", "User Id option");

		sendKeys(useridTextbox, "Enter valid User Id into User Id textbox", User_name,
				"Entered data should be displayed in a textbox", "User Id", "User Id textbox");

		click2(btnApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(btnTotalRecord, "Click on ‘Total Records Count’ icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, ttlRcrdCountMsg, "Total Record Count Message.", test);
		click2(btnRcrdsCountCls, "Click on Total Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Total Records Count Close icon");

		TimeUtil.shortWait();
		click4(useridvalue,
				"<div><b>*</b> User Group Mapping Registration Initiation screen should be displayed.</div>",
				"<div><b>*</b> User Group Mapping Registration Initiation screen is displayed.</div>",
				"User Id value hyperlink");
		sendKeys(Descriptiontextbox, "Enter valid data into Description textbox", User_name,
				"Entered data should be displayed in a textbox", "Description", "Description textbox");

		String ApproveruserGroup = Constants.usersGroup320_APP;

		sendKeys(uniquecodetextbox, "Enter valid Unique Code into Unique Code textbox", ApproveruserGroup,
				"Entered data should be displayed in a textbox", "Unique Code", "Unique Code textbox");

		if (unicodecheckboxOldValue.isSelected()) {

//			click4(unicodecheckbox, "<div><b>*</b> Unique Code value checkbox should be checked.</div>",
//					"<div><b>*</b> Unique Code value checkbox is checked.</div>", "Unique Code value checkbox");

			click4(unicodecheckbox, "<div><b>*</b> Unique Code value checkbox should be Unchecked.</div>",
					"<div><b>*</b> Unique Code value checkbox is Unchecked.</div>", "Unique Code value checkbox");
			sendKeys(remarkes_reasonstextbox, "Enter valid data into Remarks / Reasons textbox", "Initiated",
					"Entered data should be displayed in a textbox", "Reamarks / Reasons", "Unique Code textbox");
			click4(usergroupsubmitbutton, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
					"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		}

		else {

			click4(unicodecheckbox, "<div><b>*</b> Unique Code value checkbox should be checked.</div>",
					"<div><b>*</b> Unique Code value checkbox is checked.</div>", "Unique Code value checkbox");
			sendKeys(remarkes_reasonstextbox, "Enter valid data into Remarks / Reasons textbox", "Initiated",
					"Entered data should be displayed in a textbox", "Reamarks / Reasons", "Unique Code textbox");
			click4(usergroupsubmitbutton, "<div><b>*</b> e-sign pop-up should be displayed if configured.</div>",
					"submit button.</div>" + "<div><b>*</b> e-sign pop-up is displayed.</div>", "Submit button");
		}

		System.out.println(unicodecheckboxOldValue.isSelected());

		TimeUtil.shortWait();
//
//		WebElement ele = driver.findElement(By.xpath("//input[@id='UserESignUName']"));
//		initUsername = ele.getAttribute("value");
//		System.out.println(initUsername);
		ESign esign = PageFactory.initElements(driver, ESign.class);
		esign.e_Sign(ConfigsReader.getPropValue("ApproverPswd"),
				"<div><b>*</b> User Group Mapping Registration Initiated User"
						+ "Id:{User Id} should be displayed as confirmation message.</div>",
				"<div><b>*</b>User Group Mapping Registration Initiated User"
						+ "Id:{User Id} is displayed as confirmation message..</div>");
		TimeUtil.shortWait();

		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button.",
				"<div><b>*</b> Done button should be clicked.</div> "
						+ "<div><b>*</b> User List screen should be displayed.</div>",
				"Done button.</div>" + "<div><b>*</b> User List screen is displayed.</div>", "Done button");
		//Docsloginpage.docsiqlogout();
//		Docsloginpage.loginToApplication(ConfigsReader.getPropValue("320Company"),
//				ConfigsReader.getPropValue("320ApproverId_ST"), ConfigsReader.getPropValue("320Approverpwd_ST"));
//		plantSelection.plant1_320();

	}

}
