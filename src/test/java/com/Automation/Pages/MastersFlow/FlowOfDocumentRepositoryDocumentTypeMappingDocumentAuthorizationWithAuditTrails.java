package com.Automation.Pages.MastersFlow;

import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.openqa.selenium.By;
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

public class FlowOfDocumentRepositoryDocumentTypeMappingDocumentAuthorizationWithAuditTrails extends ActionEngine {

	String s;
	String d;
	String N = "-001";
	String docRepoID;
	String docRepoTitle;
	String docRepoSection_One;
	String docRepoSection_Two;
	Properties prop;
	// ----------method for Document Repository ID ----------------------
	public static String initDcoumentRepoID = "";

	public static String getDocumentRepositoryID() {
		return initDcoumentRepoID;
	}

	public static void setDocumentRepositoryID(String docRepoID) {
		initDcoumentRepoID = docRepoID;
	}

	// ----------method for Document Repository -----------------------
	public static String initDocumentRepoTitle = "";

	public static String getDocumentRepoTitle() {
		return initDocumentRepoTitle;
	}

	public static void setDocumentRepoTitle(String docRepoTitle) {
		initDocumentRepoTitle = docRepoTitle;
	}

//------------------------------------------------------------------------------------------
	// ----------method for Document Repository Section-1 ----------------------
	public static String initDcoumentRepoSection_1 = "";

	public static String getDocumentRepositorySection_One() {
		return initDcoumentRepoSection_1;
	}

	public static void setDocumentRepositorySection_One(String docRepoSection_One) {
		initDcoumentRepoSection_1 = docRepoSection_One;
	}

	// ----------method for Document Repository Section-2 ----------------------
	public static String initDcoumentRepoSection_2 = "";

	public static String getDocumentRepoSection_Two() {
		return initDcoumentRepoSection_2;
	}

	public static void SetDocumentRepoSection_Two(String docRepoSection_Two) {
		initDcoumentRepoSection_2 = docRepoSection_Two;
	}

	// - main Document Code
	public static String initDocTypeMapUniqueCode = "";

	String docTypeMapCode;

	public static String getDocTypeMapUniqueCode() {// Accessor
		return initDocTypeMapUniqueCode;
	}

	public static void setDocTypeMapUniqueCode(String docTypeMapCode) {// Mutator
		initDocTypeMapUniqueCode = docTypeMapCode;
//			System.out.println("=="+docTitleText);
	}

	String currentDate = getCurrentDate("dd-MMM-yyyy");

	ESign esign = PageFactory.initElements(driver, ESign.class);

	JavascriptExecutor jse1 = (JavascriptExecutor) driver;
	WebElement Ele;

	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiqIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement documentManagerMenu;

	@FindBy(xpath = LocatorsRepository.documentManagerMasters)
	WebElement documentManagerMasters;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Audit Trails']/preceding-sibling::a")
	WebElement documentManagerAuditTrails;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0108']")
	WebElement subMenuAuditTrailsDocumentsRepository;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0113']")
	WebElement subMenuAuditTrailsDocumentsTypeMapping;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Audit Trails_MENU0103']")
	WebElement subMenuAuditTrailsDocumentAuthorization;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']")
	WebElement btnSubmitEsignDown;

	@FindBy(xpath = "//input[@id='btnSubmit1' and @class='caliber-button-primary']")
	WebElement btnSubmitEsignDown_;

	@FindBy(xpath = "//input[@id='btnSubmitTmp' and @class='caliber-button-primary']")
	WebElement btnSubmitEsignDown_1;

	@FindBy(xpath = "//input[@id='btnSubmitTmp_1' and @class='caliber-button-primary']")
	WebElement btnSubmitEsignTop;

	@FindBy(xpath = "//button[@id='btnSubmit_1' and @class='caliber-button-primary']")
	WebElement buttonSubmitEsignTop;

	// Esign Confirmation Pop_Up Message elements
	// ------------------------------------------------------------------------------------------------------------

	@FindBy(xpath = LocatorsRepository.confirmationHeading)
	WebElement eSignConfirmation_H;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement txtConfirmationEsignText;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUp;

	@FindBy(xpath = LocatorsRepository.labelEsignUserName)
	WebElement labelEsignUserName;

	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement txtBoxDescription;// Document Title

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement txtBoxMainDocType;// Document Unique Code

	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement lblDocRecordPerPage;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/tr/child::td[@class='dataTables_empty']")
	WebElement msgDisplayNoDataAvailable;

	// Records per page
	@FindBy(xpath = "//td[@class='recPerPage']/child::input[@id='PageSize']")
	WebElement inputTxtRecordPerPage;

	@FindBy(xpath = "//div[@class='recPerPage col-sm-3']/child::input[@id='PageSize']")
	WebElement inputTxtRecordPerPage_1;

	// page number label
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement lblDocPageNumBoxtxt;

	@FindBy(xpath = "//label[text()='Page No.']/following::input[@id='PageNo']")
	WebElement inputTxtPageNumBox;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]")
	WebElement displayedRecord_1;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0135']")
	WebElement menuDepartment;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0136']")
	WebElement menuDepartment_userMapping;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0108']")
	WebElement menuDocumentRepository;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0113']")
	WebElement menuDocumentTypeMapping;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0103']")
	WebElement menuDocumentAuthorization;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0075']")
	WebElement menuDepartment_userMapping_Modify;

	@FindBy(xpath = "//ul[@id='DMS_Document Manager_Masters']/child::li/child::a[@id='DMS_Document Manager_Masters_MENU0073']")
	WebElement menuDepartment_userGroupMapping;

	@FindBy(xpath = LocatorsRepository.searchFilterApplyBtn)
	WebElement searchFilterApplyBtn;

	@FindBy(xpath = LocatorsRepository.searchByInitiatedBetweenDropdown)
	WebElement searchByInitiatedBetweenDropdown;

	@FindBy(xpath = LocatorsRepository.initiatedBtwnCalenderIcon)
	WebElement initiatedBtwnCalenderIcon;

	@FindBy(xpath = LocatorsRepository.searchByNew)
	WebElement searchByNew;

	// label searchby
	@FindBy(xpath = "//label[text()='Search By']")
	WebElement lblSearchBy;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement btnCalendar_Icon;

	@FindBy(xpath = "//button[@class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApply_Calendar_Date;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement globalSearch_Area;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span[@id='btnClientSearch']")
	WebElement btnSearchIcon;

	@FindBy(xpath = "//i[@class='total-records']/parent::span")
	WebElement btnTotal_Records_Count;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement btnCloseTotal_RecordsCount;

	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement btnTotalRecordCountMsg;

	@FindBy(xpath = "//span[@class='Advanced Search' or @id='btnAdvSearch']")
	WebElement btnAdvanceSearch;

	@FindBy(xpath = "//span[@id='select2-SearchType-container']/following-sibling::span")
	WebElement searchArea;

	@FindBy(className = "select2-search__field")
	WebElement searchBox;

	@FindBy(xpath = LocatorsRepository.ddSelect_Top250Records)
	WebElement ddSelect_Top250Records;

	@FindBy(xpath = LocatorsRepository.ddSelect_Unique_Code)
	WebElement ddSelect_Unique_Code;

	@FindBy(xpath = LocatorsRepository.ddSelect_DepartmentName)
	WebElement ddSelect_DepartmentName;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Description')]")
	WebElement ddSelect_Description;

	@FindBy(xpath = LocatorsRepository.ddSelect_Doc_Title)
	WebElement ddSelect_Doc_Title;// Doc. Title for My Tasks

	@FindBy(xpath = LocatorsRepository.ddSelect_Document_Title)
	WebElement ddSelect_Document_Title;

	@FindBy(xpath = "//span[@id='btnTtlRcrds']/following-sibling::span")
	WebElement closeButtonViewExisting;

	@FindBy(xpath = LocatorsRepository.ddSelect_Title)
	WebElement ddSelect_Title;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Name')]")
	WebElement ddSelect_Name;

	// element for Department User Mapping registration initiation

	@FindBy(xpath = "//span[@id='pageTitle']/child::span[contains(text(),'Department - User Mapping')]/parent::span")
	WebElement pageHeading_DepartmentUser_MappingViewExisting;

	@FindBy(xpath = "//span[@id='pageTitle']/child::span[contains(text(),'Department List')]/parent::span")
	WebElement pageHeading_DepartmentUser_GroupMappingViewExisting;

	@FindBy(xpath = "//span[@id='MainTitle' or text()=' Document Preparation Request']")
	WebElement labelPageHeading;

	@FindBy(xpath = "//span[@id='SubTitle' or text()='Registration Initiation']")
	WebElement labelPage_SubHeading;

	// Document repository registration initiation

	@FindBy(xpath = "//label[contains(text(),'Repository Category')]")
	WebElement label_HeadingRepositoryCategory;

	@FindBy(xpath = "//input[@id='RepositoryType_1']/parent::div")
	WebElement label_MainRepositoryCategory;

	@FindBy(xpath = "//input[@id='RepositoryType_1']")
	WebElement radioButton_MainRepositoryCategory;

	@FindBy(xpath = "//input[@id='RepositoryType_2']/parent::div")
	WebElement label_MirrorRepositoryCategory;

	@FindBy(xpath = "//input[@id='RepositoryType_2']")
	WebElement radioButton_MirrorRepositoryCategory;

	@FindBy(xpath = "//input[@id='ENoteBook_ENoteBookDesc']/preceding-sibling::label")
	WebElement labelRepositoryTitle;

	// mirror Repository elements

	@FindBy(xpath = "//label[contains(text(),' Main Repository ')]")
	WebElement labelMirror_MainRepository;

	@FindBy(xpath = "//button[@id='btnModal_ENoteBook_MainRepo']")
	WebElement AddButton_Mirror_MainRepository;

	@FindBy(xpath = "//label[contains(text(),'Repository Type')]")
	WebElement labelRepositoryType;

	@FindBy(xpath = "//span[@id='select2-ENoteBook_eBookTypeCaption-container']")
	WebElement value_RepositoryType;

	@FindBy(xpath = "//label[contains(text(),'Department')]")
	WebElement label_MirrorRepo_Department;

	@FindBy(xpath = "//button[@id='btnModal_ENoteBook_MulRepDomain']")
	WebElement AddButton_Mirror_Department;

	// need to write department table all element

