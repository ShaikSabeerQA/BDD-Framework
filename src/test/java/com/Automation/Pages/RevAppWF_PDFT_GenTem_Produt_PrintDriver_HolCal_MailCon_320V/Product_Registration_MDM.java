package com.Automation.Pages.RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

public class Product_Registration_MDM extends ActionEngine {

	public String[] initiatedBy;
	WebElement existingUnqucode;
	public String uniqueCode;
	public String name;
// Menu Navigation to Product Registration, Modification, Status change and Audit trails Objects
	@FindBy(xpath = LocatorsRepository.icon_MDM)
	WebElement icon_MDM;

	@FindBy(xpath = LocatorsRepository.menu_master_MDM)
	WebElement menu_Master;

	@FindBy(xpath = "(//a[text()='Product'])[1]")
	WebElement menu_Product;

	@FindBy(xpath = "//a[@id='MDM_MASTMOD_MST_PRD_REGMEN']")
	WebElement menu_Product_Registration;

	@FindBy(xpath = "//a[@id='MDM_MASTMOD_MST_PRD_MODMEN']")
	WebElement menu_Product_Modification;

	@FindBy(xpath = "//a[@id='MDM_MASTMOD_MST_PRD_STCHMEN']")
	WebElement menu_Product_StatusChange;

	@FindBy(xpath = "//a[@id='MDM_MASTMOD_MST_PRD_AUDMEN']")
	WebElement menu_Product_Audittrails;

//----------Product Registration Screen Objects-----------------------------

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement screenName_productRegistration;

	@FindBy(xpath = "//input[@id='MST_PRD_CTF_002']")
	WebElement txtBox_UniqueCode;

	@FindBy(xpath = "//input[@id='MST_PRD_CTF_001']")
	WebElement txtBox_Name;

	@FindBy(xpath = "//input[@id='MST_PRD_CTF_003']")
	WebElement txtBox_GenericName;

	@FindBy(xpath = "//span[@id='select2-MST_PRD_CTF_004-container']")
	WebElement dropdown_MaterialType;

	@FindBy(xpath = "//span[@class='select2-results']/descendant::li[2]")
	WebElement raw_MaterialType;// Row material option selection

	@FindBy(xpath = "//input[@id='FIELD1']")
	WebElement txtBox_RetestPeriod;

	@FindBy(xpath = "//input[@id='FIELD2']")
	WebElement txtBox_ShelfLife;

	@FindBy(xpath = "//textarea[@id='FIELD3']")
	WebElement txtBox_MaterialGroup;

	@FindBy(xpath = "//button[@id='FIELD4_button']")
	WebElement datePick_ValidFrom;

	@FindBy(xpath = "(//table[@class='table-condensed']/thead/following::tbody/child::tr/child::td[@class='today active start-date active end-date available'])[1]")
	WebElement datepick_ValidfromTodayDate;

	@FindBy(xpath = "(//div[@class='ranges']/child::ul/child::li[text()='Yesterday'])[1]")
	WebElement datepick_ValidfromYesterdayDate;

	@FindBy(xpath = "//textarea[@id='FIELD5']")
	WebElement txtBox_OldMaterialNumber;

	@FindBy(xpath = "//button[@id='FIELD6_button']")
	WebElement datePick_ValidUpto;

	@FindBy(xpath = "(//table[@class='table-condensed']/thead/following::tbody/child::tr/child::td[@class='today active start-date active end-date available'])[2]")
	WebElement datepick_ValidUptoTodayDate;

	@FindBy(xpath = "(//table[@class='table-condensed']/thead/following::tbody/child::tr/child::td[@class='today active start-date active end-date available'])[2]/following-sibling::td[1]")
	WebElement datepick_ValidUptoNextDayDate;

	@FindBy(xpath = "((//div[@class='ranges'])[2]/child::ul/child::li[text()='Yesterday'])[1]")
	WebElement datepick_ValidUptoYesterdayDate;

	@FindBy(xpath = "//input[@id='FIELD7']")
	WebElement txtBox_UnitOfIssue;

	@FindBy(xpath = "//input[@id='FIELD8']")
	WebElement txtBox_Currency;

