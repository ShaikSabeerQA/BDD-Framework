package com.Automation.Pages.ImportRegistration_Approvaland_AuditTrails320V;

import java.io.IOException;
import java.util.HashMap;
import java.util.Properties;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

public class Import_RegistrationInitiation extends ActionEngine {

	// - main Document Code

	public static String initMainDocUniqueCode = "";
	public static String initMainDocUniqueCode2 = "";

	public static String mainDocUniqueCode;
	public static String mainDocUniqueCode2;

	public static String getMainDocUniqueCode() {

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

//        System.out.println("=="+docTitleText);

	}

	public static String getMainDocUniqueCode2() {// Accessor

		return initMainDocUniqueCode2;

	}

	public static void setMainDocUniqueCode2(String mainDocUniqueCode2) {// Mutator

		initMainDocUniqueCode2 = mainDocUniqueCode2;

//        System.out.println("=="+docTitleText);

	}

	Properties prop;
//	String a ;
	JavascriptExecutor js = (JavascriptExecutor) driver;

	public static String Uniquecode = "";

	public static String getUniqueCode() {
		return Uniquecode;
	}

	public static void setUniquecode(String uniquecode) {
		Uniquecode = uniquecode;
	}

	public static String AssociateUniquecode = "";

	public static String getAssociateUniquecode() {
		return AssociateUniquecode;
	}

	public static void setAssociateUniquecode(String associateunicode) {
		AssociateUniquecode = associateunicode;
	}

	@FindBy(xpath = LocatorsRepository.docsiqIcon)

	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.menuDocumentManager)
	WebElement docManagerMenu;

	@FindBy(xpath = LocatorsRepository.DMTransactons)
	WebElement transMenu;

	@FindBy(xpath = "//a[@id='DMS_Document Manager_Transactions_MENU0123']")
	WebElement Importmenu;

	@FindBy(xpath = "//span[text()='Registration Initiation']/parent::div/parent::div")
	WebElement ImporRegistartionInitiationlabel;

	@FindBy(xpath = "//label[text()='Document Category']")
	WebElement DocumentCategorylabel;

	@FindBy(xpath = "//label[text()='Main Document Type']")
	WebElement MainDocumentTypelabel;

	@FindBy(xpath = "//input[@id='DoctypeCategory_0']")
	WebElement MainDocumentTypeRadiobutton;

	@FindBy(xpath = "//label[text()='Associated Document Type']")
	WebElement AssociateDocumentTypelabel;

	@FindBy(xpath = "//input[@id='DoctypeCategory_1']")
	WebElement AssociateDocumentTypeRadiobutton;

	@FindBy(xpath = "(//label[text()='Main Document Type'])[2]")
	WebElement LabelMainDocumentType;

	// label repository/section
	@FindBy(xpath = "//label[text()='Repository / Section']")
	WebElement RepositoryOrSectionLabel;

	// repository/section ADD ITEM BUTTON
	@FindBy(id = "btnModal_Import_MainDocType")
	WebElement AddItemrepositoryOrSectionlabel;

	@FindBy(id = "//span[@id='pageTitle']/child::span[text()='Main Document Type List']")
	WebElement MainDocumentTypeListlabel;

	// Document Repository List
	@FindBy(xpath = "//span[text()='Repository List']/parent::span")
	WebElement DocumentRepositoryList;

	// Search Button repository/section
	@FindBy(id = "Import_MainDocTypebtnClientSearch")
	WebElement Searchrepositorysectionbutton;

	@FindBy(xpath = "//span[@id='Import_MainDocType_RepPopUp_btnClientSearch']")
	WebElement Searchthispageicon;

	@FindBy(xpath = "//span[@id='Import_MainDocType_RepPopUp_btnAdvSearch']")
	WebElement advancedSearchicon;

	@FindBy(xpath = "//span[@id='Import_MainDocType_RepPopUp_CloseBtn']")
	WebElement closeicon;

	@FindBy(id = "Import_MainDocType_RepPopUp_quick-search-div")
	WebElement searchthispagetextbox;

	// advanced search repository/section
	@FindBy(id = "Import_MainDocTypebtnAdvSearch")
	WebElement advancedSearchRepoOrSection;

	// Cross button repository/section
	@FindBy(id = "Import_MainDocType_CloseBtn")
	WebElement CrossRepositoryOrSectionbutton;

	@FindBy(id = "Import_MainDocumentbtnClientSearch")
	WebElement maindocumentserchthispageicon;

	@FindBy(id = "//div[@id='Import_MainDocumentquick-search-div']/div/label/child::input")