//	@FindBy(xpath = "//span[@id='MainTitle' or text()=' Document Preparation Request']")
//	WebElement labelPageHeading;

	@FindBy(xpath = "//label[@for='ENoteBook_OtherDetails']")
	WebElement label_OtherDetails;

	@FindBy(xpath = "//label[@for='ENoteBook_OtherDetails']/following-sibling::textarea")
	WebElement inputField_OtherDetails;

	@FindBy(xpath = "//label[contains(text(),'No. of Sections')]")
	WebElement label_NoOfSections;

	@FindBy(xpath = "//label[contains(text(),'No. of Sections')]/following-sibling::input")
	WebElement inputField_NoOfSections;

	@FindBy(xpath = "//h6[contains(text(),'Section 1')]")
	WebElement label_Section_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]//parent::div/parent::div/descendant::div[@class='form-group'])[1]/child::label[contains(text(),'Section Title')]")
	WebElement label_sectionTitle_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]//parent::div/parent::div/descendant::div[@class='form-group'])[1]/child::label[contains(text(),'Section Title')]/following-sibling::input")
	WebElement label_sectionTitleName_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]//parent::div/parent::div/descendant::div[@class='form-group'])[2]/child::label")
	WebElement label_SectionID_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]//parent::div/parent::div/descendant::div[@class='form-group'])[2]/child::label/following-sibling::input")
	WebElement value_SectionID_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]//parent::div/parent::div/descendant::div[@class='form-group'])[3]/child::label")
	WebElement label_DisplaySequenceNumber_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]//parent::div/parent::div/descendant::div[@class='form-group'])[3]/child::label/following-sibling::input")
	WebElement value_DisplaySequenceNumber_1;

	@FindBy(xpath = "//h6[contains(text(),'Section 2')]/parent::div/parent::div/descendant::div[@class='form-group'][4]/child::label")
	WebElement label_sectionTitle_2;

	@FindBy(xpath = "//h6[contains(text(),'Section 2')]/parent::div/parent::div/descendant::div[@class='form-group'][4]/child::label/following-sibling::input")
	WebElement label_sectionTitleName_2;

	@FindBy(xpath = "//h6[contains(text(),'Section 2')]/parent::div/parent::div/descendant::div[@class='form-group'][5]/child::label")
	WebElement label_SectionID_2;

	@FindBy(xpath = "//h6[contains(text(),'Section 2')]/parent::div/parent::div/descendant::div[@class='form-group'][5]/child::label/following-sibling::input")
	WebElement value_SectionID_2;

	@FindBy(xpath = "//h6[contains(text(),'Section 2')]/parent::div/parent::div/descendant::div[@class='form-group'][6]/child::label")
	WebElement label_DisplaySequenceNumber_2;

	@FindBy(xpath = "//h6[contains(text(),'Section 2')]/parent::div/parent::div/descendant::div[@class='form-group'][6]/child::label/following-sibling::input")
	WebElement value_DisplaySequenceNumber_2;

	// mirror document repo elements sub window--

	@FindBy(xpath = "(//parent::div[@class='modal-content'])[2]/descendant::span[@id='pageTitle']/child::span[contains(text(),'Document Repository List')]")
	WebElement heading_DocumentRepositoryList;

	@FindBy(xpath = "//parent::div[@id='ENoteBook_MainRepo_filterpanel']/descendant::label[text()='Search By']")
	WebElement labelRepo_SearchBy;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Title')]")
	WebElement dd_Select_Title;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Section ID')]")
	WebElement dd_Select_SectionID;

	@FindBy(xpath = "//span[@class='select2-results']/ul[1]/li[contains(text(),'Document Repository ID')]")
	WebElement dd_Select_DocumentRepositoryID;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement buttonApply;

	@FindBy(xpath = "//input[@id='ENoteBook_MainRepo_DisplayBtn']")
	WebElement buttonApply_;

	@FindBy(xpath = "//button[@id='btnSubmit' and @class='caliber-button-primary']/following-sibling::button")
	WebElement hyperlinkViewExistingDepartment;

	@FindBy(xpath = "//div[@id='ENoteBook_MainRepo_filterpanel']/descendant::span[@class='select2-selection__arrow']")
	WebElement searchAreaDocRepoID;

	@FindBy(xpath = "//input[@id='ENoteBook_MainRepo_FindTxt']")
	WebElement textBoxdocRepoList;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr[1]/child::td/child::input")
	WebElement radioButtonDocRepoList;

	@FindBy(xpath = "//button[@id='ENoteBook_MainRepo_selectBtn']")
	WebElement addButtonSelectedDocumentRepo;

	// elements for mirror main departments

	@FindBy(xpath = "//parent::div[@id='MulRepDomainDiv']/descendant::label[contains(text(),'Department')]")
	WebElement label_Mirror_Department;

	@FindBy(xpath = "//button[@id='btnModal_ENoteBook_MulRepDomain']")
	WebElement addButton_DepartmentMirror;

	@FindBy(xpath = "//span[@id='pageTitle' and contains(text(),'Department List')]")
	WebElement label_Mirror_DepartmentList;

	@FindBy(xpath = "//span[@id='select2-ENoteBook_MulRepDomain_selectDdl-container']/following-sibling::span")
	WebElement searchArea_DepartmentList;

	@FindBy(xpath = "//input[@id='ENoteBook_MulRepDomain_FindTxt']")
	WebElement textBoxDepartment;

	@FindBy(xpath = "//input[@id='ENoteBook_MulRepDomain_DisplayBtn']")
	WebElement buttonApply_DepartmentList;

	@FindBy(xpath = "(//table[@id='multipopupfilter2']/tbody/tr)[1]/td[3]/child::button")
	WebElement button_add_selectedDepartment;

	@FindBy(xpath = "(//table[@id='multipopupfilter2']/tbody/tr)[1]")
	WebElement display_Selected_Department;

	@FindBy(xpath = "//div[@id='ENoteBook_MulRepDomain_filterpanel']/descendant::label[text()='Search By']")
	WebElement lblSearchBy_DepartmentList;

	@FindBy(xpath = "//button[@id='ENoteBook_MulRepDomain_selectBtn']")
	WebElement button_MainAdd_selectedDepartment;

	@FindBy(xpath = "//label[contains(text(),'Repository Type')]")
	WebElement label_Mirror_RepositoryType;

	@FindBy(xpath = "//span[@id='select2-ENoteBook_eBookTypeCaption-container']")
	WebElement inputField_repoType;

	@FindBy(xpath = "//textarea[@id='ENoteBook_OtherDetails']")
	WebElement textArea_OtherDetails;

	@FindBy(xpath = "//textarea[@id='ENoteBook_OtherDetails']/parent::div/child::label")
	WebElement label_OtherDetails_Mirror;

	@FindBy(xpath = "//input[@id='ENoteBook_NoOfSections']/preceding-sibling::label[contains(text(),'No. of Sections')]")
	WebElement label_NoOfSections_Mirror;

	@FindBy(xpath = "//label[contains(text(),'Repository Type')]//input[@id='ENoteBook_NoOfSections']]")
	WebElement inputField_NoOfSections_Mirror;

	// Section-1 flow

	@FindBy(xpath = "//parent::div[@id='SectionRow']/descendant::h6[contains(text(),'Section 1')]")
	WebElement label_Section_1Mirror;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]//parent::div/following::div)[1]/descendant::label[contains(text(),'Section Title')]")
	WebElement label_SectionTitle_Section_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]//parent::div/following::div)[1]/descendant::input[@id='ENoteBook_RepositorySections0_SectionTitle']")
	WebElement inputValue_SectionTitle_Section_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]/parent::div/following-sibling::div)[2]/descendant::label")
	WebElement label_SectionID_Section_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]/parent::div/following-sibling::div)[2]/descendant::label/following-sibling::input")
	WebElement inputValue_SectionID_Section_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]/parent::div/following-sibling::div)[3]/descendant::label")
	WebElement label_DisplaySequenceNo_Section_1;

	@FindBy(xpath = "(//h6[contains(text(),'Section 1')]/parent::div/following-sibling::div)[3]/descendant::label/following-sibling::input")
	WebElement inputValue_DisplaySequenceNo_Section_1;

	// Section-2 flow

	@FindBy(xpath = "//parent::div[@id='SectionRow']/descendant::h6[contains(text(),'Section 2')]")
	WebElement label_Section_2Mirror;

	@FindBy(xpath = "(//h6[contains(text(),'Section 2')]//parent::div/following::div)[1]/descendant::label[contains(text(),'Section Title')]")
	WebElement label_SectionTitle_Section_2;

	@FindBy(xpath = "(//h6[contains(text(),'Section 2')]//parent::div/following::div)[1]/descendant::input[@id='ENoteBook_RepositorySections1_SectionTitle']")
	WebElement inputValue_SectionTitle_Section_2;

	@FindBy(xpath = "(//h6[contains(text(),'Section 2')]/parent::div/following-sibling::div)[2]/descendant::label")
	WebElement label_SectionID_Section_2;

	@FindBy(xpath = "(//h6[contains(text(),'Section 2')]/parent::div/following-sibling::div)[2]/descendant::label/following-sibling::input")
	WebElement inputValue_SectionID_Section_2;

	@FindBy(xpath = "(//h6[contains(text(),'Section 2')]/parent::div/following-sibling::div)[3]/descendant::label")
	WebElement label_DisplaySequenceNo_Section_2;

	@FindBy(xpath = "(//h6[contains(text(),'Section 2')]/parent::div/following-sibling::div)[3]/descendant::label/following-sibling::input")
	WebElement inputValue_DisplaySequenceNo_Section_2;

	// View-existing elements at repo registration

	@FindBy(xpath = "//button[@id='btnSubmit']/following-sibling::button[@class='caliber-button-tertiary existingList']")
	WebElement hyperlink_ViewExisting_DocRepository;

	@FindBy(xpath = "//div[@id='pageTitle']/child::span[text()='Document Repository']")
	WebElement heading_ViewExisting_DocRepo;

	@FindBy(xpath = "//span[@id='MainTitle' and contains(text(),'Document Repository ')]/parent::div[@class='sub-page-layout-header-title']")
	WebElement headingSpecificDocRepository;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/parent::div")
	WebElement subHeadingSpecificDocumentReposotory;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[contains(text(),'Repository Category')]")
	WebElement label_RepositoryCategory;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[contains(text(),'Repository Category')]/following-sibling::span")
	WebElement value_RepositoryCategory;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[text()='Title']")
	WebElement label_Title;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[text()='Title']/following-sibling::span")
	WebElement value_Title;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[contains(text(),'Document Repository ID')]")
	WebElement label_DocumentRepositoryID;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[contains(text(),'Document Repository ID')]/following-sibling::span")
	WebElement value_DocumentRepositoryID;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[contains(text(),'Department')]")
	WebElement label_Department;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[contains(text(),'Department')]/following-sibling::span")
	WebElement value_Department;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[contains(text(),'Other Details')]")
	WebElement label_Other_Details;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[contains(text(),'Other Details')]/following-sibling::span")
	WebElement value_OtherDetails;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[contains(text(),'No. of Sections')]")
	WebElement label_NoOFSections;

	@FindBy(xpath = "//div[@id='CompareTRN']/descendant::label[contains(text(),'No. of Sections')]/following-sibling::span")
	WebElement value_NoOFSections;

	// @FindBy(xpath = "//label[contains(text(),'Repository Type')]")
	// WebElement labelRepositoryType;

	@FindBy(xpath = "//label[@for='ENoteBookV1_RepositorySections_0__SectionTitle']/parent::div/preceding::div/child::h6[text()='Section 1']")
	WebElement label_Section_1ViewExisting;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Section Title'])[1]")
	WebElement labelSectionTitle_Section_1;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Section Title'])[1]/following-sibling::div")
	WebElement value_SectionTitle_Section_1;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Section ID'])[1]")
	WebElement labelSectionID_Section_1;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Section ID'])[1]/following-sibling::div")
	WebElement valueSectionID_Section_1;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Display Sequence Number'])[1]")
	WebElement labelDisplaySequenceNumber_Section_1;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Display Sequence Number'])[1]/following-sibling::div")
	WebElement valueDisplaySequenceNumber_Section_1;

	@FindBy(xpath = "//label[@for='ENoteBookV1_RepositorySections_1__SectionTitle']/parent::div/preceding::div/child::h6[text()='Section 2']")
	WebElement label_Section_2ViewExisting;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Section Title'])[2]")
	WebElement labelSectionTitle_Section_2;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Section Title'])[2]/following-sibling::div")
	WebElement value_SectionTitle_Section_2;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Section ID'])[2]")
	WebElement labelSectionID_Section_2;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Section ID'])[2]/following-sibling::div")
	WebElement valueSectionID_Section_2;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Display Sequence Number'])[2]")
	WebElement labelDisplaySequenceNumber_Section_2;

	@FindBy(xpath = "(//div[@id='CompareTRN']/descendant::label[text()='Display Sequence Number'])[2]/following-sibling::div")
	WebElement valueDisplaySequenceNumber_Section_2;

	@FindBy(xpath = "//a[@class='back-button audit-back-button']/child::i")
	WebElement backButtonSpecificDocRepositoryWindow;

	// Document Repository new Registration flow

	@FindBy(xpath = "//div[@id='MainTRN']/descendant::label[@for='ENoteBook_ENoteBookCode']")
	WebElement label_DocumentRepoID;

	@FindBy(xpath = "//div[@id='MainTRN']/descendant::label[@for='ENoteBook_ENoteBookCode']/following-sibling::input")
	WebElement inputField_DocumentRepoID;

	@FindBy(xpath = "//div[@id='MainTRN']/descendant::label[@for='ENoteBook_ENoteBookDesc']")
	WebElement label_title;

	@FindBy(xpath = "//div[@id='MainTRN']/descendant::label[@for='ENoteBook_ENoteBookDesc']/following-sibling::input")
	WebElement inputField_title;

	@FindBy(xpath = "//div[@id='MainTRN']/descendant::label[contains(text(),' Copy From Existing Document Repository ')]")
	WebElement heading_CopyFrom_ExistingDocRepository;

	@FindBy(xpath = "//button[@id='btnModal_ENoteBook_ExstRepositoryDomain']")
	WebElement addButton_CopyFrom_ExistingDocRepository;

	@FindBy(xpath = "//div[@id='ENoteBook_ExstRepositoryDomainquickSearch']/preceding::span[contains(text(),'Document Repository List')]")
	WebElement heading_DocumentRepositoryList_existing;

	@FindBy(xpath = "//span[@id='ENoteBook_ExstRepositoryDomain_CloseBtn']")
	WebElement closeButton_DocumentRepositoryList_existing;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span[@id='ENoteBook_ExstRepositoryDomainbtnClientSearch']")
	WebElement globalSearch_DocExistingRepo;

	@FindBy(xpath = "//div[@id='ENoteBook_ExstRepositoryDomain_filterpanel']/descendant::label[text()='Search By']")
	WebElement label_SearchBy_ExistingDocRepo;

	@FindBy(xpath = "//div[@id='ENoteBook_ExstRepositoryDomain_filterpanel']/descendant::span[@class='select2-selection__arrow']")
	WebElement searchArea_ExistingDocRepo;

	@FindBy(xpath = "//input[@id='ENoteBook_ExstRepositoryDomain_FindTxt']")
	WebElement textBoxDocRepository;

	@FindBy(xpath = "//input[@id='ENoteBook_ExstRepositoryDomain_DisplayBtn']")
	WebElement buttonApply_ExistingDocRepo;

	@FindBy(xpath = "//button[@id='ENoteBook_ExstRepositoryDomain_selectBtn']")
	WebElement addButton_ExistingDocumentRepo;