	@FindBy(xpath = "//input[@id='FIELD9']")
	WebElement txtBox_StorageLocation;

	@FindBy(xpath = "//input[@id='FIELD10']")
	WebElement txtBox_UnitOfMeasurement;

	@FindBy(xpath = "//textarea[@id='txtRemarks']")
	WebElement txtBox_Remarks;

	@FindBy(xpath = "//button[@id='btnSubmit_1']")
	WebElement btn_Submit;

	@FindBy(xpath = "//div[@id='screenactionbuttons']/child::button[@id='btnSave']")
	WebElement btn_Save;

	@FindBy(xpath = "//button[@class='btn caliber-button-primary caliber-button-sm caliber-button-auto bootbox-accept']")
	WebElement confirm_Ok;

	@FindBy(xpath = "//button[@id='existingList']")
	WebElement btn_ViewExisting;

	@FindBy(xpath = "//span[@id='cfnMsg_ObjectName']/parent::span/parent::div")
	WebElement productRegConfirmation_message;

	@FindBy(xpath = "//input[@class='form-control input-sm  mb-1 esign-label-signby']")
	WebElement SignedBy;

	@FindBy(xpath = "//a[@id='cfnMsg_Next']")
	WebElement btn_Done;

	// ------------------------------Product existing Screen----------------

	@FindBy(xpath = "//div[@id='quickSearch']/parent::div/preceding-sibling::span")
	WebElement screenName_ProductExisting;

	// Below Search Filters at Reusable at Product existing and product audit trails

	@FindBy(xpath = "//table[@id='ReportTab']/descendant::input[@name='MST_PRD_CTF_002']")
	WebElement filter_UniqueCode;

	@FindBy(xpath = "//table[@id='ReportTab']/descendant::input[@name='MST_PRD_CTF_001']")
	WebElement filter_Name;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement filter_InitiatedBy;

	@FindBy(xpath = "//div[@class='date-range-group input-group input-group-sm']")
	WebElement filter_InitiatedOn;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement IconCalendar_InitiatedOn;// --------->To click on Calendar Icon

	@FindBy(xpath = "//div[@class='daterangepicker ltr show-ranges show-calendar opensleft']/descendant::li[text()='Last 7 Days']")
	WebElement dateSelection_7days;// -----------------> To click on Calendar Icon