//	@FindBy(id = "//div[@id='MainDocListTab_filter']/label/child::input")
	WebElement maindocumentserchthispagetextbox;

	@FindBy(id = "Import_MainDocumentbtnAdvSearch")
	WebElement maindocumentAdvancedsearchicon;

	@FindBy(id = "Import_MainDocument_CloseBtn")
	WebElement maindocumentCloseicon;

	@FindBy(xpath = "(//label[text()='Search By'])[2]")
	WebElement searchbylabel;

	@FindBy(xpath = "(//label[text()='Search By'])")
	WebElement searchbylabel1;

	@FindBy(id = "select2-Import_MainDocType_selectDdl-container")
	WebElement searchbydropdown;

	@FindBy(id = "select2-Import_MainDocument_selectDdl-container")
	WebElement searchbydropdown1;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement searchtextbox;

	@FindBy(xpath = "//div[@id='MainDocTypeListTab_filter']/child::label/child::input")
	WebElement searchtextboxdata;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement documentuniquecodelabel1;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement documenttitlelabel1;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul")
	WebElement documentselect;

	@FindBy(xpath = "//li[text()='Main Document Type']")
	WebElement selectmaindocumenttype;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='Document Repository ID']")
	WebElement documentRepositoryID;

	@FindBy(xpath = "//span[@class='select2-results']/ul/child::li[text()='Title']")
	WebElement title;

	@FindBy(xpath = "//li[text()='Description']")
	WebElement selectdescription1;

	@FindBy(xpath = "(//label[text()='Find'])[2]")
	WebElement findlabel;

	@FindBy(xpath = "(//label[text()='Find'])[3]")
	WebElement findlabel2;

	@FindBy(xpath = "//label[text()='Find']")
	WebElement findlabel3;

	@FindBy(id = "Import_MainDocument_FindTxt")
	WebElement findtextbox3;

	@FindBy(xpath = "//label[text()='Records Limit']")
	WebElement recordslimitlabel3;

	@FindBy(id = "Import_MainDocument_RecordLimit")
	WebElement recordslimitvalue3;

	@FindBy(id = "Import_MainDocType_RepPopUp_FindTxt")
	WebElement findtextbox2;

	@FindBy(xpath = "(//label[text()='Records Limit'])[3]")
	WebElement recordslimitlabel2;

	@FindBy(id = "Import_MainDocType_RepPopUp_RecordLimit")
	WebElement recordslimitvalue2;

	@FindBy(id = "Import_MainDocType_RepPopUp_DisplayBtn")
	WebElement repositoryapplybutton;

	@FindBy(id = "Import_MainDocType_FindTxt")
	WebElement findtextbox;

	@FindBy(xpath = "//input[@id='Import_MainDocType_RepPopUp_FindTxt']/parent::div/child::label")
	WebElement repofindlabel;

	@FindBy(xpath = "//input[@id='Import_MainDocType_RepPopUp_FindTxt']")
	WebElement repofindtextbox;

	@FindBy(xpath = "(//label[text()='Records Limit'])[2]")
	WebElement recordslimitlabel;

	@FindBy(id = "Import_MainDocType_RecordLimit")
	WebElement recordslimittextbox;

	@FindBy(id = "Import_MainDocType_DisplayBtn")
	WebElement maindocumentttypeapplybutton;

	@FindBy(id = "Import_MainDocType_RepPopUp_DisplayBtn")
	WebElement labelapplybutton;

	@FindBy(xpath = "//input[@id='Import_MainDocType_RepPopUp_RecordLimit']")
	WebElement limitrecordtextbox;

	@FindBy(xpath = "//input[@id='Import_MainDocType_RepPopUp_RecordLimit']/parent::div/child::label")
	WebElement recordslimitfield;

	@FindBy(id = "Import_MainDocument_DisplayBtn")
	WebElement maindocumentttypeapplybutton1;

	@FindBy(xpath = "(//th[@class='sorting'])[1]")
	WebElement documentTypelabel;

	@FindBy(xpath = "(//th[@class='sorting'])[2]")
	WebElement documenttypedescriptionlabel;

	@FindBy(xpath = "//tbody/tr[@class='odd']/td/child::a")
	WebElement documenttypevalue;

	// Search by in repository/section
	@FindBy(xpath = "//div[@id='PreparationRequest_Repository_filterpanel']//label[text()='Search By']")
	WebElement searchbyRepositoryOrSection;

	// Search by drop down in repository/section
	@FindBy(id = "select2-Import_MainDocType_RepPopUp_selectDdl-container")
	WebElement dDSearchbyRepositoryOrSection;

	// textBox For Title Search repository/section
	@FindBy(className = "select2-search__field")
	WebElement textTItlerepositorysection;

	// Document Repository ID repository/section
	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/following-sibling::span/child::ul/li")
	WebElement ddDocRepoID1;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement dropdowntextbox;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/following-sibling::span/child::ul/li[2]")
	WebElement dDTitleRepoOrSec;

	// FIND label in repository/section
	@FindBy(xpath = "//input[@id='PreparationRequest_Repository_FindTxt']/../label")
	WebElement labelPrepReq_Repo_find;

	// find by text box
	@FindBy(id = "PreparationRequest_Repository_FindTxt")
	WebElement textBoxfind;

	// record limit in repository/section
	@FindBy(xpath = "//input[@id='PreparationRequest_Repository_RecordLimit']/preceding-sibling::label")
	WebElement labelRecordLimitRepositoryOrSection;

	// record limit text box in repository/section
	@FindBy(id = "PreparationRequest_Repository_RecordLimit")
	WebElement textRecordLimit;

	// apply button
	@FindBy(id = "PreparationRequest_Repository_DisplayBtn")
	WebElement buttonApplyRepoOrSec;

	// label document repository id
	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[1]")
	WebElement labelDocumentRepositoryId;

	// label title repository/section
	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/th[2]")
	WebElement labelTitle;

	// repository name repository/section
	@FindBy(xpath = "//div[@id='PreparationRequest_Repository_filterpanel']/following-sibling::div/descendant::tbody/tr/td")
	WebElement labelrepositoryName;

	@FindBy(xpath = "//th[text()='Document Repository ID']")
	WebElement documentrepostoryid;

	@FindBy(xpath = "//th[text()='Title']")
	WebElement repositorytitle;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td/a")
	WebElement selectrepository;

	// Section list repository/section
	@FindBy(xpath = "//span[text()='Section List']")
	WebElement labelSectionList;

	// section list cross button
	@FindBy(id = "Import_MainDocType_SecPopUp_CloseBtn")
	WebElement buttonCrossSecList;

	// section id label repository/section
	@FindBy(xpath = "//table/thead/tr/th[text()='Section ID']")
	WebElement labelSectionID;

	// section title repository/section
	@FindBy(xpath = "//table/thead/tr/th[text()='Section Title']")
	WebElement labelSectionTitle;

	@FindBy(xpath = "(//input[@name='recordSelection'])[1]/parent::td")
	WebElement sectionidvalue;

	@FindBy(xpath = "(//input[@name='recordSelection'])[1]/parent::td/following-sibling::td")
	WebElement sectiontitleval;

	@FindBy(xpath = "(//input[@name='recordSelection'])[2]/parent::td")
	WebElement sectionidvalue2;

	@FindBy(xpath = "(//input[@name='recordSelection'])[2]/parent::td/following-sibling::td")
	WebElement sectiontitleval2;

	// radio button repository/section
	@FindBy(xpath = "(//input[@name='recordSelection'])[1]")
	WebElement radioRepoOrSec;

	// cancel button in section list-->repository/section
	@FindBy(id = "Import_MainDocType_SecPopUp_cancelBtn")
	WebElement buttonCancel;

	// add button in section list-->repository/section
	@FindBy(id = "Import_MainDocType_SecPopUp_selectBtn")
	WebElement buttonAddSectionList;

	@FindBy(xpath = "//label[text()='Unique Code Definition']")
	WebElement uniquecodedefinationlabel;

	// New Radio Button
	@FindBy(id = "userdefined")
	WebElement uniquecodedefinationlabelvalue;

	// revision radio button
	@FindBy(xpath = "//label[text()='Document Unique Code']")
	WebElement documentuniquecodelabel;

	@FindBy(id = "Import_MassUploadCode")
	WebElement documentuniquecodevalue;

	@FindBy(xpath = "//label[text()='Document Title']")
	WebElement documenttitlelabel;

	@FindBy(xpath = "//input[@class='form-control caliber-textarea']")
	WebElement documenttitlevalue;

	@FindBy(xpath = "//label[text()='Previous Document Number']")
	WebElement previousdocumentnumberlabel;

	@FindBy(xpath = "(//input[@class='form-control caliber-textbox'])[1]")
	WebElement previousdocumentnumbervalue;

	@FindBy(xpath = "//label[text()='Document Version Type']")
	WebElement documentversiontypelabel;

	@FindBy(xpath = "//label[text()='Document Version Type']/following-sibling::div/label")
	WebElement documentversiontypevalue;

	@FindBy(xpath = "//label[text()='Existing Document']")
	WebElement lblExternalDoc;

	// Choose file (file attach any(Upload files))
	@FindBy(xpath = "//label[text()='Choose File']")
	WebElement choosefileUpldFile;

	// label source document main
	@FindBy(xpath = "//label[text()='Source Document (Only Word Doc.)']")
	WebElement sourceDocumentMain;

	// Choose file (file attach any(Upload files))
	@FindBy(xpath = "(//label[text()='Choose File'])[2]")
	WebElement choosefileUpldFile2;

	@FindBy(xpath = "//label[text()='Import WorkFlow']")
	WebElement imortworkflowlabel;

	@FindBy(id = "WorkFlowDetBtn")
	WebElement imortworkflowvalue;

	@FindBy(xpath = "//span[text()='Workflow Details']/parent::span")
	WebElement workflowdetailslabel;

	@FindBy(xpath = "//span[@id='WorkFlowDetCloseBtn']/parent::div")
	WebElement closebutton;

	@FindBy(xpath = "//tbody/tr/td[text()='No. of Reviews']")
	WebElement noofreviewslabel;

	@FindBy(xpath = "//tbody/tr/td[text()='No. of Reviews']/following-sibling::td")
	WebElement noofreviewsvalue;

	@FindBy(xpath = "//tbody/tr[2]/td[text()='No. of Approvals']")
	WebElement noofapprovalslabel;

	@FindBy(xpath = "//tbody/tr[2]/td[text()='No. of Approvals']/following-sibling::td")
	WebElement noofapprovalsvalue;

	@FindBy(xpath = "//label[contains(text(),'Approvers Group List')]/parent::td")
	WebElement approversgrouplist;

	@FindBy(xpath = "//label[text()='User Group Code']/parent::td")
	WebElement usergroupcodelabel;

	@FindBy(xpath = "//table[@class='table dataTable']/thead/tr/th[text()='User Name']/parent::tr")
	WebElement usernamerolelabel;

	@FindBy(xpath = "(//table[@class='table dataTable'])[2]/child::thead/following-sibling::tbody/child::tr")
	WebElement usernamerolevalue1;

	@FindBy(xpath = "(//table[@class='table dataTable'])[2]/child::thead/following-sibling::tbody/child::tr[2]")
	WebElement usernamerolevalue2;

	@FindBy(id = "WorkFlowDetcancelBtn")
	WebElement buttonclose;

	@FindBy(xpath = "//label[text()='Import Format']")
	WebElement importformat;

	@FindBy(xpath = "//label[text()='Import Format']/following-sibling::div/child::a")
	WebElement importformatvalue;

	@FindBy(id = "FormatPreviewCloseBtn")
	WebElement importformatclosebutton;

	@FindBy(xpath = "//label[text()='Version Number']")
	WebElement versionnumberlabel;

	@FindBy(xpath = "//label[text()='Version Number']/following-sibling::div/child::input")
	WebElement versionnumbervalue;

	// label effective form
	@FindBy(xpath = "//label[@for='Import_EffectiveDate']")
	WebElement effectivefromlabel;

	// text box effective frome
	@FindBy(id = "Import_EffectiveDate_display")
	WebElement effectivefromtextbox;

	@FindBy(xpath = "//label[@for='Import_ReviewRequired']")
	WebElement labelReviewRequired;

	@FindBy(xpath = "//input[@id='RevReqRBL_0']/following-sibling::label")
	WebElement reviewRequiredYESlabel;

	@FindBy(xpath = "//input[@id='RevReqRBL_1']/following-sibling::label")
	WebElement reviewRequiredNOlabel;

	// review required radio button yes
	@FindBy(id = "RevReqRBL_0")
	WebElement radio_Yes_ReviewRequiredPublish;

	// review required radio button No
	@FindBy(id = "RevReqRBL_1")
	WebElement radio_No_ReviewRequiredPublish;

	// label review before
	@FindBy(xpath = "//label[@for='Import_ReviewDate']")
	WebElement labelReviewbefore;

	// review befor textBox
	@FindBy(id = "Import_ReviewDate_display")
	WebElement textBoxReviewBfrPublish;

	// calender icon review befor
	@FindBy(id = "Import_ReviewDate_btn")
	WebElement iconCalReviewbeforePublish;

	// calender icon at effective from
	@FindBy(id = "Import_EffectiveDate_btn")
	WebElement effectiveformcalendericon;

	@FindBy(xpath = "//div[@class='daterangepicker ltr auto-apply show-ranges single openscenter show-calendar']")
	WebElement datePickerId;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/child::div/child::ul/child::li[text()='TODAY'])[1]")
	WebElement todaybutton;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/child::div/child::ul/child::li[text()='YESTERDAY'])[1]")
	WebElement yesterdaybutton;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li[text()='Today'])[2]")
	WebElement todaybutton2;

	@FindBy(xpath = "(//div[@class='ranges'])[2]/ul/li[text()='Yesterday']")
	WebElement yesterdaybutton2;

	@FindBy(xpath = "(//td[@data-title='r3c1'])[3]")
	WebElement nextDayDate;

	@FindBy(xpath = "(//td[@data-title='r3c2'])[3]")
	WebElement dateBeyondSRBfr;

	@FindBy(xpath = "(//th[@class='next available'])[3]")
	WebElement nextMonth;

	@FindBy(xpath = "(//div[@class='ranges'])[2]/child::ul/child::li[2]")
	WebElement reviewyesterdaybutton2;

	@FindBy(xpath = "(//div[@class='ranges'])[2]/child::ul/child::li")
	WebElement reviewtoday;

	@FindBy(xpath = "//label[@for='Import_RevisionChangeDetailss']")
	WebElement revisionchnagedetailslabel;

	@FindBy(xpath = "//label[@for='Import_RevisionChangeDetailss']/following-sibling::div/child::textarea")
	WebElement revisionchnagedetailsvalue;

	@FindBy(xpath = "//label[@for='Import_ChangeControlNumber']")
	WebElement changecontrolnumberlabel;

	@FindBy(xpath = "//label[@for='Import_ChangeControlNumber']/following-sibling::div/child::input")
	WebElement changecontrolnumbervalue;

	@FindBy(xpath = "//button[@id='RefreshBtn']/following-sibling::button")
	WebElement submitbutton;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "txtESignPassword")
	WebElement Esign;

	@FindBy(id = "cfnMsg_Message")
	WebElement lblconfirmation;

	@FindBy(xpath = LocatorsRepository.Confirmationtext)
	WebElement Confirmationtext;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpRevision;

	// Annexure..............................................................................................

	@FindBy(xpath = "//label[@for='Import_MainDocumentBaseId']")
	WebElement maindocumentlabel;

	@FindBy(id = "btnModal_Import_MainDocument")
	WebElement maindocumentaddbutton;

	@FindBy(xpath = "//span[text()='Main Document(s) List']/parent::span")
	WebElement maindocumentslistlabel;

	@FindBy(xpath = "//tbody/tr[@class='odd']")
	WebElement documentuniquecodeandtitlevalue;

	@FindBy(xpath = "//tbody/tr[@class='odd']/child::td/child::input")
	WebElement documentuniquecoderadiobutton;

	@FindBy(id = "Import_MainDocument_cancelBtn")
	WebElement buttoncancel;

	@FindBy(id = "Import_MainDocument_selectBtn")
	WebElement buttonadd;

	@FindBy(xpath = "//label[@for='Import_AssDocTypeBaseId']")
	WebElement associatedocumenttype;

	@FindBy(id = "btnModal_Import_AssDocType")
	WebElement associatedocumenttypeaddbutton;

	@FindBy(xpath = "//span[text()='Associated Document Type List ']/parent::span")
	WebElement associatedocumenttypelistlabel;

	@FindBy(id = "Import_AssDocTypebtnClientSearch")
	WebElement associatedocumenttypesearchthispage;

	@FindBy(xpath = "//div[@id='MainDocTypeListTab_filter']/label/child::input")
	WebElement associatedocumenttypesearchthispagetextbox;

	@FindBy(id = "Import_AssDocTypebtnAdvSearch")
	WebElement associatedocumenttypeAdvancedsearchicon;

	@FindBy(id = "Import_AssDocType_CloseBtn")
	WebElement associatedocumenttypecloseicon;
	@FindBy(xpath = "//select[@id='Import_AssDocType_selectDdl']/parent::div/child::label")
	WebElement labelsearchby;

	@FindBy(id = "select2-Import_AssDocType_selectDdl-container")
	WebElement dropdownsearchby;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement dropdowntextboxsearchby;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li")
	WebElement labelassociatedocumenttype;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement labeldescription;

	@FindBy(xpath = "(//label[text()='Find'])[4]")
	WebElement labelfind5;

	@FindBy(id = "Import_AssDocType_FindTxt")
	WebElement findtextbox5;

	@FindBy(xpath = "//input[@id='Import_AssDocType_RecordLimit']/parent::div/child::label")
	WebElement labelrecordlimit5;

	@FindBy(xpath = "//input[@id='Import_AssDocType_RecordLimit']")
	WebElement valuerecordlimit5;

	@FindBy(id = "Import_AssDocType_DisplayBtn")
	WebElement applybutton;

	@FindBy(xpath = "//table[@id='MainDocTypeListTab']/thead/tr/child::th")
	WebElement labelassociatedocumenttype2;

	@FindBy(xpath = "//table[@id='MainDocTypeListTab']/thead/tr/child::th[2]")
	WebElement labelassociatedescription;

	@FindBy(xpath = "//table[@id='MainDocTypeListTab']/tbody/child::tr/child::td/child::a")
	WebElement valueassociatedocumenttype2;

	@FindBy(id = "select2-Import_AssDocType_RepPopUp_selectDdl-container")
	WebElement repositorylistsearchbydropdown;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement repositorylistsearchbytextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li")
	WebElement documentrepositoryidvalue;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement documentrepositorytitle;

	@FindBy(id = "Import_AssDocType_RepPopUp_FindTxt")
	WebElement findtextboxvalue;

	@FindBy(xpath = "//input[@id='Import_AssDocType_RepPopUp_RecordLimit']/parent::div/label")
	WebElement assrecordlimitlabel;

	@FindBy(xpath = "//input[@id='Import_AssDocType_RepPopUp_RecordLimit']")
	WebElement assrecordlimittextbox;

	@FindBy(id = "Import_AssDocType_RepPopUp_DisplayBtn")
	WebElement buttonapply;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th")
	WebElement docrepolabel;

	@FindBy(xpath = "//table[@id='ListTab']/thead/tr/child::th[2]")
	WebElement titlelabel;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/child::tr/child::td/child::a")
	WebElement repositoryvalue;

	@FindBy(xpath = "//table[@class='table dataTable no-footer']/thead/following-sibling::tbody/child::tr/child::td")
	WebElement documentrepositoryidvalue1;

	@FindBy(xpath = "(//span[text()='Section List'])[2]")
	WebElement sectionlabel;

	@FindBy(xpath = "//table[@class='table dataTable']/child::thead")
	WebElement sectionidandtitlelabel;

	@FindBy(xpath = "//table[@class='table dataTable']/thead/following-sibling::tbody/child::tr/child::td")
	WebElement valuesectionid;

	@FindBy(xpath = "(//table[@class='table dataTable']/thead/following-sibling::tbody/child::tr/child::td/child::input)[1]")
	WebElement sectionidradiobutton;

	@FindBy(id = "Import_AssDocType_SecPopUp_cancelBtn")
	WebElement sectioncancelbutton;

	@FindBy(id = "Import_AssDocType_SecPopUp_selectBtn")
	WebElement sectionaddbutton;

	// ............UploadDoc webelements//.............................
	@FindBy(xpath = "//input[@id='Import_ExternalFile']")
	WebElement externaldoc_Upload;

	@FindBy(xpath = "//input[@id='Import_SourceFile']")
	WebElement sourcefile_Upload;

	public void RegistrationImport(HashMap<String, String> testData) throws IOException {

		int s = 0;
		int a = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(2);
			s = TextUtils.randomNumber(3);
			a = TextUtils.randomNumber(3);
		}
		setUniquecode(Uniquecode = testData.get("documentuniquecode") + s);
//		setUniquecode(Uniquecode = documenttitle + s);
		setAssociateUniquecode(AssociateUniquecode = testData.get("assdocumentucode") + a);
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		highLightEle(driver, Importmenu, "Import Menu", test);
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, ImporRegistartionInitiationlabel, "Impor Registartion Initiation Label", test);
		highLightEle(driver, DocumentCategorylabel, "Document Category Label", test);
		highLightEle(driver, MainDocumentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, MainDocumentTypeRadiobutton, "Main Document Type Radiobutton", test);
		highLightEle(driver, AssociateDocumentTypelabel, "Associate DocumentType Label", test);
		highLightEle(driver, AssociateDocumentTypeRadiobutton, "Associate Document Type Radiobutton", test);
		highLightEle(driver, LabelMainDocumentType, "Label Main Document Type", test);
		TimeUtil.shortWait();
		// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------
		highLightEle(driver, AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.", test);
		click2(AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.",
				"<div><b>*</b> Main Document Type Add Item button should be clicked.</div><div><b>*</b> Main Document Type List window should be displayed.</div>",
				"Main Document Type Add Item button.</div><div><b>*</b> Main Document Type List window is displayed.</div>",
				"Main Document Type Add Item button");
//		highLightEle(driver, MainDocumentTypeListlabel, "Main DocumentType List label", test);
		highLightEle(driver, Searchrepositorysectionbutton, "Client serach button", test);
		if (searchtextboxdata.isDisplayed()) {
			sendKeys(searchtextboxdata, "Enter valid Main Document Type into ‘Search this Page’ search textbox.",
					testData.get("maindocumenttype"),
					"<div><b>*</b> Main Document Type should be entered and dispalyed into ‘Search this Page’ search textbox .</div>",
					"Main Document Type.</div>", "Search this page textbox");
		}

//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
		else {

			click2(Searchrepositorysectionbutton, "Click on 'Search this Page' icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search this page icon");

			sendKeys(searchtextboxdata, "Enter valid Main Document Type into ‘Search this Page’ search textbox.",
					testData.get("maindocumenttype"),
					"<div><b>*</b> Main Document Type should be entered and dispalyed into ‘Search this Page’ search textbox .</div>",
					"Main Document Type.</div>", "Search this page textbox");
		}
		TimeUtil.shortertWait();

		highLightEle(driver, advancedSearchRepoOrSection, "button TotalRecord", test);
		click2(advancedSearchRepoOrSection, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchRepoOrSection, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, CrossRepositoryOrSectionbutton, "Cross RepositorySection button", test);
		highLightEle(driver, searchbylabel, "Search By Label", test);
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, selectmaindocumenttype, "Main Document Type Label", test);
		highLightEle(driver, selectdescription1, "Description Label", test);
//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
//		sendText(searchtextbox, mainDocumentType, mainDocumentType);
		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		highLightEle(driver, findlabel, "Find Label", test);
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, selectdescription1, "Description Label", test);
		click2(selectdescription1, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Description into Find textbox.", testData.get("description"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");

//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, selectmaindocumenttype, "Main Document Type Label", test);
//		highLightEle(driver, selectdescription1, "Description Label", test);

//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
//		sendText(searchtextbox, mainDocumentType, mainDocumentType);

		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		highLightEle(driver, findlabel, "Find Label", test);
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		highLightEle(driver, documentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, documenttypedescriptionlabel, "Description Label", test);
		highLightEle(driver, documenttypevalue, documenttypevalue.getText(), test);
		click2(documenttypevalue, "Click on Main Document Type hyperlink.",
				"<div><b>*</b> Main Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Main Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Main Document Type value");
		highLightEle(driver, DocumentRepositoryList, "Document Repository List Label", test);
		TimeUtil.shortWait();
		highLightEle(driver, Searchthispageicon, "Client serach button", test);
//		click2(Searchthispageicon, "Click on 'Search this Page' icon.",
//				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//				"Search this page icon");
		TimeUtil.shortWait();