//	@FindBy(xpath = "//label[contains(text(),'Repository Type')]")
//	WebElement labelRepositoryType;

	@FindBy(xpath = "//span[@class='popup-value-item-close ENoteBook_ExstRepositoryDomainremove-singlepopup']")
	WebElement button_Remove_ExistingDocRepository;

	@FindBy(xpath = "//div[@id='eBookTypeDiv']/descendant::label")
	WebElement labelRepositoryType_Registration;

	@FindBy(xpath = "//div[@id='eBookTypeDiv']/descendant::span[@id='select2-ENoteBook_eBookTypeCaption-container']")
	WebElement value_RepositoryType_Registration;

	@FindBy(xpath = "//label[contains(text(),' Department ')]")
	WebElement label_Department_RepoReg;

	@FindBy(xpath = "//button[@id='btnModal_ENoteBook_Location']")
	WebElement addButton_Department_RepoReg;

	@FindBy(xpath = "//span[@id='pageTitle']/child::span[text()='Department List']")
	WebElement heading_DepartmentWindow;

	@FindBy(xpath = "//i[@class='ft-search']/parent::span[@id='ENoteBook_LocationbtnClientSearch']")
	WebElement globalSearch_DepartmentList;

	// div[@id='ENoteBook_Location_filterpanel']/descendant::label[text()='Search
	// By']

	@FindBy(xpath = "//div[@id='ENoteBook_Location_filterpanel']/descendant::label[text()='Search By']")
	WebElement labelSearchBy_DepartmentList_RepoRegistration;

	@FindBy(xpath = "//div[@id='ENoteBook_Location_filterpanel']/descendant::span[@class='select2-selection__arrow']")
	WebElement searchArea_DepartmentList_RepoRegistration;

	@FindBy(xpath = "//input[@id='ENoteBook_Location_FindTxt']")
	WebElement textBox_department_RepoRegistration;

	// input[@id='ENoteBook_Location_DisplayBtn']

	@FindBy(xpath = "//input[@id='ENoteBook_Location_DisplayBtn']")
	WebElement buttonApply_Department_RepoRegistration;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/child::td[1]/child::input")
	WebElement radioButtonSelected_Department;

	@FindBy(xpath = "//button[@id='ENoteBook_Location_selectBtn']")
	WebElement addButton_Department;

	@FindBy(xpath = "//textarea[@id='ENoteBook_OtherDetails']/preceding-sibling::label")
	WebElement label_OtherDetailsRepoRegistration;

	@FindBy(xpath = "//textarea[@id='ENoteBook_OtherDetails']")
	WebElement textArea_OtherDetailsRepoRegistration;

	@FindBy(xpath = "//input[@id='ENoteBook_NoOfSections']/preceding-sibling::label")
	WebElement label_NoOfSections_RepoRegistration;

	@FindBy(xpath = "//input[@id='ENoteBook_NoOfSections']")
	WebElement textArea_NoOfSections_RepoRegistration;

	@FindBy(xpath = "(//div[@id='SectionRow']/descendant::h6)[1]")
	WebElement label_Section_1RepoRegistration;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook_RepositorySections0_SectionTitle']")
	WebElement label_SectionTitle_Section_1RepoReg;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook_RepositorySections0_SectionTitle']/following-sibling::input")
	WebElement inputField_SectionTitle_Section_1RepoReg;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook_RepositorySections0_SectionID']")
	WebElement label_SectionID_Section_1RepoReg;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook_RepositorySections0_SectionID']/following-sibling::input")
	WebElement inputField_SectionID_Section_1RepoReg;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook.RepositorySections[0].DisplySeqnum']")
	WebElement label_DisplaySequenceNo_Section_1RepoReg;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook.RepositorySections[0].DisplySeqnum']/following-sibling::input")
	WebElement inputField_DisplaySequenceNo_Section_1RepoReg;

	// Repository Registration Section-2

	@FindBy(xpath = "(//div[@id='SectionRow']/descendant::h6)[1]")
	WebElement label_Section_2RepoRegistration;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook_RepositorySections1_SectionTitle']")
	WebElement label_SectionTitle_Section_2RepoReg;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook_RepositorySections1_SectionTitle']/following-sibling::input")
	WebElement inputField_SectionTitle_Section_2RepoReg;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook_RepositorySections1_SectionID']")
	WebElement label_SectionID_Section_2RepoReg;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook_RepositorySections1_SectionID']/following-sibling::input")
	WebElement inputField_SectionID_Section_2RepoReg;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook.RepositorySections[1].DisplySeqnum']")
	WebElement label_DisplaySequenceNo_Section_2RepoReg;

	@FindBy(xpath = "//div[@id='SectionRow']/descendant::label[@for='ENoteBook.RepositorySections[1].DisplySeqnum']/following-sibling::input")
	WebElement inputField_DisplaySequenceNo_Section_2RepoReg;

	// Documents Repository Audit trails Elements

	// Final Status labels for all complete AT and Audit Trails

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[1]")
	WebElement lbl_FinalStatus_1;

	// Events Status labels for all complete AT and Audit Trails

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[1]")
	WebElement lbl_Events_1;
	// -----------------Label initiated---------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]")
	WebElement lblInitiated_1;
	// ---------------------User initiator-----------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[1]")
	WebElement val_Initiator_User_1;

	@FindBy(xpath = "//p[@id='approve-name-1-0']")
	WebElement val_Initiator_User_;
	// -------------------- Date and Time Initiated ------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[2]")
	WebElement val_Initiated_Date_1;

	@FindBy(xpath = "//p[@id='approve-date-1-0']")
	WebElement val_Initiated_Date_;

	// p[@id='approve-name-1-0']

	// ---------------label remarks reasons initiated ---------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::span")
	WebElement lblRemarks_Initiate_1;

	@FindBy(xpath = "//span[@id='event-text-1-0']")
	WebElement lblRemarks_Initiate_;

	// span[@id='event-text-1-0']
	// ---------Initiated Remarks Value-------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[3]")
	WebElement val_Initiated_Remarks_1;

	@FindBy(xpath = "//p[@id='progress-reports-1-0']")
	WebElement val_Initiated_Remarks_;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[1])[1]")
	WebElement lbl_ValNoOfApprovalRequird1_1;

	@FindBy(xpath = "(//div[@class='approve-status']/child::span[2])[1]")
	WebElement lbl_ValNoOfApprovalCompleted0_1;

	@FindBy(xpath = "//div[@class='sub-page-layout-header-actions']/child::span")
	WebElement btnClose_AuditTrails;

	@FindBy(xpath = "//span[text()='Audit Trails']/parent::div")
	WebElement lbl_AuditTrailsDocumentStageHeading;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement lblAuditTrailsHeading;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/parent::div")
	WebElement lblAuditTrailsSubHeading;

	// label[@for='ENoteBookV1_ReposCatType']/following-sibling::span

	@FindBy(xpath = "//label[@for='ENoteBookV1_ReposCatType']")
	WebElement label_RepositoryCategory_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_ReposCatType']/following-sibling::span")
	WebElement value_RepositoryCategory_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_ENoteBookDesc']")
	WebElement label_Title_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_ENoteBookDesc']/following-sibling::span")
	WebElement value_Title_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_ENoteBookCode']")
	WebElement label_DocumentRepositoryID_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_ENoteBookCode']/following-sibling::span")
	WebElement value_DocumentRepositoryID_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_eBookTypeCaption']")
	WebElement label_RepositoryType_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_eBookTypeCaption']/following-sibling::span")
	WebElement value_RepositoryType_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_LocationUcode']")
	WebElement label_Department_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_LocationUcode']/following-sibling::span")
	WebElement value_Department_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_OtherDetails']")
	WebElement label_OtherDetails_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_OtherDetails']/following-sibling::span")
	WebElement value_OtherDetails_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_NoOfSections']")
	WebElement label_NoOfSections_AT;

	@FindBy(xpath = "//label[@for='ENoteBookV1_NoOfSections']/following-sibling::span")
	WebElement value_NoOfSections_AT;

//Document Type Mapping Flow Elements-----------------------------

	@FindBy(xpath = "//div[@id='pageTitle']")
	WebElement heading_DocumentTypeMapping;

	@FindBy(xpath = "//span[contains(text(),'Document Repository List')]/parent::span[@id='pageTitle']")
	WebElement heading_AvailableSection_RepositoryList;

	@FindBy(xpath = "//parent::tbody/child::tr[1]/descendant::td[2]/child::a")
	WebElement hyperlink_Section_One;

	@FindBy(xpath = "//label[contains(text(),'Document Repository')]")
	WebElement label_DocumentRepository;

	@FindBy(xpath = "//label[contains(text(),'Document Repository')]/following-sibling::div")
	WebElement value_DocumentRepository;

	@FindBy(xpath = "//label[contains(text(),'Section ID')]")
	WebElement label_SectionID;

	@FindBy(xpath = "//label[contains(text(),'Section ID')]/following-sibling::div")
	WebElement value_SectionID;

	@FindBy(xpath = "//label[@id='DocTypMap_LeftLabel']")
	WebElement label_SelectedItems;

	@FindBy(xpath = "//label[@id='DocTypMap_RightLabel']")
	WebElement label_AvaialableItems;

	@FindBy(xpath = "//select[@id='DocTypMap_Left']/preceding-sibling::input")
	WebElement inutField_SelectedItems;

	@FindBy(xpath = "//select[@id='DocTypMap_Left_to']/preceding-sibling::input")
	WebElement inputField_AvaialableItems;

	@FindBy(xpath = "//button[@id='DocTypMap_Left_rightAll']")
	WebElement button_Left_rightAll;

	@FindBy(xpath = "//button[@id='DocTypMap_Left_rightSelected']")
	WebElement button_Left_rightSelected_One;

	@FindBy(xpath = "//button[@id='DocTypMap_Left_leftSelected']")
	WebElement button_Left_leftSelected_One;

	@FindBy(xpath = "//button[@id='DocTypMap_Left_leftAll']")
	WebElement button_Left_leftAll;

	@FindBy(xpath = "//textArea[@id='DocTypeMapping_Remarks']/preceding-sibling::label")
	WebElement label_RemrakReasons_DocTypeMapping;

	@FindBy(xpath = "//textArea[@id='DocTypeMapping_Remarks']")
	WebElement inputField_RemrakReasons_DocTypeMapping;

	@FindBy(xpath = "//child::option[text()='QA-Quality-SOP']")
	WebElement dd_Select_DocumentType_DocMapping;// QA-Automation-SOP

	@FindBy(xpath = "//child::option[text()='QA-Quality-SOP']")
	WebElement dd_Select_DocumentType_DocMapping_AvailableItems;// QA-Automation-SOP

	// Audit Trails elements for documents type Mapping--

	@FindBy(xpath = "//label[@for='DocTypeMappingV1_DocTypeMappingCode']")
	WebElement label_DocTypeMappingCode_AT;

	@FindBy(xpath = "//label[@for='DocTypeMappingV1_DocTypeMappingCode']/following-sibling::span")
	WebElement value_DocTypeMappingCode_AT;

	@FindBy(xpath = "//label[@for='DocTypeMappingV1_RepositoryUniquecode']")
	WebElement label_DocRepo_DocMapping_AT;

	@FindBy(xpath = "//label[@for='DocTypeMappingV1_RepositoryUniquecode']/following-sibling::span")
	WebElement value_DocRepo_DocMapping_AT;

	@FindBy(xpath = "//label[@for='DocTypeMappingV1_DocTypeMappingDesc']")
	WebElement label_Section_DocMapping_AT;

	@FindBy(xpath = "//label[@for='DocTypeMappingV1_DocTypeMappingDesc']/following-sibling::span")
	WebElement value_Section_DocMapping_AT;

	@FindBy(xpath = "//label[@for='DocTypeMappingV1_DocumentTypeClsList']")
	WebElement label_SelectedDocuentType_AT;

	@FindBy(xpath = "//label[@for='DocTypeMappingV1_DocumentTypeClsList']/following-sibling::span")
	WebElement value_SelectedDocuentType_AT;

	// Document Authorization Elements---

	@FindBy(xpath = "//span[contains(text(),' Document Authorization') and @id='MainTitle']")
	WebElement heading_DocumentAuthorization;

	@FindBy(xpath = "//label[text()='Configuration Type']")
	WebElement label_ConfigurationType;

	@FindBy(xpath = "//label[text()='Configuration Type']/following-sibling::div/child::label")
	WebElement value_ConfigurationType;

	@FindBy(xpath = "//input[@id='DocConfgTypeTxt']/preceding-sibling::label[text()='Document Repository']")
	WebElement label_DocumentRepository_DocAutho;

	@FindBy(xpath = "//label[@id='DocRep_RightLabel']")
	WebElement label_SelectedItems_DocAutho;

	@FindBy(xpath = "//label[@id='DocRep_LeftLabel']")
	WebElement label_AvaialableItems_DocAutho;

	@FindBy(xpath = "//select[@id='DocRep_Left_to']/preceding-sibling::input")
	WebElement inutField_SelectedItems_DocAutho;

	@FindBy(xpath = "//select[@id='DocRep_Left']/preceding-sibling::input")
	WebElement inputField_AvaialableItems_DocAutho;

	@FindBy(xpath = "//select[@id='DocRep_Left']/child::option")
	WebElement dd_selected_AvaialableItems_DocAutho;

	@FindBy(xpath = "//button[@id='DocRep_Left_rightAll']")
	WebElement button_Left_rightAll_DocAutho;

	@FindBy(xpath = "//button[@id='DocRep_Left_rightSelected']")
	WebElement button_Left_rightSelected_DocAutho;

	@FindBy(xpath = "//button[@id='DocRep_Left_leftSelected']")
	WebElement button_Left_leftSelected_DocAutho;

	@FindBy(xpath = "//button[@id='DocRep_Left_leftAll']")
	WebElement button_Left_leftAll_DocAutho;

	@FindBy(xpath = "//label[contains(text(),'User Group(s) List')]")
	WebElement label_UserGroupLists;

	@FindBy(xpath = "//label[@id='UserGrp_RightLabel']")
	WebElement label_SelectedItems_UserGroup;

	@FindBy(xpath = "//label[@id='UserGrp_LeftLabel']")
	WebElement label_AvaialableItems_UserGroup;

	@FindBy(xpath = "//select[@id='UserGrp_Left_to']/preceding-sibling::input")
	WebElement inutField_SelectedItems_UserGroup;

	@FindBy(xpath = "//select[@id='UserGrp_Left']/preceding-sibling::input")
	WebElement inputField_AvaialableItems_UserGroup;

	@FindBy(xpath = "//button[@id='UserGrp_Left_rightAll']")
	WebElement button_Left_rightAll_UserGroup;

	@FindBy(xpath = "//select[@id='UserGrp_Left']/child::option")
	WebElement dd_Selected_UserGroup;

	@FindBy(xpath = "//button[@id='UserGrp_Left_rightSelected']")
	WebElement button_Left_rightSelected_UserGroup;

	@FindBy(xpath = "//button[@id='UserGrp_Left_leftSelected']")
	WebElement button_Left_leftSelected_UserGroup;

	@FindBy(xpath = "//button[@id='UserGrp_Left_leftAll']")
	WebElement button_Left_leftAll_UserGroup;

	@FindBy(xpath = "//button[@id='loadbtn']")
	WebElement loadButton_UserGroup;

	@FindBy(xpath = "//table[@id='DocRepTbl']/descendant::td/child::input[@id='DocRepoId_0']/parent::td")
	WebElement label_Selected_DocRepository_FromList;

	@FindBy(xpath = "//table[@id='DocRepTbl']/descendant::td/child::label[contains(text(),'User Group(s) List')]")
	WebElement label_Selected_UserGroup_FromList;

	@FindBy(xpath = "//table[@id='DocRepTbl']/descendant::td/child::input[@id='DocSecuBaseId_0_0']/parent::td")
	WebElement value_Selected_UserGroup_FromList;

	@FindBy(xpath = "//table[@id='DocRepTbl']/descendant::td/child::label[text()='Print']")
	WebElement label_Print_atUserGroup;

	@FindBy(xpath = "//table[@id='DocRepTbl']/descendant::td/child::input[@id='PrintChkID_0_0']")
	WebElement radioButton_Print_atUserGroup;

	@FindBy(xpath = "//table[@id='DocRepTbl']/descendant::td/child::label[text()='View']")
	WebElement label_View_atUserGroup;

	@FindBy(xpath = "//table[@id='DocRepTbl']/descendant::td/child::input[@id='ViewChkID_0_0']")
	WebElement radioButton_View_atUserGroup;

	@FindBy(xpath = "//table[@id='DocRepTbl']/descendant::td/child::input[@id='SubmitBtnID_0_0']")
	WebElement submitButton_atSelected_UserGroup;

	@FindBy(xpath = "//div[@class='toast-message']")
	WebElement alertMsg_atDcuomentAuthorazation;

	@FindBy(xpath = "//button[@class='toast-close-button']")
	WebElement close_alertMsg_atDcuomentAuthorization;

	// Document Authorization Audit Trails

	@FindBy(xpath = "//label[contains(text(),'Authorization Level')]")
	WebElement label_AuthorizationLevel_AT;

	@FindBy(xpath = "//label[contains(text(),'Authorization Level')]/following-sibling::span")
	WebElement value_AuthorizationLevel_AT;

	@FindBy(xpath = "//label[contains(text(),'Document Repository Title')]")
	WebElement label_DocumentRepositoryTitle_AT;

	@FindBy(xpath = "//label[contains(text(),'Document Repository Title')]/following-sibling::span")
	WebElement value_DocumentRepositoryTitle_AT;

	@FindBy(xpath = "//table[@class='table']/descendant::th[1]")
	WebElement label_UserGroupList_AT;

	@FindBy(xpath = "//table[@class='table']/descendant::td[1]")
	WebElement value_UserGroupList_AT;

	@FindBy(xpath = "//table[@class='table']/descendant::th[2]")
	WebElement label_AuthorizedToPrint_AT;

	@FindBy(xpath = "//table[@class='table']/descendant::td[2]")
	WebElement value_AuthorizedToPrint_AT;

	@FindBy(xpath = "//table[@class='table']/descendant::th[3]")
	WebElement label_AuthorizedToView_AT;

	@FindBy(xpath = "//table[@class='table']/descendant::td[3]")
	WebElement value_AuthorizedToView_AT;