	@FindBy(xpath = "//button[@class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement calendarSelection_ApplyButton;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement filter_InitiatedOnCalenderIcon;

	@FindBy(xpath = "//button[@id='btnResetListFilter']")
	WebElement btn_Cancel;

	@FindBy(xpath = "//button[@id='btnSubmitListFilter']")
	WebElement btnSearchFilter_Apply;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement searchOption_SearchThisPageIcon;

	@FindBy(xpath = "//div[@id='quickSearch']/child::input")
	WebElement txtBox_SearchThisPage;

	@FindBy(xpath = "//span[@id='btnAdvSearch']")
	WebElement searchOption_AdvancedSearch;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']")
	WebElement searchOption_RecordsCount;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement popUp_RecordsCountClose;

	@FindBy(xpath = "//div[@id='quickSearch']/following-sibling::span")
	WebElement btn_ProductExistingClose;

	// -----------> Product Particulars screen Objects<------------------

	@FindBy(xpath = "//body[@class='fixed-left']/descendant::div[@class='sub-page-layout-header-title']")
	WebElement screenName_ProductParticularsForRegisteredProduct;

	@FindBy(xpath = "//div[@class='audit-revision-region']")
	WebElement ele_RevisionNumberField;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']")
	WebElement btn_back_productParticulars;

//Values objects in product can be  reused

//--------------Product Audit Trails---------------

	/* txtBox_Remarks, btn_Submit, btn_Back --> reusable method */

	@FindBy(xpath = "//body[@class='fixed-left']/descendant::span[@id='pageTitle']")
	WebElement screenName_productViewExisting;

	@FindBy(xpath = "//div[@id='ReportTab_wrapper']/ancestor::section/preceding::header/descendant::div[@class='sub-page-layout-header-title']/child::span")
	WebElement screenName_ProductAudittrails;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement screenName_RegisteredproductAudittrails;

	@FindBy(xpath = "(//span[@class='text-ellipsis'])[1]")
	WebElement registered_ucode;

//-------->values

	@FindBy(xpath = "//span[@id='MST_PRD_CTF_002_VAL']")
	WebElement value_UniqueCode;
	@FindBy(xpath = "//span[@id='MST_PRD_CTF_001_VAL']")
	WebElement value_Name;

	@FindBy(xpath = "//span[@id='MST_PRD_CTF_003_VAL']")
	WebElement value_GenericName;

	@FindBy(xpath = "//span[@id='MST_PRD_CTF_004_VAL']")
	WebElement value_MaterialType;

	@FindBy(xpath = "(//span[@id='_VAL'])[1]")
	WebElement value_ReTestPeriod;

	@FindBy(xpath = "	(//span[@id='_VAL'])[2]")
	WebElement value_ShelfLife;

	@FindBy(xpath = "	(//span[@id='_VAL'])[3]")
	WebElement value_MaterialGroup;

	@FindBy(xpath = "	(//span[@id='_VAL'])[4]")
	WebElement value_ValidFrom;

	@FindBy(xpath = "	(//span[@id='_VAL'])[5]")
	WebElement value_OldMaterialNumber;

	@FindBy(xpath = "	(//span[@id='_VAL'])[6]")
	WebElement value_ValidUpTo;

	@FindBy(xpath = "	(//span[@id='_VAL'])[7]")
	WebElement value_UnitOfIssue;

	@FindBy(xpath = "	(//span[@id='_VAL'])[8]")
	WebElement value_Currency;

	@FindBy(xpath = "	(//span[@id='_VAL'])[9]")
	WebElement value_StorageLocation;

	@FindBy(xpath = "(//span[@id='_VAL'])[10]")
	WebElement value_UnitOfMeasurement;

	@FindBy(xpath = "//span[@class='inline-block caliber-sub-title-1']/preceding::h6")
	WebElement final_Status;

	@FindBy(xpath = "//div[@class='left-side']")
	WebElement events_section;

	@FindBy(xpath = "//div[@class='approve-status']")
	WebElement approval_status;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement productAudittrails_close;
	// String uniquecode1 = null;

	public void productRegistrationInititaion(HashMap<String, String> testData) throws InterruptedException {

		implicitShortWait();

		// For random UniqueCode and Name generation
		String productUniqueCode;
		String productName;
		int randomNum;
		productUniqueCode = testData.get("uniquecode").trim();
		productName = testData.get("name").trim();
		randomNum = TextUtils.randomNumber(3);

		uniqueCode = productUniqueCode + randomNum;
		name = productName + randomNum;

//Navigation Registration
		click4(icon_MDM, CommonStrings.MDM_icon_AC.getValue(), CommonStrings.MDM_icon_AR.getValue(), "MDM Icon");

		click4(menu_Master,
				CommonStrings.Master_menu_AC.getValue() + "<div><b>*</b> 'Product' menu should be available.</div>",
				CommonStrings.Master_menu_AR.getValue() + "<div><b>*</b> 'Product' menu is available.</div>",
				"Master Menu");

		click4(menu_Product,
				CommonStrings.Product_menu_AC.getValue()
						+ "<div><b>*</b> 'Registration' menu should be available.</div>",
				CommonStrings.Product_menu_AR.getValue()
						+ "<div><b>*</b> 'Registration' menu is available displayed.</div>",
				"Product Menu");

		click4(menu_Product_Registration, CommonStrings.ProductRegistration_menu_AC.getValue(),
				CommonStrings.ProductRegistration_menu_AR.getValue(), "Product Registration menu");

		switchToBodyFrame(driver);

		highLightEle(driver, screenName_productRegistration, "Product Registration Inititaion", test);

		sendKeys(txtBox_UniqueCode, "Enter the valid unique code in the 'Unique code' text box", uniqueCode,
				" Entered unqiue code should be displayed in the 'Unique code' text box.", "Unique Code",
				"Unique Code textbox");

		sendKeys(txtBox_Name, "Enter the valid name  in the 'Name' text box", name,
				" Entered name should be displayed against the 'Name' text box.", "Name", "Name text box");

		sendKeys(txtBox_GenericName, "Enter the valid generic name in the  'Generic Name' text box",
				testData.get("genericName"),
				"Entered generic name should be displayed in the 'Generic Name' text box. ", "Generic Name",
				"Generic name text box");

		click4(dropdown_MaterialType,
				"<div><b>*</b> Drop down should be clicked and available material options should be displayed</div>",
				"<div><b>*</b> Drop down is clicked and available material options are displayed</div>",
				"Material Type Dropdown");

		click4(raw_MaterialType,
				"<div><b>*</b> Raw material option should be selected and displayed against material type field.</div>",
				"<div><b>*</b> Raw material option is selected and displayed against material type field.</div>",
				"Raw Material Type");

		sendKeys(txtBox_RetestPeriod, "Enter the valid  retest period in the 'Retest Period' text box",
				testData.get("retestPeriod"),
				"Entered retest period should be displayed in the 'Retest Period' text box. ", "Retest Period",
				"Retest Period Field");

		sendKeys(txtBox_ShelfLife, "Enter the valid value shelf life in the ' Shelf Life' text box",
				testData.get("shelfLife"),
				" Entered shelf life value should be displayed in the  ' Shelf Life' text box.", "Shelf Life",
				"Shelf Life Field");

		scrollToViewElement(txtBox_GenericName);

		sendKeys(txtBox_MaterialGroup, "Enter the valid  material group  in the 'Material Group' text box",
				testData.get("materialGroup"),
				"Entered material group value should be displayed in the 'Material Group' text box.", " Material Group",
				"Material Group Field");

		click4(datePick_ValidFrom,
				"<div><b>*</b> Valid From Calender  should be displayed along with dates for selection.</div>",
				"<div><b>*</b> Valid From Calender  is displayed along with dates for selection..</div>",
				"Valid From Date Field");

		click4(datepick_ValidfromTodayDate,
				"<div><b>*</b> Yesterday's date Should be selected and displayed against Valid From Date Field.</div>",
				"<div><b>*</b> Yesterday's date is selected and displayed against Valid From Date Field</div>",
				"Valid From Date");
		scrollToViewElement(txtBox_RetestPeriod);

		sendKeys(txtBox_OldMaterialNumber, "Enter the valid old material number in the 'Old Material Number' text box",
				testData.get("oldMaterialNumber"),
				" Entered old material number  should be displayed in the 'Old Material Number'  text box.",
				"'Old Material Number' ", "Old Material Number Field");

		click4(datePick_ValidUpto, "<div><b>*</b> Valid Upto Calender Option Should be displayed.</div>",
				"<div><b>*</b> Valid Upto Calender Option is displayed.</div>", "Valid Upto Date Field");

		click4(datepick_ValidUptoNextDayDate,
				"<div><b>*</b> Valid upto date should be selected and displayed against 'Valid Upto' Field.</div>",
				"<div><b>*</b> Valid Upto date is selected and displayed against 'Valid Upto Date' Field.</div>",
				"Valid Upto Date");

		sendKeys(txtBox_UnitOfIssue, "Enter the valid unit of issue in the ' Unit of issue'  text box",
				testData.get("unitOfIssue"),
				" Entered Unit of issue value should be displayed in the ' Unit of issue' text box.", " Unit of issue",
				"Unit of issue Field");

		implicitShortWait();

		sendKeys(txtBox_Currency, "Enter the valid currency  in the 'Curreny' text box", testData.get("currency"),
				"Entered curreny  should be displayed in the 'Curreny' text box.", "Curreny", "Currency Field");

		implicitShortWait();

		sendKeys(txtBox_StorageLocation, "Enter the valid storage location  in the 'Storage Location' text box",
				testData.get("storageLocation"),
				"Entered storage location should be displayed in the 'Storage Location' text box. ", "Storage Location",
				"Strorage Location Field");

		sendKeys(txtBox_UnitOfMeasurement,
				"Enter the valid unit of measurement  in the ' Unit Of Measurement' text box",
				testData.get("unitOfMeasurement"),
				" Entered unit of measurement should be displayed in the 'Unit Of Measurement' text box.",
				"Unit Of Measurement", "Unit Of Measuremnt Field");

		scrollToViewElement(txtBox_OldMaterialNumber);

		sendKeys(txtBox_Remarks, "Enter the valid remarks  in the  'Remark(s)/Reason(s)' text box",
				testData.get("remarks"), CommonStrings.RemarkOrReasons_AR.getValue(), "Remark(s)/Reason(s)",
				"Remark(s)/Reason(s) Field");

		click4(btn_Save, CommonStrings.Submit_with_esign_AC.getValue(), CommonStrings.Submit_with_esign_AR.getValue(),
				"Save Button");

		Esign(ConfigsReader.getPropValue("PasswordMDM1"));

		implicitMediumWait();

		click4(confirm_Ok, "<div><b>*</b> Screen should be re-directed to Product Registration Initiation.</div>",
				"<div><b>*</b> Screen re-directs to Product Registration Initiation.</div>", "Confirmation 'OK'");

		implicitMediumWait();

		click4(btn_Submit, CommonStrings.Submit_with_esign_AC.getValue(), CommonStrings.Submit_with_esign_AR.getValue(),
				"Submit Button");
		/*
		 * // Getting InitiatedBy from product registration e-sign window- Self
		 * implemented String str = SignedBy.getAttribute("value");
		 * 
		 * initiatedBy = str.split("\\(");
		 * 
		 * String iniatitedByUsername = initiatedBy[0];// Will use this value in search
		 * filters
		 */
//		String iniatitedByUsername = initiatedBy(SignedBy); // For getting user name from e-sign window

		Esign(ConfigsReader.getPropValue("PasswordMDM1"));

		highLightEle(driver, productRegConfirmation_message, " Product Registration Confirmation Message", test);

		click4(btn_Done, "<div><b>*</b> Product Registration Inititaion screen should be displayed.</div>",
				"<div><b>*</b> Product Registration Inititaion screen is displayed.</div>", "Done Button");

		// ------------------------------------View
		// Existing------------------------------------

		click4(btn_ViewExisting, "<div><b>*</b> Existing products should be displayed.</div>",
				"<div><b>*</b> Existing products are displayed.</div>", "Product Existing");
		driver.switchTo().frame("ModalDisplayPageFrame");
		highLightEle(driver, screenName_ProductExisting, " Product Existing ", test);
		click4(searchOption_RecordsCount,
				"<div><b>*</b> Registered existing products count should be displayed on a popup message.</div>",
				"<div><b>*</b> Registered existing products count is displayed on a popup message.</div>",
				"Total Record Count");

		click4(popUp_RecordsCountClose, CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountButton_AR.getValue(), "Total Records Close Button");

		click4(searchOption_SearchThisPageIcon, "<div><b>*</b>Search this page text box should be displayed . </div>",
				"<div><b>*</b>Search this page text box is displayed .  </div>", "Search This Page");

		highLightEle(driver, txtBox_SearchThisPage, "Search This Page Text Box", test);

		sendKeys(txtBox_SearchThisPage, " Enter valid data in the 'Search This Page' text box.", uniqueCode,
				" Entered  data should be displayed  'Search This Page' search Field.", "Search This Page",
				"Search This Page Filter");

		txtBox_SearchThisPage.clear();
		click4(searchOption_SearchThisPageIcon, CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search This Page");

		click4(searchOption_AdvancedSearch, CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search");

		click4(searchOption_AdvancedSearch, CommonStrings.Advanced_search_MDM_AC.getValue(),
				CommonStrings.Advanced_search_MDM_AR.getValue(), "Advanced Search");

		sendKeys(filter_UniqueCode, " Enter valid data in the 'Unqiue code' search Field.", uniqueCode + "%",
				" Entered  data should be displayed  in the  'Unqiue code' search Field.", " Unqiue code",
				"Unique Code Search Filter");

		click4(btnSearchFilter_Apply, "<div><b>*</b> Respective record should be  based on search criteria. </div>",
				"<div><b>*</b> Respective record is displayed based on search criteria. </div>", "Apply button");

		// Search With Name Filter

		sendKeys(filter_Name, " Enter valid data in the 'Name' search Field.", name + "%",
				" Entered  data should be displayed in the 'Name' search Field.", " Name", "Name Search Filter");

		click4(btnSearchFilter_Apply, "<div><b>*</b> Respective record should be  based on search criteria. </div>",
				"<div><b>*</b> Respective record is displayed based on search criteria. </div>", "Apply button");

		/*
		 * After issue resolved in search field Initiated by will uncomment this line
		 * sendKeys(filter_InitiatedBy, " Enter valid data in the name search Field.",
		 * iniatitedByUsername,
		 * " Entered  data should be displayed against  initiated by  search Field.",
		 * " Entered  data is displayed against  Initiated by search Field.",
		 * "Initiated By Search Filter");
		 * 
		 * click4(btnSearchFilter_Apply,
		 * "<div><b>*</b> Respective record should be  based on search criteria. </div>"
		 * ,
		 * "<div><b>*</b> Respective record is displayed based on search criteria. </div>"
		 * , "Apply button");
		 */

		click4(IconCalendar_InitiatedOn, "<div><b>*</b> Calendar option should be displayed. </div>",
				"<div><b>*</b>Calendar option is displayed. </div>", " Calendar");

		click4(dateSelection_7days, "<div><b>*</b> Last 7 days date option should be selected. </div>",
				"<div><b>*</b>Last 7 days date option should be selected.  </div>", " Last 7 days Calendar");

//		click4(calendarSelection_ApplyButton,
//				"<div><b>*</b>  Last 7 days date option should be selected in initiated on field. </div>",
//				"<div><b>*</b>Last 7 days date option is selected in initiated on field. </div>", " Apply Button");

		click4(btnSearchFilter_Apply, "<div><b>*</b> Respective record should be  based on search criteria. </div>",
				"<div><b>*</b>Respective records are  based on search criteria. </div>", " Apply Button");

		click4(registered_ucode, "<div><b>*</b> Product particulars screen Should be displayed. </div>",
				"<div><b>*</b> Product particulars screen is displayed. </div>", "Registered Product In View Existing");

		// -------> Product Particulars Screen (After clicking unique code in View
		// Existing <----------

		highLightEle(driver, screenName_ProductParticularsForRegisteredProduct, " Product - Particular Details", test);
		TimeUtil.mediumWait();
		highLightEle(driver, ele_RevisionNumberField, " Product - Revision Number", test);
		highLightEle(driver, value_UniqueCode, "Unique Code Value", test);
		highLightEle(driver, value_Name, "Title Value", test);
		highLightEle(driver, value_GenericName, "Generic Name Value", test);
		highLightEle(driver, value_MaterialType, "Material Type Value", test);
		highLightEle(driver, value_ReTestPeriod, "Retest period Value", test);
		scrollToViewElement(value_ReTestPeriod);
		highLightEle(driver, value_ShelfLife, "Shelf Life Value", test);
		highLightEle(driver, value_MaterialGroup, "Material Group Value", test);
		highLightEle(driver, value_ValidFrom, "Valid From Value", test);
		highLightEle(driver, value_OldMaterialNumber, "Old Material Number Value", test);
		highLightEle(driver, value_ValidUpTo, "Valid UpTor Value", test);
		highLightEle(driver, value_UnitOfIssue, "Unit Of Issue Value", test);
		highLightEle(driver, value_Currency, "Currency", test);
		highLightEle(driver, value_StorageLocation, "Strorage Location Value", test);
		highLightEle(driver, value_UnitOfMeasurement, "Unit Of Measurement Value", test);
//Product Particulars
//		click4(existingUnqucode, "<div><b>*</b> Product registration audit trails screen should be displayed. </div>",
//				"<div><b>*</b>Product registration audit trails screen should be displayed. </div>",
//				" Product Audit trails");
		/*
		 * highLightEle(driver, filter_UniqueCode, " Unique Code Search Filter ", test);
		 * highLightEle(driver, filter_Name, " Name Search Filter ", test);
		 * highLightEle(driver, filter_InitiatedBy, " Initiated By Search Filter ",
		 * test); highLightEle(driver, filter_InitiatedOn,
		 * " Initiated On Search Filter ", test); highLightEle(driver, btn_Cancel,
		 * " Cancel Button ", test); highLightEle(driver, btnSearchFilter_Apply,
		 * " Apply Button ", test);
		 */

		click4(btn_back_productParticulars,
				"<div><b>*</b> Screen should be re-directs to 'Product Registration Inititation'. </div>",
				"<div><b>*</b> Screen is re-directed to 'Product Registration Inititation'. </div>",
				"Product Existing Close");

		click4(btn_ProductExistingClose,
				"<div><b>*</b> Product registration registration  screen should be displayed. </div>",
				"<div><b>*</b>Product registration registration screen is displayed. </div>",
				" Product Existing close button");

		switchToDefaultContent(driver);

//Navigation Audit Trails

		click4(icon_MDM, CommonStrings.MDM_icon_AC.getValue(), CommonStrings.MDM_icon_AR.getValue(), "MDM Icon");

		click4(menu_Master, CommonStrings.Master_menu_AC.getValue() + "<div><b>*</b> Product menu should be displayed.",
				CommonStrings.Master_menu_AR.getValue() + "<div><b>*</b> Product menu should be displayed.",
				"Master Menu");

		click4(menu_Product,
				CommonStrings.Product_menu_AC + "<div><b>*</b> Audit trails menu should be displayed.</div>",
				CommonStrings.Product_menu_AR + "<div><b>*</b> Audit trails menu is displayed.</div>", "Product Menu");

		click4(menu_Product_Audittrails, CommonStrings.ProductAuditTrails_menu_AC.getValue(),
				CommonStrings.ProductAuditTrails_menu_AR.getValue(), "Product Audut trails Screen");

		switchToBodyFrame(driver);

		highLightEle(driver, screenName_ProductAudittrails, "Audit Trails Screen Name", test);

		// Search with Unique Code Filter

		sendKeys(filter_UniqueCode, " Enter valid data in the 'Unqiue code' search Field.", uniqueCode + "%",
				" Entered  data is displayed in 'Unqiue code' search Field.", "Unqiue code",
				"Unique Code Search Filter"); // Modified

		click4(btnSearchFilter_Apply, "<div><b>*</b> Respective record should be  based on search criteria. </div>",
				"<div><b>*</b> Respective record is displayed based on search criteria. </div>", "Apply button");

		sendKeys(filter_Name, " Enter valid data in the 'Name' search Field.", name + "%",
				" Entered  data should be displayed in the 'Name' search Field.", " Name", "Name Search Filter");

		click4(btnSearchFilter_Apply, "<div><b>*</b> Respective record should be  based on search criteria. </div>",
				"<div><b>*</b> Respective record is displayed based on search criteria. </div>", "Apply button");

		// Search With Initiated By Filter

		/*
		 * After issue resolved in search field Initiated by will uncomment this line
		 * sendKeys(filter_InitiatedBy, " Enter valid data in the name search Field.",
		 * iniatitedByUsername,
		 * " Entered  data should be displayed against  initiated by  search Field.",
		 * " Entered  data is displayed against  Initiated by search Field.",
		 * "Initiated By Search Filter");
		 * 
		 * click4(btnSearchFilter_Apply,
		 * "<div><b>*</b> Respective record should be  based on search criteria. </div>"
		 * ,
		 * "<div><b>*</b> Respective record is displayed based on search criteria. </div>"
		 * , "Apply button");
		 */

		// SearchWith Initiated On

		click4(IconCalendar_InitiatedOn, "<div><b>*</b> Calendar option should be displayed. </div>",
				"<div><b>*</b>Calendar option is displayed. </div>", " Calendar");

//		click2(IconCalendar_InitiatedOn, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
//				"Calender Icon." + "<div><b>*</b> Dates are displayed.", "Calender" + "</br>" + "Icon");
		implicitMediumWait();
		selectDateInitiatedBtwn(btnSearchFilter_Apply);
		implicitMediumWait();

		// existingUnqucode = driver.findElement(By.xpath("//span[@title='" + uniqueCode
		// + "']"));

		// Registered Product UniqueCode Click Audit trails
		click4(registered_ucode, "<div><b>*</b> Product registration audit trails screen should be displayed. </div>",
				"<div><b>*</b>Product registration audit trails screen should be displayed. </div>",
				" Product Audit trails");

		// switchToDefaultContent(driver);

		driver.switchTo().frame("PopupModalFrame");

		highLightEle(driver, screenName_RegisteredproductAudittrails, "Product Audit trails", test);
		highLightEle(driver, value_UniqueCode, "Unique Code Value", test);
		verifyExactCaption(value_UniqueCode, uniqueCode, "Unique Code");

		highLightEle(driver, value_Name, "Title Value", test);
		verifyExactCaption(value_Name, testData.get("name"), "Name");

		highLightEle(driver, value_GenericName, "Generic Name Value", test);
		verifyExactCaption(value_GenericName, testData.get("genericName"), "Generic Name");

		highLightEle(driver, value_MaterialType, "Material Type Value", test);
		verifyExactCaption(value_MaterialType, "Raw Material", "Material Type");

		highLightEle(driver, value_ReTestPeriod, "Retest period Value", test);
		verifyExactCaption(value_ReTestPeriod, testData.get("retestPeriod"), "Retest period");

		highLightEle(driver, value_ShelfLife, "Shelf Life Value", test);
		verifyExactCaption(value_ShelfLife, testData.get("shelfLife"), "Shelf Life");

		highLightEle(driver, value_MaterialGroup, "Material Group Value", test);
		verifyExactCaption(value_MaterialGroup, testData.get("materialGroup"), "Material Group");
		// Current Date
		highLightEle(driver, value_ValidFrom, "Valid From Value", test);
		verifyExactCaption(value_ValidFrom, currentDateProductAudiitTrails, "Valid From Date");

		highLightEle(driver, value_OldMaterialNumber, "Old Material Number Value", test);
		verifyExactCaption(value_OldMaterialNumber, testData.get("oldMaterialNumber"), "Old Material Number");

		// Tommorrow Date
		highLightEle(driver, value_ValidUpTo, "Valid UpTo Value", test);
		verifyExactCaption(value_ValidUpTo, tomorrowDateProductAuditTrails, "Valid Upto Date");

		scrollToViewElement(value_OldMaterialNumber);
		highLightEle(driver, value_UnitOfIssue, "Unit Of Issue Value", test);
		verifyExactCaption(value_UnitOfIssue, testData.get("unitOfIssue"), "Unit Of Issue");

		highLightEle(driver, value_Currency, "Currency", test);
		verifyExactCaption(value_Currency, testData.get("currency"), "Currency");

		highLightEle(driver, value_StorageLocation, "Strorage Location Value", test);
		verifyExactCaption(value_StorageLocation, testData.get("storageLocation"), "Storage Location");

		highLightEle(driver, value_UnitOfMeasurement, "Unit Of Measurement Value", test);
		verifyExactCaption(value_UnitOfMeasurement, testData.get("unitOfMeasurement"), "Unit Of Measurement");

		// Date and Status Caption Related validations to be updated
		scrollToViewElement(value_UnitOfIssue);
		highLightEle(driver, final_Status, "Final Status", test);
		verifyExactCaption(final_Status, "Initiated", "Final Status");

		scrollToViewElement(approval_status);
		highLightEle(driver, events_section, "Events Section", test);

		highLightEle(driver, approval_status, "Approval Status", test);

		highLightEle(driver, productAudittrails_close, "Product Audit trails close", test);
		click4(productAudittrails_close, "<div><b>*</b> Product Audit Trails should be closed. </div>",
				"<div><b>*</b>Product Audit Trails is closed.</div>", " Product Audit trails Close");

		switchToDefaultContent(driver);
	}

}