//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
//		sendKeys(searchthispagetextbox, "Enter valid Document Repository ID into ‘Search this Page’ textbox.",
//				findRepositorySection, "<div><b>*</b> Document Repository ID should be entered.</div>",
//				"Document Repository ID.</div>", "Search this page textbox");
		highLightEle(driver, advancedSearchicon, "button TotalRecord", test);
		click2(advancedSearchicon, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchicon, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
		highLightEle(driver, closeicon, "Cross RepositorySection button", test);

		highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By Dropdown", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentRepositoryID, "Document Repository ID Dropdown", test);
		highLightEle(driver, title, "Title label", test);
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, recordslimitfield, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, title, "Title label", test);
		click2(title, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		highLightEle(driver, recordslimitfield, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By Dropdown", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentRepositoryID, "Document Repository ID Dropdown", test);
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.",
				"Valid Document Repository ID", "Find textbox");
		highLightEle(driver, limitrecordtextbox, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, documentrepostoryid, "Document Repository Name", test);
		highLightEle(driver, repositorytitle, "Search By RepositorySection Dropdown", test);
		highLightEle(driver, selectrepository, selectrepository.getText(), test);
		click2(selectrepository, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		highLightEle(driver, labelSectionList, "Select List Label", test);
		highLightEle(driver, buttonCrossSecList, "Cross button at Section List", test);
		highLightEle(driver, labelSectionID, " Section ID Label", test);
		highLightEle(driver, labelSectionTitle, " Section Title Label", test);
		highLightEle(driver, sectionidvalue, sectionidvalue.getText(), test);
		highLightEle(driver, sectiontitleval, sectiontitleval.getText(), test);
		highLightEle(driver, sectionidvalue2, sectionidvalue2.getText(), test);
		highLightEle(driver, sectiontitleval2, sectiontitleval2.getText(), test);
		highLightEle(driver, sectionidvalue, sectionidvalue.getText(), test);
		highLightEle(driver, radioRepoOrSec, "Radio button", test);
		click2(radioRepoOrSec, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button should be enabled.</div>", "Section ID radio button");
		highLightEle(driver, buttonCancel, " Cancel button", test);
		highLightEle(driver, buttonAddSectionList, "Add button in Section List", test);
		click2(buttonAddSectionList, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, uniquecodedefinationlabel, "Unique code Defination Label", test);
		highLightEle(driver, uniquecodedefinationlabelvalue, uniquecodedefinationlabelvalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Unique Code Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.", Uniquecode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, "Document Title textbox", test);
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("documenttitle"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue, "Previous Document Number Textbox", test);
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.", Uniquecode,
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView();", documentversiontypevalue);
		highLightEle(driver, documentversiontypelabel, "Document Type Version Label", test);
		highLightEle(driver, documentversiontypevalue, documentversiontypevalue.getText(), test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		highLightEle(driver, choosefileUpldFile, "Choose File Label", test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		highLightEle(driver, sourceDocumentMain, "Source Document", test);
		highLightEle(driver, choosefileUpldFile2, "Choose Source Document Label", test);
		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();

		highLightEle(driver, imortworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, imortworkflowvalue, imortworkflowvalue.getText(), test);

		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		highLightEle(driver, workflowdetailslabel, "WorkFlow Details Label", test);
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, noofreviewslabel, "No Of Reviews Label", test);
		highLightEle(driver, noofreviewsvalue, noofreviewsvalue.getText(), test);
		highLightEle(driver, noofapprovalslabel, "No Of Approvals Label", test);
		highLightEle(driver, noofapprovalsvalue, noofapprovalsvalue.getText(), test);
		highLightEle(driver, approversgrouplist, "Approvers Group List", test);
		highLightEle(driver, usergroupcodelabel, "User Group Code Label", test);
		highLightEle(driver, usernamerolelabel, "User Name & Role Label", test);
		highLightEle(driver, usernamerolevalue1, usernamerolevalue1.getText(), test);
		highLightEle(driver, usernamerolevalue2, usernamerolevalue2.getText(), test);
		highLightEle(driver, buttonclose, "Close button Label", test);
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		highLightEle(driver, importformat, "Import Format Label", test);
		highLightEle(driver, importformatvalue, importformatvalue.getText(), test);
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		highLightEle(driver, importformatclosebutton, "Import Format Close button", test);
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		highLightEle(driver, versionnumberlabel, "Version number Label", test);
		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);
		highLightEle(driver, effectivefromlabel, "labeleffectiveFromPublish", test);
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		TimeUtil.shortWait();

		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, yesterdaybutton, "btnYesterday", test);
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, todaybutton, "btnToday", test);
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, labelReviewRequired, "label ReviewRequired", test);
		highLightEle(driver, reviewRequiredYESlabel, "label ReviewRequiredYes", test);
		highLightEle(driver, reviewRequiredNOlabel, "label ReviewRequiredNO", test);
		scrollToViewElement(iconCalReviewbeforePublish);
		highLightEle(driver, radio_Yes_ReviewRequiredPublish, "radio_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, radio_No_ReviewRequiredPublish, "radio_No_ReviewRequiredPublish", test);
		highLightEle(driver, labelReviewbefore, "labelReviewbefore", test);
		highLightEle(driver, textBoxReviewBfrPublish, "textBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		highLightEle(driver, reviewyesterdaybutton2, "btnYesterday", test);
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextMonth, "Click on NextMonth arrow button.",
				"<div><b>*</b> NextMonth arrow button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth arrow button.</div><div>* NextMonth date is selected.", "NextMonth arrow button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		highLightEle(driver, revisionchnagedetailslabel, "Revision Change Details Label", test);
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		highLightEle(driver, changecontrolnumberlabel, "Revision Change Details Label", test);
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();

		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		// .....................................................................................................................
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");
		switchToDefaultContent(driver);

//............................................// Annexure //..........................................................................................................................

		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		highLightEle(driver, Importmenu, "Import Menu", test);
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, ImporRegistartionInitiationlabel, "Impor Registartion Initiation Label", test);
		highLightEle(driver, DocumentCategorylabel, "Document Category Label", test);
		highLightEle(driver, MainDocumentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, MainDocumentTypeRadiobutton, "Main Document Type Radiobutton", test);
		highLightEle(driver, AssociateDocumentTypelabel, "Associate DocumentType Label", test);
		if (AssociateDocumentTypeRadiobutton.isDisplayed()) {
			click2(AssociateDocumentTypeRadiobutton, "Click on Associate Document radio button.",
					"<div><b>*</b> Associate Document radio button should be clicked.</div><div><b>*</b> Main Document field and Add Iteam button should be displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button should be displayed.</div>",
					"Associate Document radio button.</div><div><b>*</b> Main Document field and Add Iteam button is displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button is displayed.</div>",
					"Associate Document radio button");
		} else {
			click2(AssociateDocumentTypelabel, "Click on Associate Document radio button.",
					"<div><b>*</b> Associate Document radio button should be clicked.</div><div><b>*</b> Main Document field and Add Iteam button should be displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button should be displayed.</div>",
					"Associate Document radio button.</div><div><b>*</b> Main Document field and Add Iteam button is displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button is displayed.</div>",
					"Associate Document radio button");

		}
		highLightEle(driver, maindocumentlabel, "Main Document Label", test);
		highLightEle(driver, maindocumentaddbutton, "Main Document Add button", test);
		click2(maindocumentaddbutton, "Click on Main Document Add button.",
				"<div><b>*</b> Main Document Add button should be clicked.</div><div><b>*</b> Main Document(s) List window should be displayed.</div>",
				"Main Document Add button.</div>Main Document(s) List window is displayed.</div>",
				"Main Document Add button");
		highLightEle(driver, maindocumentslistlabel, maindocumentslistlabel.getText(), test);
		highLightEle(driver, maindocumentserchthispageicon, "Search this page icon", test);
		highLightEle(driver, maindocumentAdvancedsearchicon, "button TotalRecord", test);
		click2(maindocumentAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(maindocumentAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, maindocumentCloseicon, "Cross RepositorySection button", test);
		highLightEle(driver, searchbylabel1, "Search By Label", test);
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentuniquecodelabel1, "Document Unique Code Label", test);
		highLightEle(driver, documenttitlelabel1, "Document Title label", test);
		click2(documentuniquecodelabel1, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documenttitlelabel1, "Document Title label", test);
		click2(documenttitlelabel1, "Click on Documnt Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div>", "Document Title Option.</div>",
				"Document Title option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Title into the Find textbox.", testData.get("documenttitle"),
				"Document Title should be entered and displayed in a textbox.", "Document Title.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentuniquecodelabel1, "Document Unique Code Label", test);
		click2(documentuniquecodelabel1, "Click on Documnt Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, documentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, documenttypedescriptionlabel, "Description Label", test);
		highLightEle(driver, documentuniquecodeandtitlevalue, documentuniquecodeandtitlevalue.getText(), test);
		highLightEle(driver, documentuniquecoderadiobutton, "Document Uniquecode Radio button", test);
		click2(documentuniquecoderadiobutton, "Click on Document Unique Code value radio button.",
				"<div><b>*</b> Document Unique Code value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Document Unique Code value radio button.</div><div><b>*</b> Add button is enabled.</div>",
				" Document Unique Code value radio button");
		highLightEle(driver, buttoncancel, "Cancel button", test);
		highLightEle(driver, buttonadd, "Add button", test);
		click2(buttonadd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Main Documents List window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Main Documents List window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, associatedocumenttype, "Associate Document Type Label", test);
		highLightEle(driver, associatedocumenttypeaddbutton, "Add button", test);
		click2(associatedocumenttypeaddbutton, "Click on Associate Document Type Add Item button.",
				"<div><b>*</b> Associate Document Type Add Item button should be clicked.</div><div><b>*</b> Associate Document Type List window should be displayed.</div>",
				"Associate Document Type Add Item button.</div><div><b>*</b> Associate Document Type List window is displayed.</div>",
				"Associate Document Type Add Item button");
		highLightEle(driver, associatedocumenttypelistlabel, "Asspciate Document Type List", test);
		highLightEle(driver, associatedocumenttypesearchthispage, "Searchthispage", test);

		if (associatedocumenttypesearchthispagetextbox.isDisplayed()) {

//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
			sendKeys(associatedocumenttypesearchthispagetextbox,
					"Enter valid Associate Document Type into the ‘Search this Page’ search textbox.",
					testData.get("Annexure"),
					"<div><b>*</b> Associate Document Type should be entered and dsiplayed in a ‘Search this Page’ search textbox.</div>",
					"Associate Document Type.</div>", "Search this page textbox");

		} else {

			click2(associatedocumenttypesearchthispage, "Click on 'Search this Page' icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search this page icon");
			TimeUtil.shortWait();
			sendKeys(associatedocumenttypesearchthispagetextbox,
					"Enter valid Associate Document Type into the ‘Search this Page’ search textbox.",
					testData.get("Annexure"),
					"<div><b>*</b> Associate Document Type should be entered and dsiplayed in a ‘Search this Page’ search textbox.</div>",
					"Associate Document Type.</div>", "Search this page textbox");
		}

		highLightEle(driver, associatedocumenttypeAdvancedsearchicon, "button TotalRecord", test);
		click2(associatedocumenttypeAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(associatedocumenttypeAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, associatedocumenttypecloseicon, "Cross RepositorySection button", test);
		highLightEle(driver, labelsearchby, "Search By Label", test);
		highLightEle(driver, dropdownsearchby, "Search By Dropdown", test);
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdowntextboxsearchby, "Search By Textbox", test);
		highLightEle(driver, labelassociatedocumenttype, "Associate Document Type Label", test);
		highLightEle(driver, labeldescription, "Description Label", test);
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", testData.get("Annexure"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, labeldescription, "Description Label", test);
		click2(labeldescription, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Description into Find textbox.", testData.get("Annexure"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, dropdownsearchby, "Search By Dropdown", test);
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, labelassociatedocumenttype, "Associate Document Type Label", test);
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", testData.get("Annexure"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, labelassociatedocumenttype2, "Associate Document Type Label", test);
		highLightEle(driver, labelassociatedescription, "Description Label", test);
		highLightEle(driver, valueassociatedocumenttype2, valueassociatedocumenttype2.getText(), test);
		click2(valueassociatedocumenttype2, "Click on Associate Document Type hyperlink.",
				"<div><b>*</b> Associate Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Associate Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Associate Document Type hyperlink");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, repositorylistsearchbytextbox, repositorylistsearchbytextbox.getText(), test);
		highLightEle(driver, documentrepositoryidvalue, documentrepositoryidvalue.getText(), test);
		highLightEle(driver, documentrepositorytitle, "Title label", test);
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentrepositorytitle, "Title label", test);
		click2(documentrepositorytitle, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentrepositoryidvalue, documentrepositoryidvalue.getText(), test);
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, docrepolabel, "Document Repository Name", test);
		highLightEle(driver, titlelabel, "Search By RepositorySection Dropdown", test);
		// click(documentrepositoryidvalue, documentrepositoryidvalue.getText());
		highLightEle(driver, repositoryvalue, repositoryvalue.getText(), test);
		click2(repositoryvalue, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		highLightEle(driver, sectionlabel, sectionlabel.getText(), test);
		highLightEle(driver, sectionidandtitlelabel, sectionidandtitlelabel.getText(), test);
		highLightEle(driver, valuesectionid, valuesectionid.getText(), test);
		highLightEle(driver, sectionidradiobutton, sectionidradiobutton.getText(), test);
		click2(sectionidradiobutton, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button is enabled.</div>", "Section ID radio button");
		highLightEle(driver, sectioncancelbutton, sectioncancelbutton.getText(), test);
		highLightEle(driver, sectionaddbutton, sectionaddbutton.getText(), test);
		click2(sectionaddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Section list windown should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Section list windown is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, uniquecodedefinationlabel, "Unique code Defination Label", test);
		highLightEle(driver, uniquecodedefinationlabelvalue, uniquecodedefinationlabelvalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Unique Code Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.", AssociateUniquecode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, "Document Title textbox", test);
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("anndoctitle"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue, "Previous Document Number Textbox", test);
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.",
				testData.get("assdocumentucode"),
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js2.executeScript("arguments[0].scrollIntoView();", documentversiontypevalue);
		highLightEle(driver, documentversiontypelabel, "Document Type Version Label", test);
		highLightEle(driver, documentversiontypevalue, documentversiontypevalue.getText(), test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		highLightEle(driver, choosefileUpldFile, "Choose File Label", test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		highLightEle(driver, sourceDocumentMain, "Source Document", test);
		highLightEle(driver, choosefileUpldFile2, "Choose Source Document Label", test);
		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		highLightEle(driver, imortworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, imortworkflowvalue, imortworkflowvalue.getText(), test);
		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		highLightEle(driver, workflowdetailslabel, "WorkFlow Details Label", test);
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, noofreviewslabel, "No Of Reviews Label", test);
		highLightEle(driver, noofreviewsvalue, noofreviewsvalue.getText(), test);
		highLightEle(driver, noofapprovalslabel, "No Of Approvals Label", test);
		highLightEle(driver, noofapprovalsvalue, noofapprovalsvalue.getText(), test);
		highLightEle(driver, approversgrouplist, "Approvers Group List", test);
		highLightEle(driver, usergroupcodelabel, "User Group Code Label", test);
		highLightEle(driver, usernamerolelabel, "User Name & Role Label", test);
		highLightEle(driver, usernamerolevalue1, usernamerolevalue1.getText(), test);
		highLightEle(driver, usernamerolevalue2, usernamerolevalue2.getText(), test);
		highLightEle(driver, buttonclose, "Close button Label", test);
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		highLightEle(driver, importformat, "Import Format Label", test);
		highLightEle(driver, importformatvalue, importformatvalue.getText(), test);
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		highLightEle(driver, importformatclosebutton, "Import Format Close button", test);
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		highLightEle(driver, versionnumberlabel, "Version number Label", test);
		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);
		highLightEle(driver, effectivefromlabel, "labeleffectiveFromPublish", test);

		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		TimeUtil.shortWait();

		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, yesterdaybutton, "btnYesterday", test);
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, todaybutton, "btnToday", test);
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, labelReviewRequired, "label ReviewRequired", test);
		highLightEle(driver, reviewRequiredYESlabel, "label ReviewRequiredYes", test);
		highLightEle(driver, reviewRequiredNOlabel, "label ReviewRequiredNO", test);
		scrollToViewElement(iconCalReviewbeforePublish);
		highLightEle(driver, radio_Yes_ReviewRequiredPublish, "radio_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, radio_No_ReviewRequiredPublish, "radio_No_ReviewRequiredPublish", test);
		highLightEle(driver, labelReviewbefore, "labelReviewbefore", test);
		highLightEle(driver, textBoxReviewBfrPublish, "textBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		highLightEle(driver, reviewyesterdaybutton2, "btnYesterday", test);
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextMonth, "Click on NextMonth arrow button.",
				"<div><b>*</b> NextMonth arrow button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth arrow button.</div><div>* NextMonth date is selected.", "NextMonth arrow button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		highLightEle(driver, revisionchnagedetailslabel, "Revision Change Details Label", test);
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		highLightEle(driver, changecontrolnumberlabel, "Revision Change Details Label", test);
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Initiated along with Unique Code and Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();
		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode2 = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode2);
		setMainDocUniqueCode(initMainDocUniqueCode2 = mainDocUniqueCode2);
		System.out.println("initMainDocUniqueCode2=" + initMainDocUniqueCode2);
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button.", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");

	}

	public void ImportRegistrationwith_TerminatedUniquecode(String mainDocumentType, String description,
			String maindocumenttype, String documentrepositiory, String repotitle, String findRepositorySection,
			String findRepositorySectionTitle, String documentuniquecode, String documenttitle,
			String previousdocumentnumber, String revisionchangedetails, String changecontrolnumber,
			String documentcode, String assdocumentucode, String associateddocumenttype, String anndoctitle,
			String Annexure) throws IOException {
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		highLightEle(driver, Importmenu, "Import Menu", test);
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, ImporRegistartionInitiationlabel, "Impor Registartion Initiation Label", test);
		highLightEle(driver, DocumentCategorylabel, "Document Category Label", test);
		highLightEle(driver, MainDocumentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, MainDocumentTypeRadiobutton, "Main Document Type Radiobutton", test);
		highLightEle(driver, AssociateDocumentTypelabel, "Associate DocumentType Label", test);
		highLightEle(driver, AssociateDocumentTypeRadiobutton, "Associate Document Type Radiobutton", test);
		highLightEle(driver, LabelMainDocumentType, "Label Main Document Type", test);
		// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------
		highLightEle(driver, AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.", test);
		click2(AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.",
				"<div><b>*</b> Main Document Type Add Item button should be clicked.</div><div><b>*</b> Main Document Type List window should be displayed.</div>",
				"Main Document Type Add Item button.</div><div><b>*</b> Main Document Type List window is displayed.</div>",
				"Main Document Type Add Item button");
//		highLightEle(driver, MainDocumentTypeListlabel, "Main DocumentType List label", test);
		highLightEle(driver, Searchrepositorysectionbutton, "Client serach button", test);
		if (searchtextboxdata.isDisplayed()) {
			sendKeys(searchtextboxdata, "Enter valid Main Document Type into ‘Search this Page’ search textbox.",
					maindocumenttype,
					"<div><b>*</b> Main Document Type should be entered and dispalyed into ‘Search this Page’ search textbox .</div>",
					"Main Document Type.</div>", "Search this page textbox");
		}

//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
		else {

			click2(Searchrepositorysectionbutton, "Click on 'Search this Page' icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search this page icon");

			sendKeys(searchtextboxdata, "Enter valid Main Document Type into ‘Search this Page’ search textbox.",
					maindocumenttype,
					"<div><b>*</b> Main Document Type should be entered and dispalyed into ‘Search this Page’ search textbox .</div>",
					"Main Document Type.</div>", "Search this page textbox");
		}
		TimeUtil.shortertWait();

		highLightEle(driver, advancedSearchRepoOrSection, "button TotalRecord", test);
		click2(advancedSearchRepoOrSection, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchRepoOrSection, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, CrossRepositoryOrSectionbutton, "Cross RepositorySection button", test);
		highLightEle(driver, searchbylabel, "Search By Label", test);
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, selectmaindocumenttype, "Main Document Type Label", test);
		highLightEle(driver, selectdescription1, "Description Label", test);