//	@FindBy(xpath = "//label[@for='ENoteBookV1_NoOfSections']")
//	WebElement label_NoOfSections_AT;

	// ---------------------------------------------------------

	public FlowOfDocumentRepositoryDocumentTypeMappingDocumentAuthorizationWithAuditTrails() {
		PageFactory.initElements(driver, this);
	}

	/*
	 * This tests is about Verifying of Document repository registration initiation
	 * stage Audit Trails. with no approval.
	 */

	public void documentRepositoryRegistrationWithAuditTrails(HashMap<String, String> testData) {
		s = "";
		d = "";
		N = "-001";
		prop = com.Automation.Utils.ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = com.Automation.Utils.TextUtils.randomvalue(3);
			d = com.Automation.Utils.TextUtils.randomvalue(2);
		}
		docRepoID = "Q-";
		setDocumentRepositoryID(initDcoumentRepoID = docRepoID + s);

		docRepoTitle = "Pharma_Repository-";
		setDocumentRepoTitle(initDocumentRepoTitle = docRepoTitle + d);
		// -----------------------------------------------------------------
		docRepoSection_One = "Auto_Q1-";
		setDocumentRepositorySection_One(initDcoumentRepoSection_1 = docRepoSection_One + d);

		docRepoSection_Two = "Auto_Q2-";
		SetDocumentRepoSection_Two(initDcoumentRepoSection_2 = docRepoSection_Two + d);

		TimeUtil.shortWait();
		click3(docsiqIcon, com.Automation.Utils.CommonStrings.DocsIqIcon_DSC.getValue(),
				CommonStrings.DocsIqIcon_AC.getValue(), CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		click3(documentManagerMasters, CommonStrings.Masters_DSC.getValue(), CommonStrings.Masters_AC.getValue(),
				CommonStrings.Masters_AR.getValue(), CommonStrings.Masters_DSC.getValue());
		TimeUtil.shortWait();
		click3(menuDocumentRepository, "Document Repository",
				"Document Repository should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Document Repository Registration Initiation’ screen should be displayed.</div>" + "</div>"
						+ "<div><b>*</b>"
						+ " The ‘Repository Category’ should contain two radio buttons ‘Main’ and ‘Mirror’.",
				"Document Repository.</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Document Repository Registration Initiation’ screen is displayed.</div>" + "</div>"
						+ "<div><b>*</b>"
						+ " The ‘Repository Category’ contains two radio buttons ‘Main’ and ‘Mirror’.",
				"Document Repository");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		waitForElementVisibile(labelPageHeading);
		highLightElement(driver, labelPageHeading, labelPageHeading.getText(), test);
		waitForElementVisibile(labelPage_SubHeading);
		highLightElement(driver, labelPage_SubHeading, labelPage_SubHeading.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, label_HeadingRepositoryCategory, label_HeadingRepositoryCategory.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, label_MirrorRepositoryCategory, label_MirrorRepositoryCategory.getText(), test);
		TimeUtil.shortWait();
//		radioButton_MirrorRepositoryCategory
		click3(label_MirrorRepositoryCategory, "mirror repository category",
				"mirror repository category should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ " Mirror document repository registration initiation screen should be displayed",
				"mirror repository category.</div>" + "</div>" + "<div><b>*</b>"
						+ " Mirror document repository registration initiation screen is displayed",
				"mirror repository");
//		highLightElement(driver, labelMirror_MainRepository, labelMirror_MainRepository.getText(), test);
		click3(AddButton_Mirror_MainRepository, "mirror 'main repository' button",
				"mirror 'main repository' button should be clicked.", "mirror 'main repository' button",
				"mirror 'main repository'");
		TimeUtil.shortWait();
		highLightElement(driver, heading_DocumentRepositoryList, heading_DocumentRepositoryList.getText(), test);
		highLightElement(driver, labelRepo_SearchBy, labelRepo_SearchBy.getText(), test);
		click3(searchAreaDocRepoID, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_DocumentRepositoryID, "Repository ID option", "Repository ID option should be clicked.",
				"Repository ID option", "Repository ID option");
		sendKeys(textBoxdocRepoList, "search with valid 'Repository ID'", "%" + testData.get("documentRepoID").trim(),
				"should be entre with valid 'Repository ID'", "valid 'Repository ID'", "Repository ID");
		click3(buttonApply_, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		highlightDisplayedElementsInRow();
		highLightElement(driver, displayedRecord_1, "Displayed Record", test);
		TimeUtil.shortWait();
		click3(searchAreaDocRepoID, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_Title, "'Title'option", "'Title'option should be clicked.", "'Title'option", "'Title'option");
		sendKeys(textBoxdocRepoList, "Enter with valid 'Title'", testData.get("documentRepoIDTitle").trim(),
				"should be enter with valid 'Title'", "valid <b>'Title'</b>", "Title");
		click3(buttonApply_, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		highlightDisplayedElementsInRow();
		highLightElement(driver, displayedRecord_1, "Displayed Record", test);
		click3(radioButtonDocRepoList, "selected record", "selected record should be clicked.", "selected record",
				"selected record");
		click3(addButtonSelectedDocumentRepo, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue() + CommonStrings.ShouldBeClicked_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue(), CommonStrings.Addbutton_Str.getValue());
		TimeUtil.shortWait();

		highLightElement(driver, label_Mirror_Department, label_Mirror_Department.getText(), test);
		click3(addButton_DepartmentMirror, "‘Department’ Add Item button.",
				"‘Department’ Add Item button should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ "‘Department List’ pop up window should be displayed.",
				"‘Department’ Add Item button.</div>" + "</div>" + "<div><b>*</b>"
						+ "‘Department List’ pop up window is displayed.",
				"Department List");
		highLightElement(driver, label_Mirror_DepartmentList, label_Mirror_DepartmentList.getText(), test);
		highLightElement(driver, lblSearchBy_DepartmentList, lblSearchBy_DepartmentList.getText(), test);

		click3(searchArea_DepartmentList, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
		TimeUtil.mediumWait();
		click3(ddSelect_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "'Unique Code' option");
		sendKeys(textBoxDepartment, "search with valid 'Unique Code'",
				testData.get("mirrorDepartmentUniqueCode").trim(), "should be entre with valid 'Unique Code'",
				"valid <b>'Unique Code'</b>", "Unique Code");
		click3(buttonApply_DepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
//		highlightDisplayedElementsInRow();
		highLightElement(driver, display_Selected_Department, "Displayed Record for department List", test);
		TimeUtil.shortWait();
		click3(searchArea_DepartmentList, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_DepartmentName, "'Department Name' option ", "'Department Name' option should be clicked",
				"'Department Name' option", "'Department Name' option");
		sendKeys(textBoxDepartment, "search with valid 'Department Name'", testData.get("mirrorDepartmentName").trim(),
				"should be entre with valid 'Department Name'", "valid <b>'Department Name'<b>", "Department Name");
		click3(buttonApply_DepartmentList, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
//		highlightDisplayedElementsInRow();
		TimeUtil.shortWait();
		highLightElement(driver, display_Selected_Department, "Displayed Record for department List", test);
		click3(button_add_selectedDepartment, "Selected the Required ‘Department’",
				CommonStrings.Addbutton_Str.getValue() + CommonStrings.ShouldBeClicked_Str.getValue() + "</div>"
						+ "<div><b>*</b>" + " Selected the Required ‘Department’ should displayed",
				CommonStrings.Addbutton_Str.getValue() + "</div>" + "<div><b>*</b>"
						+ "Selected the Required ‘Department’ is displayed",
				CommonStrings.Addbutton_Str.getValue());
		click3(button_MainAdd_selectedDepartment, CommonStrings.Addbutton_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue() + CommonStrings.ShouldBeClicked_Str.getValue(),
				CommonStrings.Addbutton_Str.getValue(), CommonStrings.Addbutton_Str.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, label_Mirror_RepositoryType, label_Mirror_RepositoryType.getText(), test);
		highLightElement(driver, inputField_repoType, inputField_repoType.getText(), test);
		// ------------------------------------------------------------------------
		// Section-1 mirror
		scrollToViewElement(label_Section_1Mirror);
		highLightElement(driver, label_Section_1Mirror, label_Section_1Mirror.getText(), test);
		highLightElement(driver, label_SectionTitle_Section_1, label_SectionTitle_Section_1.getText(), test);
		highLightElement(driver, inputValue_SectionTitle_Section_1, inputValue_SectionTitle_Section_1.getText(), test);
		highLightElement(driver, label_SectionID_Section_1, label_SectionID_Section_1.getText(), test);
		highLightElement(driver, inputValue_SectionID_Section_1, inputValue_SectionID_Section_1.getText(), test);
		highLightElement(driver, label_DisplaySequenceNo_Section_1, label_DisplaySequenceNo_Section_1.getText(), test);
		highLightElement(driver, inputValue_DisplaySequenceNo_Section_1,
				inputValue_DisplaySequenceNo_Section_1.getText(), test);
		// Section-2 mirror
		scrollToViewElement(label_Section_2Mirror);
		highLightElement(driver, label_Section_2Mirror, label_Section_2Mirror.getText(), test);
		highLightElement(driver, label_SectionTitle_Section_2, label_SectionTitle_Section_2.getText(), test);
		highLightElement(driver, inputValue_SectionTitle_Section_2, inputValue_SectionTitle_Section_2.getText(), test);
		highLightElement(driver, label_SectionID_Section_2, label_SectionID_Section_2.getText(), test);
		highLightElement(driver, inputValue_SectionID_Section_2, inputValue_SectionID_Section_2.getText(), test);
		highLightElement(driver, label_DisplaySequenceNo_Section_2, label_DisplaySequenceNo_Section_2.getText(), test);
		highLightElement(driver, inputValue_DisplaySequenceNo_Section_2,
				inputValue_DisplaySequenceNo_Section_2.getText(), test);
		scrollToViewElement(label_MainRepositoryCategory);

		waitForClickability(label_MainRepositoryCategory);
//		waitForElementVisibile(Ele);
//		clickOnElement(radioButton_MainRepositoryCategory);
//		highLightElement(driver, label_HeadingRepositoryCategory, label_HeadingRepositoryCategory.getText(), test);
		TimeUtil.mediumWait();
		click3(label_MainRepositoryCategory, "main repository category",
				"main repository category should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ " main document repository registration initiation screen should be displayed",
				"main repository category.</div>" + "</div>" + "<div><b>*</b>"
						+ " main document repository registration initiation screen is displayed",
				"main repository");
		TimeUtil.shortWait();

		click3(hyperlink_ViewExisting_DocRepository, "'View Existing'button",
				"'View Existing'button should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ " list of available 'Document repository'records should be available",
				"'View Existing'button.</div>" + "</div>" + "<div><b>*</b>"
						+ " list of available 'Document repository'records are available",
				"'View Existing'button");
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		waitForElementVisibile(heading_ViewExisting_DocRepo);
		highLightElement(driver, heading_ViewExisting_DocRepo, heading_ViewExisting_DocRepo.getText(), test);
		TimeUtil.shortWait();
		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendTextWithoutHighlight(globalSearch_Area, testData.get("viewExistingRepoID").trim(),
				testData.get("viewExistingRepoID"));
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_DocumentRepositoryID, "'Document Repository ID' option",
				"'Document Repository ID' option should be clicked.", "'Document Repository ID' option",
				"'Document Repository ID' option");
		sendKeys(txtBoxMainDocType, "search with valid 'Document Repository ID'",
				testData.get("viewExistingRepoID").trim(), "should be enter with valid 'Document Repository ID'",
				"valid 'Document Repository ID'", "Document Repository ID");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		// ---Select By Dropdown advance search button Initiated_Between---------------
//		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
//				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
//				btnApply_Calendar_Date, btnAdvanceSearch);

		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());

		click3(ddSelect_Title, "'Title' option", "'Title' option should be clicked.", "'Title' option",
				"'Title' option");
		sendKeys(txtBoxDescription, "search with valid 'Title'", testData.get("viewExistingRepoTitle") + "%",
				"should be enter with valid 'Title'", "valid <b>'Title'</b>", "Title");

		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		// -----------------------------------------
		highlightDisplayedElementsInRow();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "</div>" + "<div><b>*</b>"
						+ " 'Document Repository' record screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "</div>" + "<div><b>*</b>"
						+ " 'Document Repository' record screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, headingSpecificDocRepository, headingSpecificDocRepository.getText(), test);
		highLightElement(driver, subHeadingSpecificDocumentReposotory, subHeadingSpecificDocumentReposotory.getText(),
				test);
		TimeUtil.shortWait();
		highLightElement(driver, label_RepositoryCategory, label_RepositoryCategory.getText(), test);
		highLightElement(driver, value_RepositoryCategory, value_RepositoryCategory.getText(), test);
		highLightElement(driver, label_Title, label_Title.getText(), test);
		highLightElement(driver, value_Title, value_Title.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(label_DocumentRepositoryID);
		highLightElement(driver, label_DocumentRepositoryID, label_DocumentRepositoryID.getText(), test);
		highLightElement(driver, value_DocumentRepositoryID, value_DocumentRepositoryID.getText(), test);
		highLightElement(driver, label_Department, label_Department.getText(), test);
		highLightElement(driver, value_Department, value_Department.getText(), test);
		highLightElement(driver, label_Other_Details, label_Other_Details.getText(), test);
		highLightElement(driver, value_OtherDetails, value_OtherDetails.getText(), test);
		highLightElement(driver, label_NoOFSections, label_NoOFSections.getText(), test);
		highLightElement(driver, value_NoOFSections, value_NoOFSections.getText(), test);
		// Section 1 Flow
		scrollToViewElement(label_Section_1ViewExisting);
		highLightElement(driver, label_Section_1ViewExisting, label_Section_1ViewExisting.getText(), test);
		highLightElement(driver, labelSectionTitle_Section_1, labelSectionTitle_Section_1.getText(), test);
		highLightElement(driver, value_SectionTitle_Section_1, value_SectionTitle_Section_1.getText(), test);
		highLightElement(driver, labelSectionID_Section_1, labelSectionID_Section_1.getText(), test);
		highLightElement(driver, valueSectionID_Section_1, valueSectionID_Section_1.getText(), test);
		highLightElement(driver, labelDisplaySequenceNumber_Section_1, labelDisplaySequenceNumber_Section_1.getText(),
				test);
		highLightElement(driver, valueDisplaySequenceNumber_Section_1, valueDisplaySequenceNumber_Section_1.getText(),
				test);
		// Section 2 Flow
		scrollToViewElement(label_Section_2ViewExisting);
		TimeUtil.mediumWait();
		highLightElement(driver, label_Section_2ViewExisting, label_Section_2ViewExisting.getText(), test);
		highLightElement(driver, labelSectionTitle_Section_2, labelSectionTitle_Section_2.getText(), test);
		highLightElement(driver, value_SectionTitle_Section_2, value_SectionTitle_Section_2.getText(), test);
		highLightElement(driver, labelSectionID_Section_2, labelSectionID_Section_2.getText(), test);
		highLightElement(driver, valueSectionID_Section_2, valueSectionID_Section_2.getText(), test);
		highLightElement(driver, labelDisplaySequenceNumber_Section_2, labelDisplaySequenceNumber_Section_2.getText(),
				test);
		highLightElement(driver, valueDisplaySequenceNumber_Section_2, valueDisplaySequenceNumber_Section_2.getText(),
				test);
		TimeUtil.shortWait();
		scrollToViewElement(backButtonSpecificDocRepositoryWindow);
		highLightElement(driver, backButtonSpecificDocRepositoryWindow, "back Button Specific Departmet Window", test);
		click3(backButtonSpecificDocRepositoryWindow, "back button", "back button should be clicked.", "back button",
				"back button");
		TimeUtil.shortWait();
		click3(closeButtonViewExisting, "close button for view existing window",
				"close button for view existing window should be clicked.", "close button for view existing window",
				"close button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		// New workflow registration flow------
		TimeUtil.shortWait();
		scrollToViewElement(labelPageHeading);
		waitForElementVisibile(labelPageHeading);
		highLightElement(driver, labelPageHeading, labelPageHeading.getText(), test);
		waitForElementVisibile(labelPage_SubHeading);
		scrollToViewElement(labelPage_SubHeading);
		highLightElement(driver, labelPage_SubHeading, labelPage_SubHeading.getText(), test);
		TimeUtil.shortWait();
//		scrollUpPage(driver);
//		scrollToViewElement(label_MainRepositoryCategory);
//		waitForClickability(label_MainRepositoryCategory);
//		TimeUtil.mediumWait();
//	s	click3(label_MainRepositoryCategory, "Main repository category",
//				"Main repository category should be clicked.</div>" + "</div>" + "<div><b>*</b>"
//						+ " Main document repository registration initiation screen should be displayed",
//				"Main repository category.</div>" + "</div>" + "<div><b>*</b>"
//						+ " Main document repository registration initiation screen is displayed",
//				"Main repository");

		// New Repository registration Flow

		// Document existing Repo Flow.
		scrollToViewElement(heading_CopyFrom_ExistingDocRepository);
		highLightElement(driver, heading_CopyFrom_ExistingDocRepository,
				heading_CopyFrom_ExistingDocRepository.getText(), test);
		click3(addButton_CopyFrom_ExistingDocRepository, "copy from Existing Document Repository Button",
				"copy from Existing Document Repository Button should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ " Existing 'Document Repository' records should be available",
				"copy from Existing Document Repository Button. </div>" + "</div>" + "<div><b>*</b>"
						+ " Existing 'Document Repository' records is available",
				"Existing 'Document Repository'");
		TimeUtil.shortWait();
		highLightElement(driver, heading_DocumentRepositoryList_existing,
				heading_DocumentRepositoryList_existing.getText(), test);
		click3(closeButton_DocumentRepositoryList_existing, "existing 'Document Repository List' window close Button.",
				"existing 'Document Repository List' window close Button should be clicked.",
				"existing 'Document Repository List' window close Button.", "close Button.");
		TimeUtil.shortWait();
		// -----------------------------------------------------------------------
		highLightElement(driver, label_DocumentRepoID, label_DocumentRepoID.getText(), test);

		sendKeys(inputField_DocumentRepoID, "enter valid 'Document Repository ID'", initDcoumentRepoID,
				"should be enter with valid 'Document Repository ID'", "valid 'Document Repository ID'",
				"Document Repository ID");
		TimeUtil.shortWait();
		highLightElement(driver, label_title, label_title.getText(), test);
		sendKeys(inputField_title, "enter valid 'Title'", initDocumentRepoTitle, "should be enter with valid 'Title'",
				"valid <b>'Title'</b>", "Title");
		TimeUtil.shortWait();
		highLightElement(driver, labelRepositoryType_Registration, labelRepositoryType_Registration.getText(), test);
		highLightElement(driver, value_RepositoryType_Registration, value_RepositoryType_Registration.getText(), test);

		highLightElement(driver, label_Department_RepoReg, label_Department_RepoReg.getText(), test);
		highLightElement(driver, addButton_Department_RepoReg, addButton_Department_RepoReg.getText(), test);

		click3(addButton_Department_RepoReg, "‘Department’ Add Item button.",
				"‘Department’ Add Item button should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Department List’ pop up window should be displayed.",
				"‘Department’ Add Item button.</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Department List’ pop up window is displayed.",
				"Department List");
		highLightElement(driver, heading_DepartmentWindow, heading_DepartmentWindow.getText(), test);
		click3(globalSearch_DepartmentList, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		sendTextWithoutHighlight(globalSearch_Area, testData.get("departmentUniqueCode").trim(),
				testData.get("departmentUniqueCode"));
		highLightElement(driver, displayedRecord_1, displayedRecord_1.getText(), test);
		TimeUtil.shortWait();

		highLightElement(driver, labelSearchBy_DepartmentList_RepoRegistration,
				labelSearchBy_DepartmentList_RepoRegistration.getText(), test);
		click3(searchArea_DepartmentList_RepoRegistration, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "Unique Code");
		sendKeys(textBox_department_RepoRegistration, "search with valid 'Unique Code'",
				testData.get("departmentUniqueCode").trim(), "should be enter with valid 'Unique Code'",
				"valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();
		click3(buttonApply_Department_RepoRegistration, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, displayedRecord_1.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, labelSearchBy_DepartmentList_RepoRegistration,
				labelSearchBy_DepartmentList_RepoRegistration.getText(), test);

		click3(searchArea_DepartmentList_RepoRegistration, CommonStrings.searchByDropdown_DSC.getValue(),
				CommonStrings.searchByDropdown_AC.getValue(), CommonStrings.searchByDropdown_AR.getValue(),
				CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_DepartmentName, "'Department Name' option", "'Department Name' option should be clicked.",
				"'Department Name' option", "Department Name");
		sendKeys(textBox_department_RepoRegistration, "search with valid 'department Name'",
				testData.get("departmentName"), "should be enter with valid 'department Name'",
				"valid <b>'department Name'</b>", "department Name");
		TimeUtil.shortWait();
		click3(buttonApply_Department_RepoRegistration, CommonStrings.ApplyButton_DSC.getValue(),
				CommonStrings.ApplyButton_AC.getValue(), CommonStrings.ApplyButton_AR.getValue(),
				CommonStrings.ApplyButton_DSC.getValue());

//		highLightElement(driver, displayedRecord_1, displayedRecord_1.getText(), test);
		TimeUtil.mediumWait();
		click3(radioButtonSelected_Department, "Selected the Required ‘Department’",
				"Selected the Required ‘Department’ should be clicked", "Selected the Required ‘Department’.",
				"selected Department");
		TimeUtil.shortWait();
		click3(addButton_Department, CommonStrings.Addbutton_Str.getValue(), CommonStrings.Addbutton_Str.getValue()
				+ CommonStrings.ShouldBeClicked_Str.getValue() + "</div>" + "<div><b>*</b>"
				+ " The screen should be closed and redirected to ‘Document Repository Registration Initiation’ screen.",
				CommonStrings.Addbutton_Str.getValue() + "</div>" + "<div><b>*</b>"
						+ " The screen is closed and redirected to ‘Document Repository Registration Initiation’ screen.",
				CommonStrings.Addbutton_Str.getValue());

		highLightElement(driver, label_OtherDetailsRepoRegistration, label_OtherDetailsRepoRegistration.getText(),
				test);
		sendKeys(textArea_OtherDetailsRepoRegistration, "enter other details", testData.get("otherDetails"),
				"should be enter other details", "<b>other details</b>", "other details");
		highLightElement(driver, label_NoOfSections_RepoRegistration, label_NoOfSections_RepoRegistration.getText(),
				test);
		highLightElement(driver, textArea_NoOfSections_RepoRegistration,
				textArea_NoOfSections_RepoRegistration.getText(), test);
		// Section-1 Flow
		highLightElement(driver, label_Section_1RepoRegistration, label_Section_1RepoRegistration.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(label_SectionTitle_Section_1RepoReg);
		highLightElement(driver, label_SectionTitle_Section_1RepoReg, label_SectionTitle_Section_1RepoReg.getText(),
				test);
		sendKeys(inputField_SectionTitle_Section_1RepoReg, "enter section 'one' title", initDcoumentRepoSection_1,
				"should be enter section 'one' title", "section 'one' title", "section 'one' title");

		highLightElement(driver, label_SectionID_Section_1RepoReg, label_SectionID_Section_1RepoReg.getText(), test);
		sendKeys(inputField_SectionID_Section_1RepoReg, "enter section ID 'one' title", initDcoumentRepoSection_1,
				"should be enter section ID 'one' title", "<b>section ID 'one' title</b>", "section ID 'one' title");

		highLightElement(driver, label_DisplaySequenceNo_Section_1RepoReg,
				label_DisplaySequenceNo_Section_1RepoReg.getText(), test);
		highLightElement(driver, inputField_DisplaySequenceNo_Section_1RepoReg,
				inputField_DisplaySequenceNo_Section_1RepoReg.getText(), test);
		// Section-2 Flow
		scrollToViewElement(label_Section_2RepoRegistration);
		highLightElement(driver, label_Section_2RepoRegistration, label_Section_2RepoRegistration.getText(), test);

		scrollToViewElement(label_SectionTitle_Section_2RepoReg);
		highLightElement(driver, label_SectionTitle_Section_2RepoReg, label_SectionTitle_Section_2RepoReg.getText(),
				test);
		sendKeys(inputField_SectionTitle_Section_2RepoReg, "enter section 'two' title", initDcoumentRepoSection_2,
				"should be enter section 'two' title", "<b>section 'two' title</b>", "section 'two' title");

		highLightElement(driver, label_SectionID_Section_2RepoReg, label_SectionID_Section_2RepoReg.getText(), test);
		sendKeys(inputField_SectionID_Section_2RepoReg, "enter section ID 'two' title", initDcoumentRepoSection_2,
				"should be enter section ID 'two' title", "<b>section ID 'two' title</b>", "section ID 'two' title");

		highLightElement(driver, label_DisplaySequenceNo_Section_2RepoReg,
				label_DisplaySequenceNo_Section_2RepoReg.getText(), test);
		highLightElement(driver, inputField_DisplaySequenceNo_Section_2RepoReg,
				inputField_DisplaySequenceNo_Section_2RepoReg.getText(), test);
		// -------------------------------------------------------------------
		TimeUtil.shortWait();
		scrollToViewElement(buttonSubmitEsignTop);
		TimeUtil.mediumWait();
		click3(buttonSubmitEsignTop, CommonStrings.Submitbutton_DSC.getValue(),
				CommonStrings.Submitbutton_AC.getValue(), CommonStrings.Submitbutton_AR.getValue(),
				CommonStrings.Submitbutton_DSC.getValue());
//		WebElement initUserName = driver.findElement(By.xpath("//input[@id='UserESignUName']"));
//		TimeUtil.shortWait();
//		highLightElement(driver, initUserName, initUserName.getText(), test);
//		String esignUserName = initUserName.getAttribute("value").trim();
//		// Find the element and retrieve its attribute
////        WebElement element = driver.findElement(By.id("your_element_id"));
////        String attributeValue = element.getAttribute("your_attribute");
//
//		// Remove spaces from the attribute value
//		String initEsignUserName = esignUserName.replaceAll("\\s+", "");
//
//		// Use the cleaned attribute value for further processing
//		System.out.println("Original Attribute Value: " + esignUserName);
//		System.out.println("Cleaned Attribute Value: " + initEsignUserName);

		TimeUtil.mediumWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD")); // epiqpwd
		TimeUtil.shortWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();
		// -------------------------------------------------------------------------
		// Audit trails for new Documents Repository registration

		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		click3(subMenuAuditTrailsDocumentsRepository, "document repository sub menu",
				"document repository sub menu should be clicked.", "document repository sub menu",
				"document repository sub menu");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForElementVisibile(lbl_AuditTrailsDocumentStageHeading);
		highLightElement(driver, lbl_AuditTrailsDocumentStageHeading, "lbl_AuditTrailsDocumentStageHeading", test);
		TimeUtil.shortWait();

		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initDocumentRepoTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initDocumentRepoTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

//		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				CommonStrings.ClientSearchIcon_DSC.getValue());
//		TimeUtil.shortWait();
//		sendTextWithoutHighlight(globalSearch_Area, initDcoumentRepoID, initDcoumentRepoID);
//		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "Displayed Record with global search", test);
//		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_DocumentRepositoryID, "'Document Repository ID' option",
				"'Document Repository ID' option should be clicked.", "'Document Repository ID' option",
				"Document Repository ID");
		sendKeys(txtBoxMainDocType, "search with valid 'Document Repository ID'", initDcoumentRepoID,
				"should be entre with valid 'Document Repository ID'", "valid <b>'Document Repository ID'</b>",
				"Document Repository ID");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Selected Record", test);
		// ---Select By Dropdown advance search button Initiated_Between---------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);

		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_Title, "'Title' option", "'Title' option should be clicked.", "'Title' option", "Title");
		sendKeys(txtBoxDescription, "search with valid 'Title'", initDocumentRepoTitle + "%",
				"should be enter with valid 'Title'", "valid <b>'Title'<b> ", "Title");

		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highlightDisplayedElementsInRow();
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lblAuditTrailsHeading, "lblAuditTrailsHeading", test);
		highLightElement(driver, lblAuditTrailsSubHeading, "lblAuditTrailsSubHeading", test);
		TimeUtil.shortWait();

		highLightElement(driver, label_RepositoryCategory_AT, label_RepositoryCategory_AT.getText(), test);
		verifyExactCaption(value_RepositoryCategory_AT, testData.get("repositoryCategory"),
				testData.get("repositoryCategory"));

		highLightElement(driver, label_Title_AT, label_Title_AT.getText(), test);
		verifyExactCaption(value_Title_AT, initDocumentRepoTitle, initDocumentRepoTitle);

		highLightElement(driver, label_DocumentRepositoryID_AT, label_DocumentRepositoryID_AT.getText(), test);
		verifyExactCaption(value_DocumentRepositoryID_AT, initDcoumentRepoID, initDcoumentRepoID);

		highLightElement(driver, label_RepositoryType_AT, label_RepositoryType_AT.getText(), test);
		verifyExactCaption(value_RepositoryType_AT, testData.get("repositoryType"), testData.get("repositoryType"));

		highLightElement(driver, label_Department_AT, label_Department_AT.getText(), test);
		verifyExactCaption(value_Department_AT, testData.get("departmentAuditTrails"),
				testData.get("departmentAuditTrails"));

		highLightElement(driver, label_OtherDetails_AT, label_OtherDetails_AT.getText(), test);
		verifyExactCaption(value_OtherDetails_AT, testData.get("otherDetails"), testData.get("otherDetails"));

		highLightElement(driver, label_NoOfSections_AT, label_NoOfSections_AT.getText(), test);
		verifyExactCaption(value_NoOfSections_AT, testData.get("noOfSections"), testData.get("noOfSections"));

		TimeUtil.shortWait();
		scrollToViewElement(label_Section_1ViewExisting);
		highLightElement(driver, label_Section_1ViewExisting, label_Section_1ViewExisting.getText(), test);
		verifyCaptionContains(label_Section_1ViewExisting, testData.get("sectionOne"), testData.get("sectionOne"));
		highLightElement(driver, labelSectionTitle_Section_1, labelSectionTitle_Section_1.getText(), test);
		verifyExactCaption(value_SectionTitle_Section_1, initDcoumentRepoSection_1, initDcoumentRepoSection_1);
		highLightElement(driver, labelSectionID_Section_1, labelSectionID_Section_1.getText(), test);
		verifyExactCaption(valueSectionID_Section_1, initDcoumentRepoSection_1, initDcoumentRepoSection_1);

		highLightElement(driver, labelDisplaySequenceNumber_Section_1, labelDisplaySequenceNumber_Section_1.getText(),
				test);
		verifyExactCaption(valueDisplaySequenceNumber_Section_1, testData.get("displaySequenceNoOne"),
				testData.get("displaySequenceNoOne"));

		scrollToViewElement(label_Section_2ViewExisting);
		highLightElement(driver, label_Section_2ViewExisting, label_Section_2ViewExisting.getText(), test);
		verifyCaptionContains(label_Section_2ViewExisting, testData.get("sectionTwo"), testData.get("sectionTwo"));
		highLightElement(driver, labelSectionTitle_Section_2, labelSectionTitle_Section_2.getText(), test);
		verifyExactCaption(value_SectionTitle_Section_2, initDcoumentRepoSection_2, initDcoumentRepoSection_2);

		highLightElement(driver, labelSectionID_Section_2, labelSectionID_Section_2.getText(), test);
		verifyExactCaption(valueSectionID_Section_2, initDcoumentRepoSection_2, initDcoumentRepoSection_2);

		highLightElement(driver, labelDisplaySequenceNumber_Section_2, labelDisplaySequenceNumber_Section_2.getText(),
				test);
		verifyExactCaption(valueDisplaySequenceNumber_Section_2, testData.get("displaySequenceNoTwo"),
				testData.get("displaySequenceNoTwo"));

		TimeUtil.shortWait();
		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, lbl_FinalStatus_1.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, lbl_Events_1.getText(), test);

		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
				val_Initiated_Remarks_1);
		// -------------------------------------------------------------------------
//		scrollToViewElement(lblInitiated_1);
//		verifyCaptionContains(val_Initiator_User_1, Constants.INIT_ACTIONBY_VAL, "skumar5.5(5)");
//		String currentDate = getCurrentDate("dd MMM yyyy");
////		System.out.println(Currentdate);
////		validateDateFormat(val_Initiated_Date_1, "CurrentDate");
//		validateMultipleDateFormats(val_Initiated_Date_1);
////		verifyCaptionContains(val_Initiated_Date_1, currentDate, "currentDate");
//
//		verifyExactCaption(lblRemarks_Initiate_1, Constants.EVENTS_REMARKS_REASON, "Remarks/Reasons");
//
//		highLightElement(driver, val_Initiated_Remarks_1, "Remarks_Reasons", test);// remarks
		// -------------------------------------------------------------------------

		TimeUtil.shortWait();
		scrollToViewElement(lbl_ValNoOfApprovalRequird1_1);
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				Constants.NoOF_APPROVALS_REQUIREDAS0);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		TimeUtil.shortWait();
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.CloseButtonAuditTrails_DSC.getValue());

	}

	/*
	 * This tests is about Verifying of Document type mapping stage Audit Trails.
	 * with no approval.
	 */

	public void document_TypeMappingWith_AuditTrails(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager menu");
		click3(documentManagerMasters, CommonStrings.Masters_DSC.getValue(), CommonStrings.Masters_AC.getValue(),
				CommonStrings.Masters_AR.getValue(), CommonStrings.Masters_DSC.getValue());
		TimeUtil.shortWait();
		click3(menuDocumentTypeMapping, "Document Type Mapping",
				"Document Type Mapping should be clicked.</div>" + "</div>" + "<div><b>*</b>"
						+ " 'Document Type Mapping Document Repository List’ screen should be displayed.</div>"
						+ "</div>" + "<div><b>*</b>"
						+ " The screen should contain list of all Active ‘Document Repositories’.",
				"Document Type Mapping.</div>" + "</div>" + "<div><b>*</b>"
						+ " 'Document Type Mapping Document Repository List’ screen is displayed.</div>" + "</div>"
						+ "<div><b>*</b>" + " The screen contains list of all Active ‘Document Repositories’.",
				"Document Type Mapping");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForElementVisibile(heading_DocumentTypeMapping);
		highLightElement(driver, heading_DocumentTypeMapping, heading_DocumentTypeMapping.getText(), test);
		TimeUtil.shortWait();
		if (globalSearch_Area.isDisplayed()) {
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initDocumentRepoTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + "btnAdvanceSearch Button", test);

		} else {
			click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
					CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
					"Client Search Icon");

			TimeUtil.shortWait();
			waitForElementVisibile(globalSearch_Area);
			sendTextWithouHighlight3(globalSearch_Area, CommonStrings.ClientSearchInputField_DSC.getValue(),
					initDocumentRepoTitle, CommonStrings.ClientSearchInputField_AC.getValue(),
					CommonStrings.ClientSearchInputField_AR.getValue());
			TimeUtil.shortWait();
			click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
					CommonStrings.TotalRecordCountButton_AC.getValue(),
					CommonStrings.TotalRecordCountButton_AR.getValue(),
					CommonStrings.TotalRecordCountButton_DSC.getValue());
			click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
					CommonStrings.TotalRecordCountCloseBtn_DSC.getValue());
			highLightElement(driver, btnAdvanceSearch, btnAdvanceSearch.getText() + " Button", test);

		}

//		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),s
//				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
//				CommonStrings.ClientSearchIcon_DSC.getValue());
//		TimeUtil.shortWait();
//		sendTextWithoutHighlight(globalSearch_Area, initDocumentRepoTitle, initDocumentRepoTitle);
//		TimeUtil.shortWait();
//		highLightElement(driver, displayedRecord_1, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());

		click3(dd_Select_DocumentRepositoryID, "'Document Repository ID' option",
				"'Document Repository ID' option should be clicked.", "'Document Repository ID' option",
				"Document Repository ID");
//				
		sendKeys(txtBoxMainDocType, "search with valid 'Document Repository ID'", initDcoumentRepoID,
				"should be enter with valid 'Document Repository ID'", "valid <b>'Document Repository ID'</b>",
				"Document Repository ID");

		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Selected Record", test);
//		// ---Select By Dropdown advance search button Initiated_Between---------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);

		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());

		click3(dd_Select_Title, "'Title' option", "'Title' option should be clicked.", "'Title' option", "Title");
		sendKeys(txtBoxDescription, "search with valid 'Title'", initDocumentRepoTitle + "%",
				"should be enter with valid 'Title'", "valid <b>'Title'</b>", "Title");

		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highlightDisplayedElementsInRow();
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue() + "</div>" + "</div>" + "<div><b>*</b>"
						+ " 'Document Type Mapping Document Repository List' record screen should be displayed."
						+ "</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Available Sections – Document Repository List’ screen should be displayed.",
				CommonStrings.SelectedRecord_AR.getValue() + "</div>" + "</div>" + "<div><b>*</b>"
						+ " 'Document Type Mapping Document Repository List' record screen is displayed." + "</div>"
						+ "</div>" + "<div><b>*</b>"
						+ " ‘Available Sections – Document Repository List’ screen is displayed.",
				CommonStrings.SelectedRecord_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, heading_AvailableSection_RepositoryList,
				heading_AvailableSection_RepositoryList.getText(), test);
		TimeUtil.shortWait();
		highlightDisplayedElementsInRow();

		List<WebElement> section_One = driver.findElements(By.xpath("//parent::tbody/child::tr[1]/descendant::td"));

		if (!section_One.isEmpty()) {
			int i;
			for (i = 1; i <= section_One.size(); i++) {
				System.out.println(section_One.size());

				WebElement sectionOne = driver
						.findElement(By.xpath("//parent::tbody/child::tr[1]/descendant::td[" + i + "]"));
				highLightElement(driver, sectionOne, sectionOne.getText(), test);
			}
		}
		TimeUtil.shortWait();
		List<WebElement> section_Two = driver.findElements(By.xpath("//parent::tbody/child::tr[2]/descendant::td"));

		if (!section_Two.isEmpty()) {
			int j;
			for (j = 1; j <= section_Two.size(); j++) {
				System.out.println(section_Two.size());

				WebElement sectionTwo = driver
						.findElement(By.xpath("//parent::tbody/child::tr[2]/descendant::td[" + j + "]"));
				highLightElement(driver, sectionTwo, sectionTwo.getText(), test);
			}
		}
		click3(hyperlink_Section_One, "required ‘Section ID'.",
				"required ‘Section ID' should be clicked." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Document Type Mapping Registration Initiation’ screen should be displayed." + "</div>"
						+ "</div>" + "<div><b>*</b>"
						+ " List of Active ‘Document Types’ should be listed under ‘Available Item(s)’.",
				"required ‘Section ID ." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Document Type Mapping Registration Initiation’ screen is displayed." + "</div>" + "</div>"
						+ "<div><b>*</b>" + " List of Active ‘Document Types’ is  listed under ‘Available Item(s)’.",
				"Document Types");
		TimeUtil.shortWait();
		scrollToViewElement(labelPageHeading);
		waitForElementVisibile(labelPageHeading);
		highLightElement(driver, labelPageHeading, labelPageHeading.getText(), test);
		waitForElementVisibile(labelPage_SubHeading);
		highLightElement(driver, labelPage_SubHeading, labelPage_SubHeading.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, label_DocumentRepository, label_DocumentRepository.getText(), test);
		highLightElement(driver, value_DocumentRepository, value_DocumentRepository.getText(), test);
		highLightElement(driver, label_SectionID, label_SectionID.getText(), test);
		highLightElement(driver, value_SectionID, value_SectionID.getText(), test);
		highLightElement(driver, label_SelectedItems, label_SelectedItems.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(inutField_SelectedItems);
		TimeUtil.shortWait();
//		sendKeysWithoutHighlight(inutField_SelectedItems, "enter with valid 'Document Type'",
//				testData.get("documentTypeDocRepoInput"), "should be enter with valid 'Document Type'",
//				"valid <b>'Document Type'</b>", "Document Type");
//		TimeUtil.shortWait();
		scrollToViewElement(dd_Select_DocumentType_DocMapping);
		TimeUtil.mediumWait();
		click3(dd_Select_DocumentType_DocMapping, "'Document Type' option", "'Document Type' option should be clicked."
				+ "</div>" + "</div>" + "<div><b>*</b>"
				+ " All the available ‘Document Types’ should be de-selected and listed under ‘Available Item(s)’",
				"'Document Type' option." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " All the available ‘Document Types’ is de-selected and listed under ‘Available Item(s)’",
				"Document Type");

		TimeUtil.shortWait();
		highLightElement(driver, button_Left_rightAll, "Button Left to Right All", test);
		highLightElement(driver, button_Left_rightSelected_One, "Button Left to right Selected One", test);
		highLightElement(driver, button_Left_leftSelected_One, "Button Left to left Selected One", test);
		highLightElement(driver, button_Left_leftAll, "Button Left to left All", test);
		TimeUtil.shortWait();
		click3(button_Left_rightSelected_One, "selected required ‘Document Types’",
				"selected required ‘Document Types’ should be clicked." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " Selected ‘Document Types’ should be listed under ‘Selected Item(s)’.",
				"selected required ‘Document Types’." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " Selected ‘Document Types’ is listed under ‘Selected Item(s)’.",
				"Selected Item(s)");
		highLightElement(driver, label_AvaialableItems, label_AvaialableItems.getText(), test);
		highLightElement(driver, inputField_AvaialableItems, "Value of Avaialable Items", test);
		highLightElement(driver, dd_Select_DocumentType_DocMapping_AvailableItems,
				dd_Select_DocumentType_DocMapping_AvailableItems.getText(), test);
		TimeUtil.shortWait();
		// -------------------------------------------------------------------

		TimeUtil.shortWait();
		scrollToViewElement(btnSubmitEsignDown);
		click3(btnSubmitEsignDown, CommonStrings.Submitbutton_DSC.getValue(), CommonStrings.Submitbutton_AC.getValue(),
				CommonStrings.Submitbutton_AR.getValue(), CommonStrings.Submitbutton_DSC.getValue());
		TimeUtil.shortWait();
		esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SSD")); // epiqpwd
		TimeUtil.mediumWait();
		// save unique code of confirmation text
		saveUniqueCode(driver, txtConfirmationEsignText);
		TimeUtil.shortWait();
		docTypeMapCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + docTypeMapCode);
		setDocTypeMapUniqueCode(initDocTypeMapUniqueCode = docTypeMapCode);
		System.out.println("initDocTypeMapUniqueCode=" + initDocTypeMapUniqueCode);
		TimeUtil.shortWait();
		verifyeSignUniqueCode(eSignConfirmation_H, txtConfirmationEsignText, btnDonePopUp);
		TimeUtil.shortWait();
		// -------------------------------------------------------------------------
		// Audit trails for new Documents Type Mapping----------

		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager menu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		TimeUtil.shortWait();
		scrollToViewElement(subMenuAuditTrailsDocumentsTypeMapping);
		click3(subMenuAuditTrailsDocumentsTypeMapping, "Documents Type Mapping",
				"Documents Type Mapping sub menu should be clicked." + "</div>" + "<div><b>*</b>"
						+ " Document Type Mapping Audit Trails’ screen should be displayed.",
				"Documents Type Mapping." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " Document Type Mapping Audit Trails’ screen is displayed.",
				"Documents Type Mapping");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForElementVisibile(lbl_AuditTrailsDocumentStageHeading);
		highLightElement(driver, lbl_AuditTrailsDocumentStageHeading, "lbl_AuditTrailsDocumentStageHeading", test);
		TimeUtil.shortWait();
		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendTextWithoutHighlight(globalSearch_Area, initDcoumentRepoSection_1, initDcoumentRepoSection_1);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Record with global search", test);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());

		click3(ddSelect_Unique_Code, "'Unique Code' option", "'Unique Code' option should be clicked.",
				"'Unique Code' option", "'Unique Code' option");
		sendKeys(txtBoxMainDocType, "search with valid 'Unique Code'", initDocTypeMapUniqueCode,
				"should be enter with valid 'Unique Code'", "valid <b>'Unique Code'</b>", "Unique Code");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Selected Record", test);