//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
//		sendText(searchtextbox, mainDocumentType, mainDocumentType);
		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		highLightEle(driver, findlabel, "Find Label", test);
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", maindocumenttype,
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, selectdescription1, "Description Label", test);
		click2(selectdescription1, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Description into Find textbox.", description,
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");

//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, selectmaindocumenttype, "Main Document Type Label", test);
//		highLightEle(driver, selectdescription1, "Description Label", test);

//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
//		sendText(searchtextbox, mainDocumentType, mainDocumentType);

		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		highLightEle(driver, findlabel, "Find Label", test);
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", maindocumenttype,
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		highLightEle(driver, documentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, documenttypedescriptionlabel, "Description Label", test);
		highLightEle(driver, documenttypevalue, documenttypevalue.getText(), test);
		click2(documenttypevalue, "Click on Main Document Type hyperlink.",
				"<div><b>*</b> Main Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Main Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Main Document Type value");
		highLightEle(driver, DocumentRepositoryList, "Document Repository List Label", test);
		TimeUtil.shortWait();
		highLightEle(driver, Searchthispageicon, "Client serach button", test);
//		click2(Searchthispageicon, "Click on 'Search this Page' icon.",
//				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//				"Search this page icon");
		TimeUtil.shortWait();
//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
//		sendKeys(searchthispagetextbox, "Enter valid Document Repository ID into ‘Search this Page’ textbox.",
//				findRepositorySection, "<div><b>*</b> Document Repository ID should be entered.</div>",
//				"Document Repository ID.</div>", "Search this page textbox");
		highLightEle(driver, advancedSearchicon, "button TotalRecord", test);
		click2(advancedSearchicon, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchicon, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
		highLightEle(driver, closeicon, "Cross RepositorySection button", test);

		highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By Dropdown", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentRepositoryID, "Document Repository ID Dropdown", test);
		highLightEle(driver, title, "Title label", test);
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.", findRepositorySection,
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, recordslimitfield, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, title, "Title label", test);
		click2(title, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Title into Find textbox.", repotitle,
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		highLightEle(driver, recordslimitfield, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By Dropdown", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentRepositoryID, "Document Repository ID Dropdown", test);
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.", findRepositorySection,
				"Valid Document Repository ID should be entered and displayed in a textbox.",
				"Valid Document Repository ID", "Find textbox");
		highLightEle(driver, limitrecordtextbox, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, documentrepostoryid, "Document Repository Name", test);
		highLightEle(driver, repositorytitle, "Search By RepositorySection Dropdown", test);
		highLightEle(driver, selectrepository, selectrepository.getText(), test);
		click2(selectrepository, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		highLightEle(driver, labelSectionList, "Select List Label", test);
		highLightEle(driver, buttonCrossSecList, "Cross button at Section List", test);
		highLightEle(driver, labelSectionID, " Section ID Label", test);
		highLightEle(driver, labelSectionTitle, " Section Title Label", test);
		highLightEle(driver, sectionidvalue, sectionidvalue.getText(), test);
		highLightEle(driver, sectiontitleval, sectiontitleval.getText(), test);
		highLightEle(driver, sectionidvalue2, sectionidvalue2.getText(), test);
		highLightEle(driver, sectiontitleval2, sectiontitleval2.getText(), test);
		highLightEle(driver, sectionidvalue, sectionidvalue.getText(), test);
		highLightEle(driver, radioRepoOrSec, "Radio button", test);
		click2(radioRepoOrSec, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button should be enabled.</div>", "Section ID radio button");
		highLightEle(driver, buttonCancel, " Cancel button", test);
		highLightEle(driver, buttonAddSectionList, "Add button in Section List", test);
		click2(buttonAddSectionList, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, uniquecodedefinationlabel, "Unique code Defination Label", test);
		highLightEle(driver, uniquecodedefinationlabelvalue, uniquecodedefinationlabelvalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Unique Code Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		String unique_Code = Import_RegistrationInitiation.mainDocUniqueCode;
		String uniquecode = unique_Code.substring(0, unique_Code.length() - 4);
		sendKeys(documentuniquecodevalue,
				"Enter valid Terminated Document Unique Code into Document Unique Code textbox.", uniquecode,
				"Valid Terminated Document Unique Code should be entered and displayed in a Document Unique Code textbox.",
				"Document Unique Code", "Document Unique Code textbox");
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, "Document Title textbox", test);
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", documenttitle,
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue, "Previous Document Number Textbox", test);
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.", uniquecode,
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView();", documentversiontypevalue);
		highLightEle(driver, documentversiontypelabel, "Document Type Version Label", test);
		highLightEle(driver, documentversiontypevalue, documentversiontypevalue.getText(), test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		highLightEle(driver, choosefileUpldFile, "Choose File Label", test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		highLightEle(driver, sourceDocumentMain, "Source Document", test);
		highLightEle(driver, choosefileUpldFile2, "Choose Source Document Label", test);
		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		highLightEle(driver, imortworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, imortworkflowvalue, imortworkflowvalue.getText(), test);

		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		highLightEle(driver, workflowdetailslabel, "WorkFlow Details Label", test);
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, noofreviewslabel, "No Of Reviews Label", test);
		highLightEle(driver, noofreviewsvalue, noofreviewsvalue.getText(), test);
		highLightEle(driver, noofapprovalslabel, "No Of Approvals Label", test);
		highLightEle(driver, noofapprovalsvalue, noofapprovalsvalue.getText(), test);
		highLightEle(driver, approversgrouplist, "Approvers Group List", test);
		highLightEle(driver, usergroupcodelabel, "User Group Code Label", test);
		highLightEle(driver, usernamerolelabel, "User Name & Role Label", test);
		highLightEle(driver, usernamerolevalue1, usernamerolevalue1.getText(), test);
		highLightEle(driver, usernamerolevalue2, usernamerolevalue2.getText(), test);
		highLightEle(driver, buttonclose, "Close button Label", test);
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		highLightEle(driver, importformat, "Import Format Label", test);
		highLightEle(driver, importformatvalue, importformatvalue.getText(), test);
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		highLightEle(driver, importformatclosebutton, "Import Format Close button", test);
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		highLightEle(driver, versionnumberlabel, "Version number Label", test);
		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);
		highLightEle(driver, effectivefromlabel, "labeleffectiveFromPublish", test);
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		TimeUtil.shortWait();

		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, yesterdaybutton, "btnYesterday", test);
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, todaybutton, "btnToday", test);
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, labelReviewRequired, "label ReviewRequired", test);
		highLightEle(driver, reviewRequiredYESlabel, "label ReviewRequiredYes", test);
		highLightEle(driver, reviewRequiredNOlabel, "label ReviewRequiredNO", test);
		scrollToViewElement(iconCalReviewbeforePublish);
		highLightEle(driver, radio_Yes_ReviewRequiredPublish, "radio_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, radio_No_ReviewRequiredPublish, "radio_No_ReviewRequiredPublish", test);
		highLightEle(driver, labelReviewbefore, "labelReviewbefore", test);
		highLightEle(driver, textBoxReviewBfrPublish, "textBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		highLightEle(driver, reviewyesterdaybutton2, "btnYesterday", test);
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextMonth, "Click on NextMonth arrow button.",
				"<div><b>*</b> NextMonth arrow button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth arrow button.</div><div>* NextMonth date is selected.", "NextMonth arrow button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		highLightEle(driver, revisionchnagedetailslabel, "Revision Change Details Label", test);
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				revisionchangedetails, "Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		highLightEle(driver, changecontrolnumberlabel, "Revision Change Details Label", test);
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.", changecontrolnumber,
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();

		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		// .....................................................................................................................
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");
		switchToDefaultContent(driver);

//............................................// Annexure //..........................................................................................................................

		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		highLightEle(driver, Importmenu, "Import Menu", test);
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, ImporRegistartionInitiationlabel, "Impor Registartion Initiation Label", test);
		highLightEle(driver, DocumentCategorylabel, "Document Category Label", test);
		highLightEle(driver, MainDocumentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, MainDocumentTypeRadiobutton, "Main Document Type Radiobutton", test);
		highLightEle(driver, AssociateDocumentTypelabel, "Associate DocumentType Label", test);
		if (AssociateDocumentTypeRadiobutton.isDisplayed()) {
			click2(AssociateDocumentTypeRadiobutton, "Click on Associate Document radio button.",
					"<div><b>*</b> Associate Document radio button should be clicked.</div><div><b>*</b> Main Document field and Add Iteam button should be displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button should be displayed.</div>",
					"Associate Document radio button.</div><div><b>*</b> Main Document field and Add Iteam button is displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button is displayed.</div>",
					"Associate Document radio button");
		} else {
			click2(AssociateDocumentTypelabel, "Click on Associate Document radio button.",
					"<div><b>*</b> Associate Document radio button should be clicked.</div><div><b>*</b> Main Document field and Add Iteam button should be displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button should be displayed.</div>",
					"Associate Document radio button.</div><div><b>*</b> Main Document field and Add Iteam button is displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button is displayed.</div>",
					"Associate Document radio button");

		}
		highLightEle(driver, maindocumentlabel, "Main Document Label", test);
		highLightEle(driver, maindocumentaddbutton, "Main Document Add button", test);
		click2(maindocumentaddbutton, "Click on Main Document Add button.",
				"<div><b>*</b> Main Document Add button should be clicked.</div><div><b>*</b> Main Document(s) List window should be displayed.</div>",
				"Main Document Add button.</div>Main Document(s) List window is displayed.</div>",
				"Main Document Add button");
		highLightEle(driver, maindocumentslistlabel, maindocumentslistlabel.getText(), test);
		highLightEle(driver, maindocumentserchthispageicon, "Search this page icon", test);
		highLightEle(driver, maindocumentAdvancedsearchicon, "button TotalRecord", test);
		click2(maindocumentAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(maindocumentAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, maindocumentCloseicon, "Cross RepositorySection button", test);
		highLightEle(driver, searchbylabel1, "Search By Label", test);
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentuniquecodelabel1, "Document Unique Code Label", test);
		highLightEle(driver, documenttitlelabel1, "Document Title label", test);
		click2(documentuniquecodelabel1, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documenttitlelabel1, "Document Title label", test);
		click2(documenttitlelabel1, "Click on Documnt Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div>", "Document Title Option.</div>",
				"Document Title option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Title into the Find textbox.", documenttitle,
				"Document Title should be entered and displayed in a textbox.", "Document Title.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentuniquecodelabel1, "Document Unique Code Label", test);
		click2(documentuniquecodelabel1, "Click on Documnt Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, documentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, documenttypedescriptionlabel, "Description Label", test);
		highLightEle(driver, documentuniquecodeandtitlevalue, documentuniquecodeandtitlevalue.getText(), test);
		highLightEle(driver, documentuniquecoderadiobutton, "Document Uniquecode Radio button", test);
		click2(documentuniquecoderadiobutton, "Click on Document Unique Code value radio button.",
				"<div><b>*</b> Document Unique Code value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Document Unique Code value radio button.</div><div><b>*</b> Add button is enabled.</div>",
				" Document Unique Code value radio button");
		highLightEle(driver, buttoncancel, "Cancel button", test);
		highLightEle(driver, buttonadd, "Add button", test);
		click2(buttonadd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Main Documents List window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Main Documents List window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, associatedocumenttype, "Associate Document Type Label", test);
		highLightEle(driver, associatedocumenttypeaddbutton, "Add button", test);
		click2(associatedocumenttypeaddbutton, "Click on Associate Document Type Add Item button.",
				"<div><b>*</b> Associate Document Type Add Item button should be clicked.</div><div><b>*</b> Associate Document Type List window should be displayed.</div>",
				"Associate Document Type Add Item button.</div><div><b>*</b> Associate Document Type List window is displayed.</div>",
				"Associate Document Type Add Item button");
		highLightEle(driver, associatedocumenttypelistlabel, "Asspciate Document Type List", test);
		highLightEle(driver, associatedocumenttypesearchthispage, "Searchthispage", test);

		if (associatedocumenttypesearchthispagetextbox.isDisplayed()) {

//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
			sendKeys(associatedocumenttypesearchthispagetextbox,
					"Enter valid Associate Document Type into the ‘Search this Page’ search textbox.", Annexure,
					"<div><b>*</b> Associate Document Type should be entered and dsiplayed in a ‘Search this Page’ search textbox.</div>",
					"Associate Document Type.</div>", "Search this page textbox");

		} else {

			click2(associatedocumenttypesearchthispage, "Click on 'Search this Page' icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search this page icon");
			TimeUtil.shortWait();
			sendKeys(associatedocumenttypesearchthispagetextbox,
					"Enter valid Associate Document Type into the ‘Search this Page’ search textbox.", Annexure,
					"<div><b>*</b> Associate Document Type should be entered and dsiplayed in a ‘Search this Page’ search textbox.</div>",
					"Associate Document Type.</div>", "Search this page textbox");
		}

		highLightEle(driver, associatedocumenttypeAdvancedsearchicon, "button TotalRecord", test);
		click2(associatedocumenttypeAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(associatedocumenttypeAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, associatedocumenttypecloseicon, "Cross RepositorySection button", test);
		highLightEle(driver, labelsearchby, "Search By Label", test);
		highLightEle(driver, dropdownsearchby, "Search By Dropdown", test);
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdowntextboxsearchby, "Search By Textbox", test);
		highLightEle(driver, labelassociatedocumenttype, "Associate Document Type Label", test);
		highLightEle(driver, labeldescription, "Description Label", test);
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", Annexure,
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, labeldescription, "Description Label", test);
		click2(labeldescription, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Description into Find textbox.", Annexure,
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, dropdownsearchby, "Search By Dropdown", test);
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, labelassociatedocumenttype, "Associate Document Type Label", test);
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", Annexure,
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, labelassociatedocumenttype2, "Associate Document Type Label", test);
		highLightEle(driver, labelassociatedescription, "Description Label", test);
		highLightEle(driver, valueassociatedocumenttype2, valueassociatedocumenttype2.getText(), test);
		click2(valueassociatedocumenttype2, "Click on Associate Document Type hyperlink.",
				"<div><b>*</b> Associate Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Associate Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Associate Document Type hyperlink");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, repositorylistsearchbytextbox, repositorylistsearchbytextbox.getText(), test);
		highLightEle(driver, documentrepositoryidvalue, documentrepositoryidvalue.getText(), test);
		highLightEle(driver, documentrepositorytitle, "Title label", test);
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.", findRepositorySection,
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentrepositorytitle, "Title label", test);
		click2(documentrepositorytitle, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Title into Find textbox.", repotitle,
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentrepositoryidvalue, documentrepositoryidvalue.getText(), test);
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.", findRepositorySection,
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, docrepolabel, "Document Repository Name", test);
		highLightEle(driver, titlelabel, "Search By RepositorySection Dropdown", test);
		// click(documentrepositoryidvalue, documentrepositoryidvalue.getText());
		highLightEle(driver, repositoryvalue, repositoryvalue.getText(), test);
		click2(repositoryvalue, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		highLightEle(driver, sectionlabel, sectionlabel.getText(), test);
		highLightEle(driver, sectionidandtitlelabel, sectionidandtitlelabel.getText(), test);
		highLightEle(driver, valuesectionid, valuesectionid.getText(), test);
		highLightEle(driver, sectionidradiobutton, sectionidradiobutton.getText(), test);
		click2(sectionidradiobutton, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button is enabled.</div>", "Section ID radio button");
		highLightEle(driver, sectioncancelbutton, sectioncancelbutton.getText(), test);
		highLightEle(driver, sectionaddbutton, sectionaddbutton.getText(), test);
		click2(sectionaddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Section list windown should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Section list windown is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, uniquecodedefinationlabel, "Unique code Defination Label", test);
		highLightEle(driver, uniquecodedefinationlabelvalue, uniquecodedefinationlabelvalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Unique Code Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		String ass_uniquecode = Import_RegistrationInitiation.mainDocUniqueCode2;
		String assuniquecode = ass_uniquecode.substring(0, ass_uniquecode.length() - 4);
		sendKeys(documentuniquecodevalue,
				"Enter valid Terminated Associate Document Unique Code into Document Unique Code textbox.",
				assuniquecode,
				"Valid Terminated Associate Document Unique Code should be entered and displayed in a Document Unique Code textbox.",
				"Document Unique Code", "Document Unique Code textbox");
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, "Document Title textbox", test);
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", assuniquecode,
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue, "Previous Document Number Textbox", test);
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.",
				assuniquecode, "Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js2.executeScript("arguments[0].scrollIntoView();", documentversiontypevalue);
		highLightEle(driver, documentversiontypelabel, "Document Type Version Label", test);
		highLightEle(driver, documentversiontypevalue, documentversiontypevalue.getText(), test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		highLightEle(driver, choosefileUpldFile, "Choose File Label", test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		highLightEle(driver, sourceDocumentMain, "Source Document", test);
		highLightEle(driver, choosefileUpldFile2, "Choose Source Document Label", test);
		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		highLightEle(driver, imortworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, imortworkflowvalue, imortworkflowvalue.getText(), test);
		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		highLightEle(driver, workflowdetailslabel, "WorkFlow Details Label", test);
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, noofreviewslabel, "No Of Reviews Label", test);
		highLightEle(driver, noofreviewsvalue, noofreviewsvalue.getText(), test);
		highLightEle(driver, noofapprovalslabel, "No Of Approvals Label", test);
		highLightEle(driver, noofapprovalsvalue, noofapprovalsvalue.getText(), test);
		highLightEle(driver, approversgrouplist, "Approvers Group List", test);
		highLightEle(driver, usergroupcodelabel, "User Group Code Label", test);
		highLightEle(driver, usernamerolelabel, "User Name & Role Label", test);
		highLightEle(driver, usernamerolevalue1, usernamerolevalue1.getText(), test);
		highLightEle(driver, usernamerolevalue2, usernamerolevalue2.getText(), test);
		highLightEle(driver, buttonclose, "Close button Label", test);
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		highLightEle(driver, importformat, "Import Format Label", test);
		highLightEle(driver, importformatvalue, importformatvalue.getText(), test);
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		highLightEle(driver, importformatclosebutton, "Import Format Close button", test);
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		highLightEle(driver, versionnumberlabel, "Version number Label", test);
		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);
		highLightEle(driver, effectivefromlabel, "labeleffectiveFromPublish", test);
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		TimeUtil.shortWait();
		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, yesterdaybutton, "btnYesterday", test);
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, todaybutton, "btnToday", test);
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, labelReviewRequired, "label ReviewRequired", test);
		highLightEle(driver, reviewRequiredYESlabel, "label ReviewRequiredYes", test);
		highLightEle(driver, reviewRequiredNOlabel, "label ReviewRequiredNO", test);
		scrollToViewElement(radio_Yes_ReviewRequiredPublish);
		highLightEle(driver, radio_Yes_ReviewRequiredPublish, "radio_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, radio_No_ReviewRequiredPublish, "radio_No_ReviewRequiredPublish", test);
		highLightEle(driver, labelReviewbefore, "labelReviewbefore", test);
		highLightEle(driver, textBoxReviewBfrPublish, "textBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		highLightEle(driver, reviewyesterdaybutton2, "btnYesterday", test);
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextMonth, "Click on NextMonth arrow button.",
				"<div><b>*</b> NextMonth arrow button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth arrow button.</div><div>* NextMonth date is selected.", "NextMonth arrow button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		highLightEle(driver, revisionchnagedetailslabel, "Revision Change Details Label", test);
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				revisionchangedetails, "Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		highLightEle(driver, changecontrolnumberlabel, "Revision Change Details Label", test);
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.", changecontrolnumber,
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Initiated along with Unique Code and Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();
		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode2 = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode2);
		setMainDocUniqueCode(initMainDocUniqueCode2 = mainDocUniqueCode2);
		System.out.println("initMainDocUniqueCode2=" + initMainDocUniqueCode2);
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button.", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");

	}

	public void ImportReg_50MB_100MB(HashMap<String, String> testData) throws IOException {

		int s = 0;
		int a = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(2);
			s = TextUtils.randomNumber(3);
			a = TextUtils.randomNumber(3);
		}
		setUniquecode(Uniquecode = testData.get("documentuniquecode") + s);