//		// ---Select By Dropdown advance search button Initiated_Between---------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);

		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());

		click3(dd_Select_SectionID, "Section ID' option", "'Section ID' option should be clicked.",
				"'Section ID' option", "'Section ID' option");
		sendKeys(txtBoxDescription, "search with valid 'Section ID'", initDcoumentRepoSection_1 + "%",
				"should be entre with valid 'Section ID'", "valid <b>'Section ID'</b>", "Section ID");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highlightDisplayedElementsInRow();
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lblAuditTrailsHeading, "lblAuditTrailsHeading", test);
		highLightElement(driver, lblAuditTrailsSubHeading, "lblAuditTrailsSubHeading", test);
		TimeUtil.shortWait();
		highLightElement(driver, label_DocTypeMappingCode_AT, label_DocTypeMappingCode_AT.getText(), test);
		verifyExactCaption(value_DocTypeMappingCode_AT, initDocTypeMapUniqueCode,
				value_DocTypeMappingCode_AT.getText());

		highLightElement(driver, label_DocRepo_DocMapping_AT, label_DocRepo_DocMapping_AT.getText(), test);
		verifyExactCaption(value_DocRepo_DocMapping_AT, initDcoumentRepoID, value_DocRepo_DocMapping_AT.getText());

		highLightElement(driver, label_Section_DocMapping_AT, label_Section_DocMapping_AT.getText(), test);
		verifyExactCaption(value_Section_DocMapping_AT, initDcoumentRepoSection_1,
				value_Section_DocMapping_AT.getText());

		highLightElement(driver, label_SelectedDocuentType_AT, label_SelectedDocuentType_AT.getText(), test);