//		setUniquecode(Uniquecode = documenttitle + s);
		setAssociateUniquecode(AssociateUniquecode = testData.get("assdocumentucode") + a);
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		highLightEle(driver, Importmenu, "Import Menu", test);
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, ImporRegistartionInitiationlabel, "Impor Registartion Initiation Label", test);
		highLightEle(driver, DocumentCategorylabel, "Document Category Label", test);
		highLightEle(driver, MainDocumentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, MainDocumentTypeRadiobutton, "Main Document Type Radiobutton", test);
		highLightEle(driver, AssociateDocumentTypelabel, "Associate DocumentType Label", test);
		highLightEle(driver, AssociateDocumentTypeRadiobutton, "Associate Document Type Radiobutton", test);
		highLightEle(driver, LabelMainDocumentType, "Label Main Document Type", test);
		// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------
		highLightEle(driver, AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.", test);
		click2(AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.",
				"<div><b>*</b> Main Document Type Add Item button should be clicked.</div><div><b>*</b> Main Document Type List window should be displayed.</div>",
				"Main Document Type Add Item button.</div><div><b>*</b> Main Document Type List window is displayed.</div>",
				"Main Document Type Add Item button");
//		highLightEle(driver, MainDocumentTypeListlabel, "Main DocumentType List label", test);
		highLightEle(driver, Searchrepositorysectionbutton, "Client serach button", test);
		if (searchtextboxdata.isDisplayed()) {
			sendKeys(searchtextboxdata, "Enter valid Main Document Type into ‘Search this Page’ search textbox.",
					testData.get("maindocumenttype"),
					"<div><b>*</b> Main Document Type should be entered and dispalyed into ‘Search this Page’ search textbox .</div>",
					"Main Document Type.</div>", "Search this page textbox");
		}

//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
		else {

			click2(Searchrepositorysectionbutton, "Click on 'Search this Page' icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search this page icon");

			sendKeys(searchtextboxdata, "Enter valid Main Document Type into ‘Search this Page’ search textbox.",
					testData.get("maindocumenttype"),
					"<div><b>*</b> Main Document Type should be entered and dispalyed into ‘Search this Page’ search textbox .</div>",
					"Main Document Type.</div>", "Search this page textbox");
		}
		TimeUtil.shortertWait();

		highLightEle(driver, advancedSearchRepoOrSection, "button TotalRecord", test);
		click2(advancedSearchRepoOrSection, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchRepoOrSection, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, CrossRepositoryOrSectionbutton, "Cross RepositorySection button", test);
		highLightEle(driver, searchbylabel, "Search By Label", test);
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, selectmaindocumenttype, "Main Document Type Label", test);
		highLightEle(driver, selectdescription1, "Description Label", test);
//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
//		sendText(searchtextbox, mainDocumentType, mainDocumentType);
		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		highLightEle(driver, findlabel, "Find Label", test);
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, selectdescription1, "Description Label", test);
		click2(selectdescription1, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Description into Find textbox.", testData.get("description"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");

//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, selectmaindocumenttype, "Main Document Type Label", test);
//		highLightEle(driver, selectdescription1, "Description Label", test);

//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
//		sendText(searchtextbox, mainDocumentType, mainDocumentType);

		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		highLightEle(driver, findlabel, "Find Label", test);
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		highLightEle(driver, documentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, documenttypedescriptionlabel, "Description Label", test);
		highLightEle(driver, documenttypevalue, documenttypevalue.getText(), test);
		click2(documenttypevalue, "Click on Main Document Type hyperlink.",
				"<div><b>*</b> Main Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Main Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Main Document Type value");
		highLightEle(driver, DocumentRepositoryList, "Document Repository List Label", test);
		TimeUtil.shortWait();
		highLightEle(driver, Searchthispageicon, "Client serach button", test);
//		click2(Searchthispageicon, "Click on 'Search this Page' icon.",
//				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//				"Search this page icon");
		TimeUtil.shortWait();
//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
//		sendKeys(searchthispagetextbox, "Enter valid Document Repository ID into ‘Search this Page’ textbox.",
//				findRepositorySection, "<div><b>*</b> Document Repository ID should be entered.</div>",
//				"Document Repository ID.</div>", "Search this page textbox");
		highLightEle(driver, advancedSearchicon, "button TotalRecord", test);
		click2(advancedSearchicon, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchicon, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
		highLightEle(driver, closeicon, "Cross RepositorySection button", test);

		highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By Dropdown", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentRepositoryID, "Document Repository ID Dropdown", test);
		highLightEle(driver, title, "Title label", test);
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, recordslimitfield, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, title, "Title label", test);
		click2(title, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		highLightEle(driver, recordslimitfield, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By Dropdown", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentRepositoryID, "Document Repository ID Dropdown", test);
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.",
				"Valid Document Repository ID", "Find textbox");
		highLightEle(driver, limitrecordtextbox, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, documentrepostoryid, "Document Repository Name", test);
		highLightEle(driver, repositorytitle, "Search By RepositorySection Dropdown", test);
		highLightEle(driver, selectrepository, selectrepository.getText(), test);
		click2(selectrepository, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		highLightEle(driver, labelSectionList, "Select List Label", test);
		highLightEle(driver, buttonCrossSecList, "Cross button at Section List", test);
		highLightEle(driver, labelSectionID, " Section ID Label", test);
		highLightEle(driver, labelSectionTitle, " Section Title Label", test);
		highLightEle(driver, sectionidvalue, sectionidvalue.getText(), test);
		highLightEle(driver, sectiontitleval, sectiontitleval.getText(), test);
		highLightEle(driver, sectionidvalue2, sectionidvalue2.getText(), test);
		highLightEle(driver, sectiontitleval2, sectiontitleval2.getText(), test);
		highLightEle(driver, sectionidvalue, sectionidvalue.getText(), test);
		highLightEle(driver, radioRepoOrSec, "Radio button", test);
		click2(radioRepoOrSec, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button should be enabled.</div>", "Section ID radio button");
		highLightEle(driver, buttonCancel, " Cancel button", test);
		highLightEle(driver, buttonAddSectionList, "Add button in Section List", test);
		click2(buttonAddSectionList, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, uniquecodedefinationlabel, "Unique code Defination Label", test);
		highLightEle(driver, uniquecodedefinationlabelvalue, uniquecodedefinationlabelvalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Unique Code Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.", Uniquecode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, "Document Title textbox", test);
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("documenttitle"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue, "Previous Document Number Textbox", test);
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.", Uniquecode,
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView();", documentversiontypevalue);
		highLightEle(driver, documentversiontypelabel, "Document Type Version Label", test);
		highLightEle(driver, documentversiontypevalue, documentversiontypevalue.getText(), test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		highLightEle(driver, choosefileUpldFile, "Choose File Label", test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		highLightEle(driver, sourceDocumentMain, "Source Document", test);
		highLightEle(driver, choosefileUpldFile2, "Choose Source Document Label", test);
		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		highLightEle(driver, imortworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, imortworkflowvalue, imortworkflowvalue.getText(), test);

		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		highLightEle(driver, workflowdetailslabel, "WorkFlow Details Label", test);
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, noofreviewslabel, "No Of Reviews Label", test);
		highLightEle(driver, noofreviewsvalue, noofreviewsvalue.getText(), test);
		highLightEle(driver, noofapprovalslabel, "No Of Approvals Label", test);
		highLightEle(driver, noofapprovalsvalue, noofapprovalsvalue.getText(), test);
		highLightEle(driver, approversgrouplist, "Approvers Group List", test);
		highLightEle(driver, usergroupcodelabel, "User Group Code Label", test);
		highLightEle(driver, usernamerolelabel, "User Name & Role Label", test);
		highLightEle(driver, usernamerolevalue1, usernamerolevalue1.getText(), test);
		highLightEle(driver, usernamerolevalue2, usernamerolevalue2.getText(), test);
		highLightEle(driver, buttonclose, "Close button Label", test);
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		highLightEle(driver, importformat, "Import Format Label", test);
		highLightEle(driver, importformatvalue, importformatvalue.getText(), test);
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		highLightEle(driver, importformatclosebutton, "Import Format Close button", test);
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		highLightEle(driver, versionnumberlabel, "Version number Label", test);
		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);
		highLightEle(driver, effectivefromlabel, "labeleffectiveFromPublish", test);
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		TimeUtil.shortWait();

		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, yesterdaybutton, "btnYesterday", test);
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, todaybutton, "btnToday", test);
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, labelReviewRequired, "label ReviewRequired", test);
		highLightEle(driver, reviewRequiredYESlabel, "label ReviewRequiredYes", test);
		highLightEle(driver, reviewRequiredNOlabel, "label ReviewRequiredNO", test);
		scrollToViewElement(iconCalReviewbeforePublish);
		highLightEle(driver, radio_Yes_ReviewRequiredPublish, "radio_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, radio_No_ReviewRequiredPublish, "radio_No_ReviewRequiredPublish", test);
		highLightEle(driver, labelReviewbefore, "labelReviewbefore", test);
		highLightEle(driver, textBoxReviewBfrPublish, "textBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		highLightEle(driver, reviewyesterdaybutton2, "btnYesterday", test);
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextMonth, "Click on NextMonth arrow button.",
				"<div><b>*</b> NextMonth arrow button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth arrow button.</div><div>* NextMonth date is selected.", "NextMonth arrow button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		highLightEle(driver, revisionchnagedetailslabel, "Revision Change Details Label", test);
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		highLightEle(driver, changecontrolnumberlabel, "Revision Change Details Label", test);
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();

		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		// .....................................................................................................................
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");
		switchToDefaultContent(driver);

//............................................// Annexure //..........................................................................................................................

		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		highLightEle(driver, Importmenu, "Import Menu", test);
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, ImporRegistartionInitiationlabel, "Impor Registartion Initiation Label", test);
		highLightEle(driver, DocumentCategorylabel, "Document Category Label", test);
		highLightEle(driver, MainDocumentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, MainDocumentTypeRadiobutton, "Main Document Type Radiobutton", test);
		highLightEle(driver, AssociateDocumentTypelabel, "Associate DocumentType Label", test);
		if (AssociateDocumentTypeRadiobutton.isDisplayed()) {
			click2(AssociateDocumentTypeRadiobutton, "Click on Associate Document radio button.",
					"<div><b>*</b> Associate Document radio button should be clicked.</div><div><b>*</b> Main Document field and Add Iteam button should be displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button should be displayed.</div>",
					"Associate Document radio button.</div><div><b>*</b> Main Document field and Add Iteam button is displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button is displayed.</div>",
					"Associate Document radio button");
		} else {
			click2(AssociateDocumentTypelabel, "Click on Associate Document radio button.",
					"<div><b>*</b> Associate Document radio button should be clicked.</div><div><b>*</b> Main Document field and Add Iteam button should be displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button should be displayed.</div>",
					"Associate Document radio button.</div><div><b>*</b> Main Document field and Add Iteam button is displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button is displayed.</div>",
					"Associate Document radio button");

		}
		highLightEle(driver, maindocumentlabel, "Main Document Label", test);
		highLightEle(driver, maindocumentaddbutton, "Main Document Add button", test);
		click2(maindocumentaddbutton, "Click on Main Document Add button.",
				"<div><b>*</b> Main Document Add button should be clicked.</div><div><b>*</b> Main Document(s) List window should be displayed.</div>",
				"Main Document Add button.</div>Main Document(s) List window is displayed.</div>",
				"Main Document Add button");
		highLightEle(driver, maindocumentslistlabel, maindocumentslistlabel.getText(), test);
		highLightEle(driver, maindocumentserchthispageicon, "Search this page icon", test);
		highLightEle(driver, maindocumentAdvancedsearchicon, "button TotalRecord", test);
		click2(maindocumentAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(maindocumentAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, maindocumentCloseicon, "Cross RepositorySection button", test);
		highLightEle(driver, searchbylabel1, "Search By Label", test);
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentuniquecodelabel1, "Document Unique Code Label", test);
		highLightEle(driver, documenttitlelabel1, "Document Title label", test);
		click2(documentuniquecodelabel1, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documenttitlelabel1, "Document Title label", test);
		click2(documenttitlelabel1, "Click on Documnt Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div>", "Document Title Option.</div>",
				"Document Title option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Title into the Find textbox.", testData.get("documenttitle"),
				"Document Title should be entered and displayed in a textbox.", "Document Title.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentuniquecodelabel1, "Document Unique Code Label", test);
		click2(documentuniquecodelabel1, "Click on Documnt Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, documentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, documenttypedescriptionlabel, "Description Label", test);
		highLightEle(driver, documentuniquecodeandtitlevalue, documentuniquecodeandtitlevalue.getText(), test);
		highLightEle(driver, documentuniquecoderadiobutton, "Document Uniquecode Radio button", test);
		click2(documentuniquecoderadiobutton, "Click on Document Unique Code value radio button.",
				"<div><b>*</b> Document Unique Code value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Document Unique Code value radio button.</div><div><b>*</b> Add button is enabled.</div>",
				" Document Unique Code value radio button");
		highLightEle(driver, buttoncancel, "Cancel button", test);
		highLightEle(driver, buttonadd, "Add button", test);
		click2(buttonadd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Main Documents List window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Main Documents List window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, associatedocumenttype, "Associate Document Type Label", test);
		highLightEle(driver, associatedocumenttypeaddbutton, "Add button", test);
		click2(associatedocumenttypeaddbutton, "Click on Associate Document Type Add Item button.",
				"<div><b>*</b> Associate Document Type Add Item button should be clicked.</div><div><b>*</b> Associate Document Type List window should be displayed.</div>",
				"Associate Document Type Add Item button.</div><div><b>*</b> Associate Document Type List window is displayed.</div>",
				"Associate Document Type Add Item button");
		highLightEle(driver, associatedocumenttypelistlabel, "Asspciate Document Type List", test);
		highLightEle(driver, associatedocumenttypesearchthispage, "Searchthispage", test);

		if (associatedocumenttypesearchthispagetextbox.isDisplayed()) {

//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
			sendKeys(associatedocumenttypesearchthispagetextbox,
					"Enter valid Associate Document Type into the ‘Search this Page’ search textbox.",
					testData.get("Annexure"),
					"<div><b>*</b> Associate Document Type should be entered and dsiplayed in a ‘Search this Page’ search textbox.</div>",
					"Associate Document Type.</div>", "Search this page textbox");

		} else {

			click2(associatedocumenttypesearchthispage, "Click on 'Search this Page' icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search this page icon");
			TimeUtil.shortWait();
			sendKeys(associatedocumenttypesearchthispagetextbox,
					"Enter valid Associate Document Type into the ‘Search this Page’ search textbox.",
					testData.get("Annexure"),
					"<div><b>*</b> Associate Document Type should be entered and dsiplayed in a ‘Search this Page’ search textbox.</div>",
					"Associate Document Type.</div>", "Search this page textbox");
		}

		highLightEle(driver, associatedocumenttypeAdvancedsearchicon, "button TotalRecord", test);
		click2(associatedocumenttypeAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(associatedocumenttypeAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, associatedocumenttypecloseicon, "Cross RepositorySection button", test);
		highLightEle(driver, labelsearchby, "Search By Label", test);
		highLightEle(driver, dropdownsearchby, "Search By Dropdown", test);
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdowntextboxsearchby, "Search By Textbox", test);
		highLightEle(driver, labelassociatedocumenttype, "Associate Document Type Label", test);
		highLightEle(driver, labeldescription, "Description Label", test);
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", testData.get("Annexure"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, labeldescription, "Description Label", test);
		click2(labeldescription, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Description into Find textbox.", testData.get("Annexure"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, dropdownsearchby, "Search By Dropdown", test);
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, labelassociatedocumenttype, "Associate Document Type Label", test);
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", testData.get("Annexure"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, labelassociatedocumenttype2, "Associate Document Type Label", test);
		highLightEle(driver, labelassociatedescription, "Description Label", test);
		highLightEle(driver, valueassociatedocumenttype2, valueassociatedocumenttype2.getText(), test);
		click2(valueassociatedocumenttype2, "Click on Associate Document Type hyperlink.",
				"<div><b>*</b> Associate Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Associate Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Associate Document Type hyperlink");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, repositorylistsearchbytextbox, repositorylistsearchbytextbox.getText(), test);
		highLightEle(driver, documentrepositoryidvalue, documentrepositoryidvalue.getText(), test);
		highLightEle(driver, documentrepositorytitle, "Title label", test);
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentrepositorytitle, "Title label", test);
		click2(documentrepositorytitle, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentrepositoryidvalue, documentrepositoryidvalue.getText(), test);
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, docrepolabel, "Document Repository Name", test);
		highLightEle(driver, titlelabel, "Search By RepositorySection Dropdown", test);
		// click(documentrepositoryidvalue, documentrepositoryidvalue.getText());
		highLightEle(driver, repositoryvalue, repositoryvalue.getText(), test);
		click2(repositoryvalue, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		highLightEle(driver, sectionlabel, sectionlabel.getText(), test);
		highLightEle(driver, sectionidandtitlelabel, sectionidandtitlelabel.getText(), test);
		highLightEle(driver, valuesectionid, valuesectionid.getText(), test);
		highLightEle(driver, sectionidradiobutton, sectionidradiobutton.getText(), test);
		click2(sectionidradiobutton, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button is enabled.</div>", "Section ID radio button");
		highLightEle(driver, sectioncancelbutton, sectioncancelbutton.getText(), test);
		highLightEle(driver, sectionaddbutton, sectionaddbutton.getText(), test);
		click2(sectionaddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Section list windown should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Section list windown is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, uniquecodedefinationlabel, "Unique code Defination Label", test);
		highLightEle(driver, uniquecodedefinationlabelvalue, uniquecodedefinationlabelvalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Unique Code Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.", AssociateUniquecode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, "Document Title textbox", test);
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("anndoctitle"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue, "Previous Document Number Textbox", test);
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.",
				testData.get("assdocumentucode"),
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js2.executeScript("arguments[0].scrollIntoView();", documentversiontypevalue);
		highLightEle(driver, documentversiontypelabel, "Document Type Version Label", test);
		highLightEle(driver, documentversiontypevalue, documentversiontypevalue.getText(), test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		highLightEle(driver, choosefileUpldFile, "Choose File Label", test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		highLightEle(driver, sourceDocumentMain, "Source Document", test);
		highLightEle(driver, choosefileUpldFile2, "Choose Source Document Label", test);
		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		highLightEle(driver, imortworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, imortworkflowvalue, imortworkflowvalue.getText(), test);
		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		highLightEle(driver, workflowdetailslabel, "WorkFlow Details Label", test);
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, noofreviewslabel, "No Of Reviews Label", test);
		highLightEle(driver, noofreviewsvalue, noofreviewsvalue.getText(), test);
		highLightEle(driver, noofapprovalslabel, "No Of Approvals Label", test);
		highLightEle(driver, noofapprovalsvalue, noofapprovalsvalue.getText(), test);
		highLightEle(driver, approversgrouplist, "Approvers Group List", test);
		highLightEle(driver, usergroupcodelabel, "User Group Code Label", test);
		highLightEle(driver, usernamerolelabel, "User Name & Role Label", test);
		highLightEle(driver, usernamerolevalue1, usernamerolevalue1.getText(), test);
		highLightEle(driver, usernamerolevalue2, usernamerolevalue2.getText(), test);
		highLightEle(driver, buttonclose, "Close button Label", test);
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		highLightEle(driver, importformat, "Import Format Label", test);
		highLightEle(driver, importformatvalue, importformatvalue.getText(), test);
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		highLightEle(driver, importformatclosebutton, "Import Format Close button", test);
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		highLightEle(driver, versionnumberlabel, "Version number Label", test);
		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);
		highLightEle(driver, effectivefromlabel, "labeleffectiveFromPublish", test);

		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		TimeUtil.shortWait();

		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, yesterdaybutton, "btnYesterday", test);
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, todaybutton, "btnToday", test);
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, labelReviewRequired, "label ReviewRequired", test);
		highLightEle(driver, reviewRequiredYESlabel, "label ReviewRequiredYes", test);
		highLightEle(driver, reviewRequiredNOlabel, "label ReviewRequiredNO", test);
		scrollToViewElement(iconCalReviewbeforePublish);
		highLightEle(driver, radio_Yes_ReviewRequiredPublish, "radio_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, radio_No_ReviewRequiredPublish, "radio_No_ReviewRequiredPublish", test);
		highLightEle(driver, labelReviewbefore, "labelReviewbefore", test);
		highLightEle(driver, textBoxReviewBfrPublish, "textBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		highLightEle(driver, reviewyesterdaybutton2, "btnYesterday", test);
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextMonth, "Click on NextMonth arrow button.",
				"<div><b>*</b> NextMonth arrow button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth arrow button.</div><div>* NextMonth date is selected.", "NextMonth arrow button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		highLightEle(driver, revisionchnagedetailslabel, "Revision Change Details Label", test);
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		highLightEle(driver, changecontrolnumberlabel, "Revision Change Details Label", test);
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Initiated along with Unique Code and Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();
		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode2 = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode2);
		setMainDocUniqueCode(initMainDocUniqueCode2 = mainDocUniqueCode2);
		System.out.println("initMainDocUniqueCode2=" + initMainDocUniqueCode2);
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button.", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");

	}

	public void ImportReg_100MBPDF_100MBWORD(HashMap<String, String> testData) throws IOException {

		int s = 0;
		int a = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(2);
			s = TextUtils.randomNumber(3);
			a = TextUtils.randomNumber(3);
		}
		setUniquecode(Uniquecode = testData.get("documentuniquecode") + s);