//		verifyExactCaption(value_SelectedDocuentType_AT, testData.get("documentTypeDocRepo"),
//				testData.get("documentTypeDocRepo"));
		highLightElement(driver, value_SelectedDocuentType_AT, value_SelectedDocuentType_AT.getText(), test);

		TimeUtil.shortWait();
		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, lbl_FinalStatus_1.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, lbl_Events_1.getText(), test);

		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
				val_Initiated_Remarks_1);
		// -------------------------------------------------------------------------
//		scrollToViewElement(lblInitiated_1);
//		verifyCaptionContains(val_Initiator_User_1, Constants.TEMPUSER, "skumar5.5");

//				System.out.println(Currentdate);
//		verifyCaptionContains(val_Initiated_Date_1, currentDate, "currentDate");
//
////		highLightElement(driver, initiateddate, "initiateddate", test);
//
//		verifyExactCaption(lblRemarks_Initiate_1, Constants.EVENTS_REMARKS_REASON, "Remarks/Reasons");
//
//		highLightElement(driver, val_Initiated_Remarks_1, "Remarks_Reasons", test);// remarks
		// -------------------------------------------------------------------------

		TimeUtil.shortWait();
		scrollToViewElement(lbl_ValNoOfApprovalRequird1_1);
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				Constants.NoOF_APPROVALS_REQUIREDAS0);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		TimeUtil.shortWait();
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.CloseButtonAuditTrails_DSC.getValue());
	}

	/*
	 * This tests is about Verifying of Document Authorization with active user
	 * stage Audit Trails. with no approval.
	 */

	public void documentAuthoraizationWith_AuditTrails(HashMap<String, String> testData) {

		TimeUtil.shortWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		click3(documentManagerMasters, CommonStrings.Masters_DSC.getValue(), CommonStrings.Masters_AC.getValue(),
				CommonStrings.Masters_AR.getValue(), CommonStrings.Masters_DSC.getValue());
		TimeUtil.shortWait();
		click3(menuDocumentAuthorization, "Document Authorization.",
				"Document Authorization should be clicked." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Document Authorization’ screen should be displayed.",
				"Document Authorization." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Document Authorization’ screen is displayed.",
				"‘Document Authorization’ menu");
		TimeUtil.shortWait();
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForElementVisibile(heading_DocumentAuthorization);
		highLightElement(driver, heading_DocumentAuthorization, heading_DocumentAuthorization.getText(), test);
		TimeUtil.shortWait();
//		highLightElement(driver, label_ConfigurationType, label_ConfigurationType.getText(), test);
//		highLightElement(driver, value_ConfigurationType, value_ConfigurationType.getText(), test);
//		highLightElement(driver, label_DocumentRepository_DocAutho, label_DocumentRepository_DocAutho.getText(), test);
		highLightElement(driver, label_AvaialableItems_DocAutho, label_AvaialableItems_DocAutho.getText(), test);
		TimeUtil.shortWait();
		sendKeys(inputField_AvaialableItems_DocAutho,
				"Enter valid ‘Document Repository Title’ in ‘Search’ box present under ‘Available Item(s)’.",
				initDocumentRepoTitle, "should be enter with valid Enter valid ‘Document Repository Title'",
				"valid <b>'Document Repository Title'</b>", "Document Repository Title");

//		sendText(inputField_AvaialableItems_DocAutho, initDocumentRepoTitle, initDocumentRepoTitle);
		click3(dd_selected_AvaialableItems_DocAutho, "selected availeble document repository",
				"selected availeble document repository should be clicked.", "selected availeble document repository",
				"document repository");
		highLightElement(driver, button_Left_rightAll_DocAutho, button_Left_rightAll_DocAutho.getText(), test);
		highLightElement(driver, button_Left_rightSelected_DocAutho, button_Left_rightSelected_DocAutho.getText(),
				test);
		highLightElement(driver, button_Left_leftSelected_DocAutho, button_Left_leftSelected_DocAutho.getText(), test);
		highLightElement(driver, button_Left_leftAll_DocAutho, button_Left_leftAll_DocAutho.getText(), test);
		click3(button_Left_rightSelected_DocAutho, "arrow button for selected document repository",
				"arrow button for selected document repository should be clicked.",
				"arrow button for selected document repository", "arrow button");
		TimeUtil.shortWait();

		highLightElement(driver, label_SelectedItems_DocAutho, label_SelectedItems_DocAutho.getText(), test);
		highLightElement(driver, inutField_SelectedItems_DocAutho, inutField_SelectedItems_DocAutho.getText(), test);
		TimeUtil.shortWait();
		scrollToViewElement(label_UserGroupLists);
		highLightElement(driver, label_UserGroupLists, label_UserGroupLists.getText(), test);
		TimeUtil.shortWait();
		// User Group flow
		scrollToViewElement(label_AvaialableItems_UserGroup);
		highLightElement(driver, label_AvaialableItems_UserGroup, label_AvaialableItems_UserGroup.getText(), test);

		sendKeys(inputField_AvaialableItems_UserGroup,
				"Search with valid ‘User Group Name’ present under ‘Available Item(s)’.",
				testData.get("userGroupAuthorization"),
				"should be enter with valid '‘User Group Name’ present under ‘Available Item(s)’'",
				"valid '‘User Group Name’ present under <b>‘Available Item(s)’</b>", "UserGroup");

		TimeUtil.shortWait();

		click3(dd_Selected_UserGroup, "Select ‘User Group(s)’ from the ‘Available Item(s)’ list",
				"Select ‘User Group(s)’ from the ‘Available Item(s)’ list should be clicked.",
				"Select ‘User Group(s)’ from the ‘Available Item(s)’ list ", "Select ‘User Group(s)");

		highLightElement(driver, button_Left_rightAll_UserGroup, button_Left_rightAll_UserGroup.getText(), test);
		highLightElement(driver, button_Left_rightSelected_UserGroup, button_Left_rightSelected_UserGroup.getText(),
				test);
		highLightElement(driver, button_Left_leftSelected_UserGroup, button_Left_leftSelected_UserGroup.getText(),
				test);
		highLightElement(driver, button_Left_leftAll_UserGroup, button_Left_leftAll_UserGroup.getText(), test);
		click3(button_Left_rightSelected_UserGroup, "arrow button for selected 'User Group'",
				"arrow button for selected 'User Group' should be clicked.", "arrow button for selected 'User Group'",
				"User Group");
		TimeUtil.shortWait();
		scrollToViewElement(loadButton_UserGroup);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click3(loadButton_UserGroup, "‘Load’ button.", "‘Load’ button should be clicked." + "</div>" + "</div>"
				+ "<div><b>*</b>"
				+ " Screen refreshes and ‘Document Repository: <Selected Document Repository>’ and ‘User Group(s) List’ with a tabular structure having column names, ‘Print’ and ‘View’ should be displayed."
				+ "</div>" + "</div>" + "<div><b>*</b>"
				+ " Individual checkboxes should be available for selection for ‘Print’ and ‘View’ under different columns of the selected ‘Document Repository’ along with Submit button.-",
				"‘Load’ button." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " Screen refreshes and ‘Document Repository: <Selected Document Repository>’ and ‘User Group(s) List’ with a tabular structure having column names, ‘Print’ and ‘View’ is displayed."
						+ "</div>" + "</div>" + "<div><b>*</b>"
						+ " Individual checkboxes is available for selection for ‘Print’ and ‘View’ under different columns of the selected ‘Document Repository’ along with Submit button.",
				"Print and view selection");
		TimeUtil.shortWait();
		highLightElement(driver, label_Selected_DocRepository_FromList, label_Selected_DocRepository_FromList.getText(),
				test);
		highLightElement(driver, label_Selected_UserGroup_FromList, label_Selected_UserGroup_FromList.getText(), test);
		scrollToViewElement(value_Selected_UserGroup_FromList);
		highLightElement(driver, value_Selected_UserGroup_FromList, value_Selected_UserGroup_FromList.getText(), test);

		highLightElement(driver, label_Print_atUserGroup, label_Print_atUserGroup.getText(), test);
		click3(radioButton_Print_atUserGroup, "Print radio button", "Print radio button", "Print radio button",
				"Print radio button");

		highLightElement(driver, label_View_atUserGroup, label_View_atUserGroup.getText(), test);
		highLightElement(driver, radioButton_View_atUserGroup, " Chechked radio button 'view' at User Group", test);
		TimeUtil.shortWait();
		click3(submitButton_atSelected_UserGroup, "'Submit’ button.",
				"'Submit’ button should be clicked." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Configuration Set’ should be displayed with ‘Close’ button.",
				"'Submit’ button." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Configuration Set’ is displayed with ‘Close’ button.",
				"'Submit’ button.");
		TimeUtil.shortWait();
		scrollToViewElement(alertMsg_atDcuomentAuthorazation);
		verifyCaptionContains(alertMsg_atDcuomentAuthorazation, testData.get("confirmMsgAlertAuthorization"),
				"'Configuration Set'alert message verified");
		TimeUtil.mediumWait();
		click3(close_alertMsg_atDcuomentAuthorization, "‘Close’ button.",
				"‘Close’ button should be clicked." + "</div>" + "</div>" + "<div><b>*</b>"
						+ " ‘Document Authorization’ screen should be displayed.",
				"‘Close’ button." + "</div>" + "</div>/" + "<div><b>*</b>"
						+ " ‘Document Authorization’ screen is displayed.",
				"‘Close’ button.");
		TimeUtil.mediumWait();

		// Document Authorization Audit Trails Flow---

		switchToDefaultContent(driver);
		TimeUtil.mediumWait();
		click3(docsiqIcon, CommonStrings.DocsIqIcon_DSC.getValue(), CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "DocsIq Icon");
		TimeUtil.shortWait();
		click3(documentManagerMenu, CommonStrings.DocumentManagermenu_DSC.getValue(),
				CommonStrings.DocumentManagermenu_AC.getValue(), CommonStrings.DocumentManagermenu_AR.getValue(),
				"Document manager Menu");
		click3(documentManagerAuditTrails, CommonStrings.DocumentManagerAuditTrails_DSC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrails_AR.getValue(),
				CommonStrings.DocumentManagerAuditTrails_DSC.getValue());
		TimeUtil.shortWait();
		scrollToViewElement(subMenuAuditTrailsDocumentAuthorization);
		click3(subMenuAuditTrailsDocumentAuthorization, "Document Authorization sub menu",
				"Document Authorization sub menu should be clicked.", "Document Authorization sub menu",
				"Document Authorization sub menu");
		switchToBodyFrame(driver);
		TimeUtil.shortWait();
		waitForElementVisibile(lbl_AuditTrailsDocumentStageHeading);
		highLightElement(driver, lbl_AuditTrailsDocumentStageHeading, "lbl_AuditTrailsDocumentStageHeading", test);
		TimeUtil.shortWait();
		click3(btnSearchIcon, CommonStrings.ClientSearchIcon_DSC.getValue(),
				CommonStrings.ClientSearchIcon_AC.getValue(), CommonStrings.ClientSearchIcon_AR.getValue(),
				CommonStrings.ClientSearchIcon_DSC.getValue());
		TimeUtil.shortWait();
		sendTextWithoutHighlight(globalSearch_Area, initDocumentRepoTitle, initDocumentRepoTitle);
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Record at global search", test);
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		highLightElement(driver, lblDocRecordPerPage, lblDocRecordPerPage.getText(), test);
		highLightElement(driver, inputTxtRecordPerPage, "Input Text Record Per Page", test);
		highLightElement(driver, lblDocPageNumBoxtxt, lblDocPageNumBoxtxt.getText(), test);
		highLightElement(driver, inputTxtPageNumBox, "Input Text Page Number", test);
		TimeUtil.shortWait();
		highLightElement(driver, lblSearchBy, lblSearchBy.getText(), test);
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(ddSelect_Top250Records, CommonStrings.Top250Records_DSC.getValue(),
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(), "Top250Records");
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());
		click3(dd_Select_DocumentRepositoryID, "Repository ID option", "Repository ID option should be clicked.",
				"Repository ID option", "Repository ID option");

		sendKeys(txtBoxMainDocType, "search with valid 'Repository ID'", initDcoumentRepoID,
				"should be enter with valid 'Repository ID'", "valid <b>'Repository ID'</b>", "Repository ID");
		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		TimeUtil.shortWait();
		highLightElement(driver, displayedRecord_1, "Displayed Selected Record", test);
		// ---Select By Dropdown advance search button Initiated_Between---------------
		initiatedBetweenAllOptions(searchByNew, searchByInitiatedBetweenDropdown, initiatedBtwnCalenderIcon,
				buttonApply, btnTotal_Records_Count, btnTotalRecordCountMsg, btnCloseTotal_RecordsCount, Ele,
				btnApply_Calendar_Date, btnAdvanceSearch);

		TimeUtil.shortWait();
		click3(searchArea, CommonStrings.searchByDropdown_DSC.getValue(), CommonStrings.searchByDropdown_AC.getValue(),
				CommonStrings.searchByDropdown_AR.getValue(), CommonStrings.searchByDropdown_String.getValue());

		click3(dd_Select_Title, "'Title' option", "'Title' option", "'Title' option should be clicked.",
				"'Title' option");
		sendKeys(txtBoxDescription, "search with valid 'Title'", initDocumentRepoTitle + "%",
				"should be enter with valid 'Title'", "valid <b>'Title'</b>", "Title");

		TimeUtil.shortWait();
		click3(buttonApply, CommonStrings.ApplyButton_DSC.getValue(), CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), CommonStrings.ApplyButton_DSC.getValue());
		click3(btnTotal_Records_Count, CommonStrings.TotalRecordCountButton_DSC.getValue(),
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		click3(btnCloseTotal_RecordsCount, CommonStrings.TotalRecordCountCloseBtn_DSC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AC.getValue(),
				CommonStrings.TotalRecordCountCloseBtn_AR.getValue(),
				CommonStrings.TotalRecordCountButton_DSC.getValue());
		highlightDisplayedElementsInRow();
		TimeUtil.shortWait();
		click3(displayedRecord_1, CommonStrings.SelectedRecord_DSC.getValue(),
				CommonStrings.SelectedRecord_AC.getValue(), CommonStrings.SelectedRecord_AR.getValue(),
				CommonStrings.SelectedRecord_DSC.getValue());
		// Change to ChildFrame.
		driver.switchTo().frame(0);
		TimeUtil.shortWait();
		highLightElement(driver, lblAuditTrailsHeading, "lblAuditTrailsHeading", test);
		highLightElement(driver, lblAuditTrailsSubHeading, "lblAuditTrailsSubHeading", test);
		TimeUtil.shortWait();

		highLightElement(driver, label_AuthorizationLevel_AT, label_AuthorizationLevel_AT.getText(), test);
		verifyExactCaption(value_AuthorizationLevel_AT, testData.get("authorizationLevel"),
				testData.get("authorizationLevel"));

		highLightElement(driver, label_DocumentRepositoryTitle_AT, label_DocumentRepositoryTitle_AT.getText(), test);
		verifyExactCaption(value_DocumentRepositoryTitle_AT, initDocumentRepoTitle, initDocumentRepoTitle);

		highLightElement(driver, label_UserGroupList_AT, label_UserGroupList_AT.getText(), test);
		verifyExactCaption(value_UserGroupList_AT, testData.get("userGroupAuthorization"),
				testData.get("userGroupAuthorization"));

		highLightElement(driver, label_AuthorizedToPrint_AT, label_AuthorizedToPrint_AT.getText(), test);
		verifyExactCaption(value_AuthorizedToPrint_AT, testData.get("authorizedToPrint"),
				testData.get("authorizedToPrint"));

		highLightElement(driver, label_AuthorizedToView_AT, label_AuthorizedToView_AT.getText(), test);
		verifyExactCaption(value_AuthorizedToView_AT, testData.get("authorizedToView"),
				testData.get("authorizedToView"));

		TimeUtil.shortWait();
		scrollToViewElement(lbl_FinalStatus_1);
		highLightElement(driver, lbl_FinalStatus_1, lbl_FinalStatus_1.getText(), test);
		TimeUtil.shortWait();
		highLightElement(driver, lbl_Events_1, lbl_Events_1.getText(), test);

//		auditTrailInitiation(lblInitiated_1, val_Initiator_User_1, val_Initiated_Date_1, lblRemarks_Initiate_1,
//				val_Initiated_Remarks_1);

		// -------------------------------------------------------------------------
//		scrollToViewElement(lblInitiated_1);
		verifyCaptionContains(val_Initiator_User_, ActionEngine.initEsignUserName, "skumar5.5");
//		currentDate = getCurrentDate("dd MMM yyyy");
//						System.out.println(Currentdate);
		verifyCaptionContains(val_Initiated_Date_, currentDate, "currentDate");

//		highLightElement(driver, initiateddate, "initiateddate", test);

//		verifyExactCaption(lblRemarks_Initiate_, Constants.EVENTS_REMARKS_REASON, "Remarks/Reasons");

		highLightElement(driver, val_Initiated_Remarks_, "Remarks_Reasons", test);// remarks

		TimeUtil.shortWait();
		scrollToViewElement(lbl_ValNoOfApprovalRequird1_1);
		verifyCaptionContains(lbl_ValNoOfApprovalRequird1_1, Constants.NoOF_APPROVALS_REQUIREDAS0,
				Constants.NoOF_APPROVALS_REQUIREDAS0);
		TimeUtil.shortWait();
		verifyCaptionContains(lbl_ValNoOfApprovalCompleted0_1, Constants.NoOF_APPROVALS_COMPLETEDAS0,
				Constants.NoOF_APPROVALS_COMPLETEDAS0);

		TimeUtil.shortWait();
		scrollToViewElement(btnClose_AuditTrails);
		highlightElement(driver, btnClose_AuditTrails);
		click3(btnClose_AuditTrails, CommonStrings.CloseButtonAuditTrails_DSC.getValue(),
				CommonStrings.CloseButtonAuditTrails_AC.getValue(), CommonStrings.CloseButtonAuditTrails_AR.getValue(),
				CommonStrings.CloseButtonAuditTrails_DSC.getValue());

	}
}