//		setUniquecode(Uniquecode = documenttitle + s);
		setAssociateUniquecode(AssociateUniquecode = testData.get("assdocumentucode") + a);
		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		highLightEle(driver, Importmenu, "Import Menu", test);
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, ImporRegistartionInitiationlabel, "Impor Registartion Initiation Label", test);
		highLightEle(driver, DocumentCategorylabel, "Document Category Label", test);
		highLightEle(driver, MainDocumentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, MainDocumentTypeRadiobutton, "Main Document Type Radiobutton", test);
		highLightEle(driver, AssociateDocumentTypelabel, "Associate DocumentType Label", test);
		highLightEle(driver, AssociateDocumentTypeRadiobutton, "Associate Document Type Radiobutton", test);
		highLightEle(driver, LabelMainDocumentType, "Label Main Document Type", test);
		// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------
		highLightEle(driver, AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.", test);
		click2(AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.",
				"<div><b>*</b> Main Document Type Add Item button should be clicked.</div><div><b>*</b> Main Document Type List window should be displayed.</div>",
				"Main Document Type Add Item button.</div><div><b>*</b> Main Document Type List window is displayed.</div>",
				"Main Document Type Add Item button");
//		highLightEle(driver, MainDocumentTypeListlabel, "Main DocumentType List label", test);
		highLightEle(driver, Searchrepositorysectionbutton, "Client serach button", test);
		if (searchtextboxdata.isDisplayed()) {
			sendKeys(searchtextboxdata, "Enter valid Main Document Type into ‘Search this Page’ search textbox.",
					testData.get("maindocumenttype"),
					"<div><b>*</b> Main Document Type should be entered and dispalyed into ‘Search this Page’ search textbox .</div>",
					"Main Document Type.</div>", "Search this page textbox");
		}

//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
		else {

			click2(Searchrepositorysectionbutton, "Click on 'Search this Page' icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search this page icon");

			sendKeys(searchtextboxdata, "Enter valid Main Document Type into ‘Search this Page’ search textbox.",
					testData.get("maindocumenttype"),
					"<div><b>*</b> Main Document Type should be entered and dispalyed into ‘Search this Page’ search textbox .</div>",
					"Main Document Type.</div>", "Search this page textbox");
		}
		TimeUtil.shortertWait();

		highLightEle(driver, advancedSearchRepoOrSection, "button TotalRecord", test);
		click2(advancedSearchRepoOrSection, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchRepoOrSection, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, CrossRepositoryOrSectionbutton, "Cross RepositorySection button", test);
		highLightEle(driver, searchbylabel, "Search By Label", test);
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, selectmaindocumenttype, "Main Document Type Label", test);
		highLightEle(driver, selectdescription1, "Description Label", test);
//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
//		sendText(searchtextbox, mainDocumentType, mainDocumentType);
		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		highLightEle(driver, findlabel, "Find Label", test);
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, selectdescription1, "Description Label", test);
		click2(selectdescription1, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Description into Find textbox.", testData.get("description"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown, "Search By Dropdown", test);
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");

//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, selectmaindocumenttype, "Main Document Type Label", test);
//		highLightEle(driver, selectdescription1, "Description Label", test);

//		highLightEle(driver, searchtextbox, "Search By Textbox", test);
//		sendText(searchtextbox, mainDocumentType, mainDocumentType);

		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		highLightEle(driver, findlabel, "Find Label", test);
		highLightEle(driver, findtextbox, "Find Textbox", test);
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		highLightEle(driver, recordslimitlabel, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton, "Apply button", test);
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		highLightEle(driver, documentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, documenttypedescriptionlabel, "Description Label", test);
		highLightEle(driver, documenttypevalue, documenttypevalue.getText(), test);
		click2(documenttypevalue, "Click on Main Document Type hyperlink.",
				"<div><b>*</b> Main Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Main Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Main Document Type value");
		highLightEle(driver, DocumentRepositoryList, "Document Repository List Label", test);
		TimeUtil.shortWait();
		highLightEle(driver, Searchthispageicon, "Client serach button", test);
//		click2(Searchthispageicon, "Click on 'Search this Page' icon.",
//				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//				"Search this page icon");
		TimeUtil.shortWait();
//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
//		sendKeys(searchthispagetextbox, "Enter valid Document Repository ID into ‘Search this Page’ textbox.",
//				findRepositorySection, "<div><b>*</b> Document Repository ID should be entered.</div>",
//				"Document Repository ID.</div>", "Search this page textbox");
		highLightEle(driver, advancedSearchicon, "button TotalRecord", test);
		click2(advancedSearchicon, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchicon, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
		highLightEle(driver, closeicon, "Cross RepositorySection button", test);

		highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By Dropdown", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentRepositoryID, "Document Repository ID Dropdown", test);
		highLightEle(driver, title, "Title label", test);
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, recordslimitfield, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, title, "Title label", test);
		click2(title, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		highLightEle(driver, recordslimitfield, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, dDSearchbyRepositoryOrSection, "Search By Dropdown", test);
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentRepositoryID, "Document Repository ID Dropdown", test);
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, repofindlabel, "Find Label", test);
		highLightEle(driver, repofindtextbox, "Find Textbox", test);
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.",
				"Valid Document Repository ID", "Find textbox");
		highLightEle(driver, limitrecordtextbox, "Records Limit Label", test);
		highLightEle(driver, limitrecordtextbox, "Record Limit Textbox", test);
		highLightEle(driver, labelapplybutton, "Apply button", test);
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, documentrepostoryid, "Document Repository Name", test);
		highLightEle(driver, repositorytitle, "Search By RepositorySection Dropdown", test);
		highLightEle(driver, selectrepository, selectrepository.getText(), test);
		click2(selectrepository, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		highLightEle(driver, labelSectionList, "Select List Label", test);
		highLightEle(driver, buttonCrossSecList, "Cross button at Section List", test);
		highLightEle(driver, labelSectionID, " Section ID Label", test);
		highLightEle(driver, labelSectionTitle, " Section Title Label", test);
		highLightEle(driver, sectionidvalue, sectionidvalue.getText(), test);
		highLightEle(driver, sectiontitleval, sectiontitleval.getText(), test);
		highLightEle(driver, sectionidvalue2, sectionidvalue2.getText(), test);
		highLightEle(driver, sectiontitleval2, sectiontitleval2.getText(), test);
		highLightEle(driver, sectionidvalue, sectionidvalue.getText(), test);
		highLightEle(driver, radioRepoOrSec, "Radio button", test);
		click2(radioRepoOrSec, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button should be enabled.</div>", "Section ID radio button");
		highLightEle(driver, buttonCancel, " Cancel button", test);
		highLightEle(driver, buttonAddSectionList, "Add button in Section List", test);
		click2(buttonAddSectionList, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, uniquecodedefinationlabel, "Unique code Defination Label", test);
		highLightEle(driver, uniquecodedefinationlabelvalue, uniquecodedefinationlabelvalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Unique Code Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.", Uniquecode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, "Document Title textbox", test);
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("documenttitle"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue, "Previous Document Number Textbox", test);
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.", Uniquecode,
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		JavascriptExecutor js1 = (JavascriptExecutor) driver;
		js1.executeScript("arguments[0].scrollIntoView();", documentversiontypevalue);
		highLightEle(driver, documentversiontypelabel, "Document Type Version Label", test);
		highLightEle(driver, documentversiontypevalue, documentversiontypevalue.getText(), test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		highLightEle(driver, choosefileUpldFile, "Choose File Label", test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		highLightEle(driver, sourceDocumentMain, "Source Document", test);
		highLightEle(driver, choosefileUpldFile2, "Choose Source Document Label", test);
		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		highLightEle(driver, imortworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, imortworkflowvalue, imortworkflowvalue.getText(), test);

		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		highLightEle(driver, workflowdetailslabel, "WorkFlow Details Label", test);
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, noofreviewslabel, "No Of Reviews Label", test);
		highLightEle(driver, noofreviewsvalue, noofreviewsvalue.getText(), test);
		highLightEle(driver, noofapprovalslabel, "No Of Approvals Label", test);
		highLightEle(driver, noofapprovalsvalue, noofapprovalsvalue.getText(), test);
		highLightEle(driver, approversgrouplist, "Approvers Group List", test);
		highLightEle(driver, usergroupcodelabel, "User Group Code Label", test);
		highLightEle(driver, usernamerolelabel, "User Name & Role Label", test);
		highLightEle(driver, usernamerolevalue1, usernamerolevalue1.getText(), test);
		highLightEle(driver, usernamerolevalue2, usernamerolevalue2.getText(), test);
		highLightEle(driver, buttonclose, "Close button Label", test);
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		highLightEle(driver, importformat, "Import Format Label", test);
		highLightEle(driver, importformatvalue, importformatvalue.getText(), test);
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		highLightEle(driver, importformatclosebutton, "Import Format Close button", test);
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		highLightEle(driver, versionnumberlabel, "Version number Label", test);
		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);
		highLightEle(driver, effectivefromlabel, "labeleffectiveFromPublish", test);
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		TimeUtil.shortWait();

		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, yesterdaybutton, "btnYesterday", test);
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, todaybutton, "btnToday", test);
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, labelReviewRequired, "label ReviewRequired", test);
		highLightEle(driver, reviewRequiredYESlabel, "label ReviewRequiredYes", test);
		highLightEle(driver, reviewRequiredNOlabel, "label ReviewRequiredNO", test);
		scrollToViewElement(iconCalReviewbeforePublish);
		highLightEle(driver, radio_Yes_ReviewRequiredPublish, "radio_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, radio_No_ReviewRequiredPublish, "radio_No_ReviewRequiredPublish", test);
		highLightEle(driver, labelReviewbefore, "labelReviewbefore", test);
		highLightEle(driver, textBoxReviewBfrPublish, "textBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		highLightEle(driver, reviewyesterdaybutton2, "btnYesterday", test);
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextMonth, "Click on NextMonth arrow button.",
				"<div><b>*</b> NextMonth arrow button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth arrow button.</div><div>* NextMonth date is selected.", "NextMonth arrow button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		highLightEle(driver, revisionchnagedetailslabel, "Revision Change Details Label", test);
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		highLightEle(driver, changecontrolnumberlabel, "Revision Change Details Label", test);
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();

		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		// .....................................................................................................................
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");
		switchToDefaultContent(driver);

//............................................// Annexure //..........................................................................................................................

		waitForElementVisibile(docsiQIcon);
		highLightEle(driver, docsiQIcon, "docsiQIcon", test);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		highLightEle(driver, docManagerMenu, "document Manager Menu", test);
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		highLightEle(driver, transMenu, "Transaction Menu", test);
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		highLightEle(driver, Importmenu, "Import Menu", test);
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		highLightEle(driver, ImporRegistartionInitiationlabel, "Impor Registartion Initiation Label", test);
		highLightEle(driver, DocumentCategorylabel, "Document Category Label", test);
		highLightEle(driver, MainDocumentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, MainDocumentTypeRadiobutton, "Main Document Type Radiobutton", test);
		highLightEle(driver, AssociateDocumentTypelabel, "Associate DocumentType Label", test);
		if (AssociateDocumentTypeRadiobutton.isDisplayed()) {
			click2(AssociateDocumentTypeRadiobutton, "Click on Associate Document radio button.",
					"<div><b>*</b> Associate Document radio button should be clicked.</div><div><b>*</b> Main Document field and Add Iteam button should be displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button should be displayed.</div>",
					"Associate Document radio button.</div><div><b>*</b> Main Document field and Add Iteam button is displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button is displayed.</div>",
					"Associate Document radio button");
		} else {
			click2(AssociateDocumentTypelabel, "Click on Associate Document radio button.",
					"<div><b>*</b> Associate Document radio button should be clicked.</div><div><b>*</b> Main Document field and Add Iteam button should be displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button should be displayed.</div>",
					"Associate Document radio button.</div><div><b>*</b> Main Document field and Add Iteam button is displayed.</div><div><b>*</b> Associate Document Type fiels and Add Item button is displayed.</div>",
					"Associate Document radio button");

		}
		highLightEle(driver, maindocumentlabel, "Main Document Label", test);
		highLightEle(driver, maindocumentaddbutton, "Main Document Add button", test);
		click2(maindocumentaddbutton, "Click on Main Document Add button.",
				"<div><b>*</b> Main Document Add button should be clicked.</div><div><b>*</b> Main Document(s) List window should be displayed.</div>",
				"Main Document Add button.</div>Main Document(s) List window is displayed.</div>",
				"Main Document Add button");
		highLightEle(driver, maindocumentslistlabel, maindocumentslistlabel.getText(), test);
		highLightEle(driver, maindocumentserchthispageicon, "Search this page icon", test);
		highLightEle(driver, maindocumentAdvancedsearchicon, "button TotalRecord", test);
		click2(maindocumentAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(maindocumentAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, maindocumentCloseicon, "Cross RepositorySection button", test);
		highLightEle(driver, searchbylabel1, "Search By Label", test);
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentuniquecodelabel1, "Document Unique Code Label", test);
		highLightEle(driver, documenttitlelabel1, "Document Title label", test);
		click2(documentuniquecodelabel1, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documenttitlelabel1, "Document Title label", test);
		click2(documenttitlelabel1, "Click on Documnt Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div>", "Document Title Option.</div>",
				"Document Title option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Title into the Find textbox.", testData.get("documenttitle"),
				"Document Title should be entered and displayed in a textbox.", "Document Title.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, searchbydropdown1, "Search By Dropdown", test);
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, searchtextbox, "Search By Textbox", test);
		highLightEle(driver, documentuniquecodelabel1, "Document Unique Code Label", test);
		click2(documentuniquecodelabel1, "Click on Documnt Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		highLightEle(driver, findlabel3, "Find Label", test);
		highLightEle(driver, findtextbox3, "Find Textbox", test);
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		highLightEle(driver, recordslimitlabel3, "Records Limit Label", test);
		highLightEle(driver, recordslimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, maindocumentttypeapplybutton1, "Apply button", test);
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, documentTypelabel, "Main Document Type Label", test);
		highLightEle(driver, documenttypedescriptionlabel, "Description Label", test);
		highLightEle(driver, documentuniquecodeandtitlevalue, documentuniquecodeandtitlevalue.getText(), test);
		highLightEle(driver, documentuniquecoderadiobutton, "Document Uniquecode Radio button", test);
		click2(documentuniquecoderadiobutton, "Click on Document Unique Code value radio button.",
				"<div><b>*</b> Document Unique Code value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Document Unique Code value radio button.</div><div><b>*</b> Add button is enabled.</div>",
				" Document Unique Code value radio button");
		highLightEle(driver, buttoncancel, "Cancel button", test);
		highLightEle(driver, buttonadd, "Add button", test);
		click2(buttonadd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Main Documents List window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Main Documents List window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, associatedocumenttype, "Associate Document Type Label", test);
		highLightEle(driver, associatedocumenttypeaddbutton, "Add button", test);
		click2(associatedocumenttypeaddbutton, "Click on Associate Document Type Add Item button.",
				"<div><b>*</b> Associate Document Type Add Item button should be clicked.</div><div><b>*</b> Associate Document Type List window should be displayed.</div>",
				"Associate Document Type Add Item button.</div><div><b>*</b> Associate Document Type List window is displayed.</div>",
				"Associate Document Type Add Item button");
		highLightEle(driver, associatedocumenttypelistlabel, "Asspciate Document Type List", test);
		highLightEle(driver, associatedocumenttypesearchthispage, "Searchthispage", test);

		if (associatedocumenttypesearchthispagetextbox.isDisplayed()) {

//		sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
			sendKeys(associatedocumenttypesearchthispagetextbox,
					"Enter valid Associate Document Type into the ‘Search this Page’ search textbox.",
					testData.get("Annexure"),
					"<div><b>*</b> Associate Document Type should be entered and dsiplayed in a ‘Search this Page’ search textbox.</div>",
					"Associate Document Type.</div>", "Search this page textbox");

		} else {

			click2(associatedocumenttypesearchthispage, "Click on 'Search this Page' icon.",
					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search this page icon");
			TimeUtil.shortWait();
			sendKeys(associatedocumenttypesearchthispagetextbox,
					"Enter valid Associate Document Type into the ‘Search this Page’ search textbox.",
					testData.get("Annexure"),
					"<div><b>*</b> Associate Document Type should be entered and dsiplayed in a ‘Search this Page’ search textbox.</div>",
					"Associate Document Type.</div>", "Search this page textbox");
		}

		highLightEle(driver, associatedocumenttypeAdvancedsearchicon, "button TotalRecord", test);
		click2(associatedocumenttypeAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(associatedocumenttypeAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		highLightEle(driver, associatedocumenttypecloseicon, "Cross RepositorySection button", test);
		highLightEle(driver, labelsearchby, "Search By Label", test);
		highLightEle(driver, dropdownsearchby, "Search By Dropdown", test);
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, dropdowntextboxsearchby, "Search By Textbox", test);
		highLightEle(driver, labelassociatedocumenttype, "Associate Document Type Label", test);
		highLightEle(driver, labeldescription, "Description Label", test);
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", testData.get("Annexure"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, labeldescription, "Description Label", test);
		click2(labeldescription, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Description into Find textbox.", testData.get("Annexure"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, dropdownsearchby, "Search By Dropdown", test);
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, labelassociatedocumenttype, "Associate Document Type Label", test);
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		highLightEle(driver, labelfind5, "Find Label", test);
		highLightEle(driver, findtextbox5, "Find Label Textbox", test);
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", testData.get("Annexure"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		highLightEle(driver, labelrecordlimit5, "Record Limit Label", test);
		highLightEle(driver, valuerecordlimit5, valuerecordlimit5.getText(), test);
		highLightEle(driver, applybutton, "Apply button", test);
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, labelassociatedocumenttype2, "Associate Document Type Label", test);
		highLightEle(driver, labelassociatedescription, "Description Label", test);
		highLightEle(driver, valueassociatedocumenttype2, valueassociatedocumenttype2.getText(), test);
		click2(valueassociatedocumenttype2, "Click on Associate Document Type hyperlink.",
				"<div><b>*</b> Associate Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Associate Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Associate Document Type hyperlink");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, repositorylistsearchbytextbox, repositorylistsearchbytextbox.getText(), test);
		highLightEle(driver, documentrepositoryidvalue, documentrepositoryidvalue.getText(), test);
		highLightEle(driver, documentrepositorytitle, "Title label", test);
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentrepositorytitle, "Title label", test);
		click2(documentrepositorytitle, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, repositorylistsearchbydropdown, repositorylistsearchbydropdown.getText(), test);
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		highLightEle(driver, documentrepositoryidvalue, documentrepositoryidvalue.getText(), test);
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		highLightEle(driver, findtextboxvalue, findtextboxvalue.getText(), test);
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		highLightEle(driver, assrecordlimitlabel, "Records Limit Label", test);
		highLightEle(driver, assrecordlimittextbox, "Record Limit Textbox", test);
		highLightEle(driver, buttonapply, "Clicking Apply button", test);
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, docrepolabel, "Document Repository Name", test);
		highLightEle(driver, titlelabel, "Search By RepositorySection Dropdown", test);
		// click(documentrepositoryidvalue, documentrepositoryidvalue.getText());
		highLightEle(driver, repositoryvalue, repositoryvalue.getText(), test);
		click2(repositoryvalue, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		highLightEle(driver, sectionlabel, sectionlabel.getText(), test);
		highLightEle(driver, sectionidandtitlelabel, sectionidandtitlelabel.getText(), test);
		highLightEle(driver, valuesectionid, valuesectionid.getText(), test);
		highLightEle(driver, sectionidradiobutton, sectionidradiobutton.getText(), test);
		click2(sectionidradiobutton, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button is enabled.</div>", "Section ID radio button");
		highLightEle(driver, sectioncancelbutton, sectioncancelbutton.getText(), test);
		highLightEle(driver, sectionaddbutton, sectionaddbutton.getText(), test);
		click2(sectionaddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Section list windown should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Section list windown is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		highLightEle(driver, uniquecodedefinationlabel, "Unique code Defination Label", test);
		highLightEle(driver, uniquecodedefinationlabelvalue, uniquecodedefinationlabelvalue.getText(), test);
		highLightEle(driver, documentuniquecodelabel, "Document Unique Code Label", test);
		highLightEle(driver, documentuniquecodevalue, documentuniquecodevalue.getText(), test);
		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.", AssociateUniquecode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");
		highLightEle(driver, documenttitlelabel, "Document Title Label", test);
		highLightEle(driver, documenttitlevalue, "Document Title textbox", test);
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("anndoctitle"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		highLightEle(driver, previousdocumentnumberlabel, "Previous Document Number Label", test);
		highLightEle(driver, previousdocumentnumbervalue, "Previous Document Number Textbox", test);
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.",
				testData.get("assdocumentucode"),
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		JavascriptExecutor js2 = (JavascriptExecutor) driver;
		js2.executeScript("arguments[0].scrollIntoView();", documentversiontypevalue);
		highLightEle(driver, documentversiontypelabel, "Document Type Version Label", test);
		highLightEle(driver, documentversiontypevalue, documentversiontypevalue.getText(), test);
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		highLightEle(driver, choosefileUpldFile, "Choose File Label", test);
		click2(choosefileUpldFile, "Click on Existing Document Choose File button.",
				"<div><b>*</b> Existing Document Choose File button should be clicked.</div><div><b>*</b> Required document should be uploaded from Local system.</div><div><b>*</b> Selected file should be displayed at Existing Document Field.</div><div><b>*</b> Once after selection of Existing Document, Import Registration initiation screen should be displayed along with Source Document (Only Word Doc.) Field.</div>",
				"Existing Document Choose File button.</div><div><b>*</b> Required document is uploaded from Local system.</div><div><b>*</b> Selected file is displayed at Existing Document Field.</div><div><b>*</b> Once after selection of Existing Document, Import Registration initiation screen is displayed along with Source Document (Only Word Doc.) Field.</div>",
				"Existing Document Choose File button");
		highLightEle(driver, lblExternalDoc, "External Document Label", test);
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
		highLightEle(driver, sourceDocumentMain, "Source Document", test);
		highLightEle(driver, choosefileUpldFile2, "Choose Source Document Label", test);
		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		highLightEle(driver, imortworkflowlabel, "Import Workflow Label", test);
		highLightEle(driver, imortworkflowvalue, imortworkflowvalue.getText(), test);
		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		highLightEle(driver, workflowdetailslabel, "WorkFlow Details Label", test);
		highLightEle(driver, closebutton, "Close button", test);
		highLightEle(driver, noofreviewslabel, "No Of Reviews Label", test);
		highLightEle(driver, noofreviewsvalue, noofreviewsvalue.getText(), test);
		highLightEle(driver, noofapprovalslabel, "No Of Approvals Label", test);
		highLightEle(driver, noofapprovalsvalue, noofapprovalsvalue.getText(), test);
		highLightEle(driver, approversgrouplist, "Approvers Group List", test);
		highLightEle(driver, usergroupcodelabel, "User Group Code Label", test);
		highLightEle(driver, usernamerolelabel, "User Name & Role Label", test);
		highLightEle(driver, usernamerolevalue1, usernamerolevalue1.getText(), test);
		highLightEle(driver, usernamerolevalue2, usernamerolevalue2.getText(), test);
		highLightEle(driver, buttonclose, "Close button Label", test);
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		highLightEle(driver, importformat, "Import Format Label", test);
		highLightEle(driver, importformatvalue, importformatvalue.getText(), test);
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		highLightEle(driver, importformatclosebutton, "Import Format Close button", test);
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		highLightEle(driver, versionnumberlabel, "Version number Label", test);
		highLightEle(driver, versionnumbervalue, versionnumbervalue.getText(), test);
		highLightEle(driver, effectivefromlabel, "labeleffectiveFromPublish", test);

		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		TimeUtil.shortWait();

		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, yesterdaybutton, "btnYesterday", test);
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, effectiveformcalendericon, "iconCalEffectiveFromPublish", test);
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		highLightEle(driver, todaybutton, "btnToday", test);
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		highLightEle(driver, effectivefromtextbox, "textBoxEffectiveFromPublish", test);
		highLightEle(driver, labelReviewRequired, "label ReviewRequired", test);
		highLightEle(driver, reviewRequiredYESlabel, "label ReviewRequiredYes", test);
		highLightEle(driver, reviewRequiredNOlabel, "label ReviewRequiredNO", test);
		scrollToViewElement(iconCalReviewbeforePublish);
		highLightEle(driver, radio_Yes_ReviewRequiredPublish, "radio_Yes_ReviewRequiredPublish", test);
		highLightEle(driver, radio_No_ReviewRequiredPublish, "radio_No_ReviewRequiredPublish", test);
		highLightEle(driver, labelReviewbefore, "labelReviewbefore", test);
		highLightEle(driver, textBoxReviewBfrPublish, "textBoxReviewBfrPublish", test);
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		highLightEle(driver, reviewyesterdaybutton2, "btnYesterday", test);
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);

		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextMonth, "Click on NextMonth arrow button.",
				"<div><b>*</b> NextMonth arrow button should be clicked.</div><div>* NextMonth date should be selected.",
				"NextMonth arrow button.</div><div>* NextMonth date is selected.", "NextMonth arrow button");
		click2(dateBeyondSRBfr, "Click on Review Before beyond date.",
				"<div><b>*</b> Review Before beyond date should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Review Before beyond date.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Review Before beyond date.");
		highLightEle(driver, iconCalReviewbeforePublish, "iconCalReviewbeforePublish", test);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		highLightEle(driver, revisionchnagedetailslabel, "Revision Change Details Label", test);
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		highLightEle(driver, changecontrolnumberlabel, "Revision Change Details Label", test);
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		highLightEle(driver, submitbutton, "Submit button", test);
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("320Initiatorpwd_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");

		click2(EsignProceed, "Click on Proceed button.",
				"<div><b>*</b> Proceed button should be clicked.</div><div><b>*</b> Confirmation Message should be displayed as Import Registration Initiated along with Unique Code and Done button.</div>",
				"Proceed button.</div><div><b>*</b> Confirmation Message is displayed as Import Registration Initiated Document Unique Code {Unique Code} along with Done button.</div>",
				"Proceed button");
		TimeUtil.mediumWait();
		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode2 = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode2);
		setMainDocUniqueCode(initMainDocUniqueCode2 = mainDocUniqueCode2);
		System.out.println("initMainDocUniqueCode2=" + initMainDocUniqueCode2);
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		highLightEle(driver, btnDonePopUpRevision, "Done button", test);
		click2(btnDonePopUpRevision, "Click on Done button.", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");

	}

}
