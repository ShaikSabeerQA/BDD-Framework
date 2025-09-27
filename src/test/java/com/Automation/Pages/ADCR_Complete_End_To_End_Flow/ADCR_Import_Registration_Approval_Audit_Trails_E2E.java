package com.Automation.Pages.ADCR_Complete_End_To_End_Flow;

import java.io.IOException;
import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Base.TestEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

public class ADCR_Import_Registration_Approval_Audit_Trails_E2E extends ActionEngine {
	// - main Document Code
	
	public static String mainUniqCode;
	public static String associateUniqCode;

	public static String initMainDocUniqueCode = "";
	public static String initMainDocUniqueCode2 = "";

	public static String mainDocUniqueCode;
	public static String mainDocUniqueCode2;

	public static String getMainDocUniqueCode() {

		return initMainDocUniqueCode;

	}

	public static void setMainDocUniqueCode(String mainDocUniqueCode) {// Mutator

		initMainDocUniqueCode = mainDocUniqueCode;

//	        System.out.println("=="+docTitleText);

	}

	public static String getMainDocUniqueCode2() {// Accessor

		return initMainDocUniqueCode2;

	}

	public static void setMainDocUniqueCode2(String mainDocUniqueCode2) {// Mutator

		initMainDocUniqueCode2 = mainDocUniqueCode2;

//	        System.out.println("=="+docTitleText);

	}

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

	@FindBy(xpath = "//div[@id='modalBody_Remarks']/descendant::tbody/tr[1]/td[1]/input")
	WebElement selectingTheFirstRadioButton;

	@FindBy(xpath = "//table[@id='ListTab']/tbody/tr[1]/td[1]")
	WebElement selectingDoc;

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
//		@FindBy(id = "//div[@id='MainDocListTab_filter']/label/child::input")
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

	@FindBy(xpath = "//tr[@class='odd']/child::td/a[@class='repcls']")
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
	@FindBy(xpath = "//label[@for='Import_MassUploadCode']")
	WebElement documentuniquecodelabel;

	@FindBy(id = "Import_MassUploadCode")
	WebElement documentuniquecodevalue;

	@FindBy(xpath = "//div[@id='title-frm']/child::label")
	WebElement labeldocumentuniquecode;

	@FindBy(xpath = "//div[@id='title-frm']/child::label/following-sibling::span")
	WebElement valuedocumentuniquecode;

	@FindBy(xpath = "//label[@for='Import_MassUploadDesc']")
	WebElement documenttitlelabel;

	@FindBy(id = "Import_MassUploadDesc")
	WebElement documenttitlevalue;

	@FindBy(xpath = "//div[@id='from-stack']/child::label")
	WebElement labeldocumenttitle;

	@FindBy(xpath = "//div[@id='from-stack']/child::label/following-sibling::span")
	WebElement valuedocumenttitlevalue;

	@FindBy(xpath = "//label[@for='Import_OldDocNo']")
	WebElement previousdocumentnumberlabel;

	@FindBy(id = "Import_OldDocNo")
	WebElement previousdocumentnumbervalue;

	@FindBy(xpath = "//div[@id='grid-stckdarg']/child::label")
	WebElement labelpreviousdocumentnumber;

	@FindBy(xpath = "//div[@id='grid-stckdarg']/child::label/following-sibling::span")
	WebElement valuepreviousdocumentnumbervalue;

	@FindBy(xpath = "//label[text()='Document Version Type']")
	WebElement documentversiontypelabel;

	@FindBy(xpath = "//label[@id='New']")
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

	@FindBy(xpath = "//label[@for='Import_VersionNumber']")
	WebElement versionnumberlabel;

	@FindBy(id = "Import_VersionNumber")
	WebElement versionnumbervalue;

	@FindBy(xpath = "//div[@id='cntrlcaliber-grp']/child::label")
	WebElement labelversionnumberlabel;

	@FindBy(xpath = "//div[@id='cntrlcaliber-grp']/child::label/following-sibling::span")
	WebElement valueversionnumbervalue;

	// label effective form
	@FindBy(xpath = "//label[@for='Import_EffectiveDate']")
	WebElement effectivefromlabel;

	// text box effective frome
	@FindBy(id = "Import_EffectiveDate_display")
	WebElement effectivefromtextbox;

	@FindBy(xpath = "//div[@id='ExtraFieldList-frm']/child::label/following-sibling::span")
	WebElement labeleffectivefrom;

	// text box effective frome
	@FindBy(xpath = "//div[@id='ExtraFieldList-frm']/child::label/following-sibling::span")
	WebElement valueeffectivefrom;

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

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li[text()='Today'])[1]")
	WebElement todaybutton;

	@FindBy(xpath = "(//div[@id='loadingBar']/following-sibling::div/div/ul/li/following-sibling::li[text()='Yesterday'])[1]")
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

	@FindBy(xpath = "//div[@id='control-froms']/child::label")
	WebElement labelchangecontrolnumberlabel;

	@FindBy(id = "Import_ChangeControlNumber")
	WebElement changecontrolnumbervalue;

	@FindBy(xpath = "//div[@id='control-froms']/child::label")
	WebElement labelchangecontrolnumber;

	@FindBy(xpath = "//div[@id='control-froms']/child::label/following-sibling::span")
	WebElement valuechangecontrolnumber;

	@FindBy(xpath = "(//input[@id='TrnClsJson']/parent::div/child::button)[2]")
	WebElement submitbutton;

	@FindBy(xpath = "//input[@id='AppClsJson']/parent::div/child::button")
	WebElement buttonsubmitbutton;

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

	@FindBy(xpath = "//a[@class='doctypcls']")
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

	@FindBy(xpath = "//a[@class='repcls']")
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

//.......................Import Approval//...............................................

	// my task element
	@FindBy(xpath = "//a[@class='sub-menu' and text()='Transactions']/following-sibling::ul/li/a[text()='My Tasks']")
	WebElement eleMyTask;

	// my task label
	@FindBy(xpath = "//span[text()='My Tasks']")
	WebElement labelMyTask;

	// label DocumentTasks
	@FindBy(xpath = "//span[text()='Document Tasks']")
	WebElement labelDocTasks;

	@FindBy(xpath = "//span[text()='Import Approval']")
	WebElement importapprovallabel;

	@FindBy(xpath = "//span[text()='Import']/parent::span")
	WebElement improtapprovaltaskslabel;

	@FindBy(xpath = "//span[text()='Import']/parent::div")
	WebElement label320improtapprovaltasks;

	@FindBy(xpath = "//label[text()='Search By']")
	WebElement labelSearchBy;

	// search by Drop down
	@FindBy(id = "select2-SearchType-container")
	WebElement dropdowndSearchBy;

	// drop down by Top 250 Records
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[1]")
	WebElement dropdowndAppTopRecords;

	// drop down by Doc. Unique Code
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[2]")
	WebElement dropdowndAppDocUniqCode;

	// drop down by Doc. Title
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[3]")
	WebElement dropdownAppDocTitle;

	// drop down by Initiated Between
	@FindBy(xpath = "//span[@class='select2-results']/child::ul/child::li[4]")
	WebElement dropdownAppInitiatedBetween;

	@FindBy(xpath = "//input[@id='SrhUniqueCode']")
	WebElement textboxuniqCode;// Document Unique Code

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//input[@id='SrhDescription']")
	WebElement textLikeDocTitle;

	// like text box
	// @FindBy(id = "SrhDescription")
	@FindBy(xpath = "//div[@id='FromDate_dateRangeSelector']/../preceding-sibling::div[1]/input")
	WebElement txtLike;

	// apply button
	@FindBy(xpath = "//button[text()='Apply' and @ id='displayBtn']")
	WebElement buttonApplyApp;

	@FindBy(id = "btnTtlRcrds")
	WebElement TotalRecordbutton;

	// total record count message
	@FindBy(className = "toast-message")
	WebElement totalRecordCountMessage;

	// Records count close button
	@FindBy(className = "toast-close-button")
	WebElement buttonRecordsCountClose;

	// records per page label
	@FindBy(xpath = "//label[text()='Records Per Page']")
	WebElement labelRecordsPerPage;

	// records per page text box
	@FindBy(id = "PageSize")
	WebElement textboxRecordPerPage;

	// label page no
	@FindBy(xpath = "//label[text()='Page No.']")
	WebElement labelpageNo;

	// text box page no
	@FindBy(id = "PageNo")
	WebElement textboxPageNo;

	@FindBy(id = "btnClientSearch")
	WebElement clientsearchbutton;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement textboxSearchThisPage;

	@FindBy(id = "btnAdvSearch")
	WebElement AdvancedSearchbutton;

	@FindBy(id = "btnClientSearch")
	WebElement Searchbutton;

	@FindBy(xpath = "//div[@class='input-group-btn calender-icon']")
	WebElement iconCalender;

	@FindBy(xpath = "//button[text()='Apply' and @class='applyBtn caliber-button-sm caliber-button-auto caliber-button-primary']")
	WebElement btnApplyCal;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[1]")
	WebElement documentUiquecodelabel;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr/child::td[1]")
	WebElement documentUiquecodevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[2]")
	WebElement versionnumebrlabel;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr/child::td[2]")
	WebElement versionnumebrvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[3]")
	WebElement documentTitlelabel;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr/child::td[3]")
	WebElement documentTitlevalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[4]")
	WebElement initiatedBylabel;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr/child::td[4]")
	WebElement initiatedByvalue;

	@FindBy(xpath = "//table[@id='ListTab']/thead/child::tr/child::th[5]")
	WebElement initiatedonlabel;

	@FindBy(xpath = "//table[@id='ListTab']/child::tbody/child::tr/child::td[5]")
	WebElement initiatedonvalue;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div/parent::div")
	WebElement importregistrationapprovallabel;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']")
	WebElement revisionolabel;

	@FindBy(xpath = "//div[@id='audit-rev-reg-main']/span[1]")
	WebElement labelrevision;

	@FindBy(xpath = "//div[@id='audit-rev-reg-main']/span[2]")
	WebElement vluerevision;

	@FindBy(xpath = "//span[@class='audit-revision-region-title']/following-sibling::span")
	WebElement registrationlabel;

	@FindBy(xpath = "//label[contains(text(),'Document Category')]")
	WebElement documentcategorylabel;

	@FindBy(xpath = "//label[contains(text(),'Document Category')]/following-sibling::span")
	WebElement documentcategoryvalue;

	@FindBy(xpath = "//div[@id='grid-grp']/child::label")
	WebElement repositorysectiondocumenttypelabel;

	@FindBy(xpath = "//div[@id='grid-grp']/child::span")
	WebElement repositorysectiondocumenttypevalue;

	@FindBy(xpath = "//label[contains(text(),'Main Document')]")
	WebElement labelmaindocument;

	@FindBy(xpath = "//label[contains(text(),'Main Document')]/following-sibling::span")
	WebElement valuemaindocument;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]")
	WebElement referencecodelabel;

	@FindBy(xpath = "//label[contains(text(),'Reference Code')]/following-sibling::span")
	WebElement referencecodevalue;

	@FindBy(xpath = "//div[@id='grid-stkgrp']/child::label")
	WebElement existingdocumentlabel;

	@FindBy(xpath = "//a[@id='viewCaption']")
	WebElement existingdocumentviewhyperlink;

	@FindBy(xpath = "//table[@class='table']/thead/child::tr/child::th[1]")
	WebElement documentlistlabel;

	@FindBy(xpath = "//table[@class='table']/tbody/child::tr/child::td/a")
	WebElement maindocumenthyperlink;

	@FindBy(xpath = "//div[@style='height:520px']/preceding-sibling::div/span[@id='PreviewCloseBtn']")
	WebElement btnCloseExternalDocAuditTrails;

	@FindBy(xpath = "//div[@id='ImpPopupClsBtnid']/span")
	WebElement closeExternalDocAuditTrailsbtn;

	@FindBy(xpath = "//label[contains(text(),'Source Document')]")
	WebElement sourcedocumentlabel;

	@FindBy(xpath = "//button[@id='sourcedownloadBtn']")
	WebElement sourcedocumentdownloadhyperlink;

	@FindBy(xpath = "//label[contains(text(),'Import WorkFlow')]")
	WebElement importworkflowlabel;

	@FindBy(xpath = "//button[@id='ImportWorkFlowDetBtn']")
	WebElement importworkflowvaluehyperlink;

	@FindBy(xpath = "//label[contains(text(),'Import Format')]")
	WebElement importformatlabel;

	@FindBy(xpath = "//a[@id='content-href']")
	WebElement importformatevaluehyperlink;

	@FindBy(xpath = "(//span[@id='PreviewCloseBtn'])[1]")
	WebElement importformateclosebutton;

	@FindBy(xpath = "//div[@id='ImpPopupClsBtnid']/child::span")
	WebElement importformatebuttonclose;

	@FindBy(xpath = "//label[contains(text(),'Version Number')]/following-sibling::span")
	WebElement versionnumebrvalue1;

	@FindBy(xpath = "//div[@id='cntrlcaliber-grp-vtype']/child::label/following-sibling::span")
	WebElement docversiontypevalue1;

	@FindBy(xpath = "//div[@id='cntrlcaliber-grp-vtype']/child::label")
	WebElement labeldocversiontype;

	@FindBy(xpath = "//div[@id='cntrlcaliber-grp-vtype']/child::label/following-sibling::span")
	WebElement valuedocversiontype;

	@FindBy(xpath = "//div[@id='ExtraFieldList-frm']/child::label/following-sibling::span")
	WebElement effectivefromvalue;

	@FindBy(xpath = "//div[@id='gridstack-frm']/child::label")
	WebElement reviewrequiredlabel;

	@FindBy(xpath = "//div[@id='gridstack-frm']/child::label/following-sibling::span")
	WebElement reviewrequiredvalue;

	@FindBy(xpath = "//div[@id='gridstack-frm']/child::label")
	WebElement labelreviewrequired;

	@FindBy(xpath = "//div[@id='gridstack-frm']/child::label/following-sibling::span")
	WebElement valuereviewrequired;

	@FindBy(xpath = "//div[@id='ReviewRequired-grp']/child::label")
	WebElement reviewbeforelabel;

	@FindBy(xpath = "//div[@id='ReviewRequired-grp']/child::label/following-sibling::span")
	WebElement reviewbeforevalue;

	@FindBy(xpath = "//div[@id='ReviewRequired-grp']/child::label")
	WebElement labelreviewbefore;

	@FindBy(xpath = "//div[@id='ReviewRequired-grp']/child::label/following-sibling::span")
	WebElement valuereviewbefore;

	@FindBy(xpath = "//div[@id='control-grdfrm']/child::label")
	WebElement revisionchangedetailslabel;

	@FindBy(xpath = "//div[@id='control-grdfrm']/child::label/following-sibling::span")
	WebElement revisionchangedetailsvalue;

	@FindBy(xpath = "//div[@id='control-grdfrm']/child::label")
	WebElement labelrevisionchangedetails;

	@FindBy(xpath = "//div[@id='control-grdfrm']/child::label/following-sibling::span")
	WebElement valuerevisionchangedetails;
//
	@FindBy(xpath = "//label[@for='Import_ChangeControlNumber']")
	WebElement changecontrolnumberlabel;

	@FindBy(id = "Import_ChangeControlNumber")
	WebElement changecontrlnumbervalue;

	@FindBy(xpath = "//div[@id='event-div1']/h6[@id='status_heading1']")
	WebElement finalstatusinitiatedlabel;

	@FindBy(xpath = "//span[@id='caliber-sub-title-2']")
	WebElement eventslabel;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='status-message-1-0']")
	WebElement initiatedlabel;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-name-1-0']")
	WebElement initiatedvalue;

	@FindBy(xpath = "//span[@id='roundcolor-1']/following-sibling::p[@id='approve-date-1-0']")
	WebElement initiateddate;

	@FindBy(xpath = "//span[@id='event-text-1-0']")
	WebElement remarksreasonslabel;

	@FindBy(xpath = "//span[@id='event-text-1-0']/following-sibling::p[@id='progress-reports-1-0']")
	WebElement remarksreasonsvalue;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[1]")
	WebElement noofapprovalrequiredlabel;

	@FindBy(xpath = "//div[@id='approve-status']/child::span[2]")
	WebElement noofapprovalcompletedlabel;

	@FindBy(xpath = "//label[@for='SelectedDecision']")
	WebElement labelDecision;

	// Approve Radio Button
	@FindBy(xpath = "//label[text()='Approve']")
	WebElement radiobuttonApprove;

	// Return Radio button
	@FindBy(xpath = "//input[@id='SelectedDecision_3']/..")
	WebElement radiobuttonReturn;

	// Drop Radio Button
	@FindBy(xpath = "//label[text()='Drop']")
	WebElement rdoDrop;

	// Reasons/Remarks label
	@FindBy(xpath = "//label[text()='Remarks/Reasons']")
	WebElement labelReasonsOrRemarks;

	// Text Box for Reasons/Remarks
	@FindBy(xpath = "//label[text()='Remarks/Reasons']/following-sibling::textarea")
	WebElement textboxResonsOrRemarks;

	// Add Hyper Link
	@FindBy(id = "btnModal_Remarks")
	WebElement linkAdd;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement labelStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "RemarksbtnClientSearch")
	WebElement buttonSearchIcon;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement textSearchBox;

	@FindBy(id = "Remarks_CloseBtn")
	WebElement buttonCloseApproval;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement labelResonsOrRemarksStandReasonsOrRemarks;

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement radiobuttonApproved;

	// Dropped label
	@FindBy(xpath = "//input[@data-ucode='Dropped']/..")
	WebElement lblDropped;

	@FindBy(xpath = "//input[@data-ucode='Approved']/..")
	WebElement labelapproved;

	@FindBy(xpath = "//input[@data-ucode='Approved']")
	WebElement approvedradiobutton;

	@FindBy(id = "Remarks_cancelBtn")
	WebElement buttonRemarksCancel;

	@FindBy(id = "Remarks_selectBtn")
	WebElement buttonAddRemarks;

	// ..................Auidt Trails//........................
	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]")
	WebElement auditTrails;

	@FindBy(xpath = "(//a[text()='Audit Trails'])[1]/following-sibling::ul/child::li/child::a[@id='DMS_Document Manager_Audit Trails_MENU0123']")
	WebElement importauditTrails;

	@FindBy(xpath = "//span[@id='ImpMnHdrTtlid']/parent::span")
	WebElement importauditTrailslabel;

	@FindBy(xpath = "//div[@id='ListTab_filter']/child::label/child::input")
	WebElement clientsearchbuttontextbox;

	@FindBy(xpath = "//span[@class='select2-results']/child::ul[@id='select2-SearchType-results']/li[2]")
	WebElement auditDocumentUniquecodelabl;

	@FindBy(xpath = "//span[@id='MainTitle']/parent::div")
	WebElement importaudittrailslabel;

	@FindBy(xpath = "//span[@class='popup-close-button']")
	WebElement importaudittrailsclosebutton;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main']/child::span)[1]")
	WebElement importaudittrailsrevisionnumber;

	@FindBy(xpath = "(//div[@class='audit-revision-region-main']/child::span)[2]")
	WebElement importaudittrailsregistrationnumber;

	// ............UploadDoc webelements//.............................
	@FindBy(xpath = "//input[@id='Import_ExternalFile']")
	WebElement externaldoc_Upload;

	@FindBy(xpath = "//input[@id='Import_SourceFile']")
	WebElement sourcefile_Upload;
//-----------------------------Import re-initiation--------------------------------------

	@FindBy(xpath = "//span[@title='Import Re-Initiation']")
	WebElement importReinitiation_menu;

	@FindBy(xpath = "//span[@id='btnClientSearch']")
	WebElement searchThiPgIcon_ImportReInitiation;

	@FindBy(xpath = "//input[@placeholder='Search This Page']")
	WebElement searchThiPgTxtBx_ImportReInitiation;

	@FindBy(xpath = "//span[@id='select2-SearchType-container']")
	WebElement searchByDD_ImportReInitiation;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[1]")
	WebElement topRecords250_ImportReInitiation;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[2]")
	WebElement docUniqCode_ImportReInitiation;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[3]")
	WebElement docTitle_ImportReInitiation;

	@FindBy(xpath = "//ul[@id='select2-SearchType-results']/li[4]")
	WebElement initiatedBtw_ImportReInitiation;

	@FindBy(xpath = "//button[@id='displayBtn']")
	WebElement applyButton_ImportReInitiation;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[1]")
	WebElement lblFinalStatusRe_initiate1;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[2]")
	WebElement lblFinalStatusRe_initiate2;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1']/../preceding-sibling::h6)[3]")
	WebElement lblFinalStatusRe_initiate3;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[1]")
	WebElement lblEventsRe_initiate;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[2]")
	WebElement lblEventsRe_initiate2;

	@FindBy(xpath = "(//span[@class='inline-block caliber-sub-title-1'])[3]")
	WebElement lblEventsRe_initiate3;
	// -----------------------------------initiated------------------------------------
	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]")
	WebElement lblInitiatedRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]")
	WebElement lblInitiatedRe_initiate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]")
	WebElement lblInitiatedRe_initiate3;

	// ----------------------------------initiator---------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[1]")
	WebElement lblinitiatorRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[1]")
	WebElement lblinitiatorRe_initiate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[1]")
	WebElement lblinitiatorRe_initiate3;
	// -------------------------------Date and
	// Time-----------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[2]")
	WebElement lblDate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[2]")
	WebElement lblDate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[2]")
	WebElement lblDate3;
	// -----------------------------lbl remarks
	// reasons-------------------------------------------

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::span")
	WebElement lblRemarks_ReasonsRe_initiate;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::span")
	WebElement lblRemarks_ReasonsRe_initiate2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::span")
	WebElement lblRemarks_ReasonsRe_initiate3;
	// ----------------------------------progress report--------------------------
	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[1]/following-sibling::p[3]")
	WebElement lblProgressReport1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[2]/following-sibling::p[3]")
	WebElement lblProgressReport2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Initiated'])[3]/following-sibling::p[3]")
	WebElement lblProgressReport3;

	// ------------------------------------------------------------------------
	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]")
	WebElement lblApproved_1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[1]")
	WebElement lblApproved_By1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[2]")
	WebElement lblTime_approved1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::span")
	WebElement lblRemarks_Approved1;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[1]/following-sibling::p[3]")
	WebElement lblsugg_approved;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]")
	WebElement lblApproved_2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[1]")
	WebElement lblApproved_By2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[2]")
	WebElement lblTime_approved2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::span")
	WebElement lblRemarks_Approved2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[2]/following-sibling::p[3]")
	WebElement lblsugg_approved2;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]")
	WebElement lblApproved_3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[1]")
	WebElement lblApproved_By3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[2]")
	WebElement lblTime_approved3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::span")
	WebElement lblRemarks_Approved3;

	@FindBy(xpath = "(//p[@class='status-message' and text()='Approved'])[3]/following-sibling::p[3]")
	WebElement lblsugg_approved3;

	@FindBy(xpath = "//div[@class='approve-status']/span[1]/span[1]")
	WebElement ApprovalRequiredValue;

	@FindBy(xpath = "//div[@class='approve-status']/span[2]/span[1]")
	WebElement ApprovalCompletedValue;

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']")
	WebElement lblReturned_auditTrails; // ruturned Label

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::p[1]")
	WebElement returned_By;// returned By skumar4

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::p[2]")
	WebElement returned_Date;

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::span")
	WebElement lblReturnedRemarks;

	@FindBy(xpath = "//p[@class='status-message' and text()='Returned']/following-sibling::p[3]")
	WebElement returnedRemarks;

	@FindBy(xpath = "//a[@id='btnModal_Import_Remarks']")
	WebElement addHyperlink_ImportReinitiation;

	// Standard Reasons/Remarks label
	@FindBy(xpath = "//span[text()='Standard Remarks/Reasons']")
	WebElement lblStandReasonsOrRemarks;

	// search Button in remarks
	@FindBy(id = "Import_RemarksbtnClientSearch")
	WebElement btnSearchIcon;

	// search text box
	@FindBy(xpath = "//div[@id='ListTabStd_filter']/label/input")
	WebElement txtSearchBox;

	// cross button in remarks
	@FindBy(id = "Import_Remarks_CloseBtn")
	WebElement btnClose;

	// lbl reasons/remarks in Standard Reasons/Remarks label
	@FindBy(xpath = "//th[text()='Remarks/Reasons']")
	WebElement lblResonsOrRemarksStandReasonsOrRemarks;

	// Re initiated label
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']")
	WebElement rdoReIntiated;

	// Re initiated radio button
	@FindBy(xpath = "//input[@data-ucode='Re-Initiated']/..")
	WebElement lblReIntiated;

	// Remarks cancel button
	@FindBy(id = "Import_Remarks_cancelBtn")
	WebElement btnRemarksCancel;

	// Remarks ADD button
	@FindBy(id = "Import_Remarks_selectBtn")
	WebElement btnAddRemarks;

	@FindBy(xpath = "//div[@id='ListTab_wrapper']/descendant::tbody/descendant::td[3]/span")
	WebElement documentTitleForSearch;

	public void ImportRegistration_Initiation_310V(HashMap<String, String> testData) throws IOException {

		int s = 0;
		int a = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(2);
			s = TextUtils.randomNumber(3);
			a = TextUtils.randomNumber(2);
		}
		setUniquecode(Uniquecode = testData.get("documentuniquecode") + s);
		setAssociateUniquecode(AssociateUniquecode = testData.get("assdocumentucode") + a);
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------
		click2(AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.",
				"<div><b>*</b> Main Document Type Add Item button should be clicked.</div><div><b>*</b> Main Document Type List window should be displayed.</div>",
				"Main Document Type Add Item button.</div><div><b>*</b> Main Document Type List window is displayed.</div>",
				"Main Document Type Add Item button");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click2(Searchrepositorysectionbutton, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		TimeUtil.shortWait();
		waitForElementVisibile(searchtextboxdata);
		sendKeys(searchtextboxdata, "Enter valid Main Document Type into ‘Search this Page’ search textbox.",
				testData.get("maindocumenttype"),
				"<div><b>*</b> Main Document Type should be entered and dispalyed into ‘Search this Page’ search textbox .</div>",
				"Main Document Type.</div>", "Search this page textbox");

		TimeUtil.shortertWait();

		click2(advancedSearchRepoOrSection, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchRepoOrSection, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		click2(selectdescription1, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		sendKeys(findtextbox, "Enter valid Description into Find textbox.", testData.get("description"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");


		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		click2(documenttypevalue, "Click on Main Document Type hyperlink.",
				"<div><b>*</b> Main Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Main Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Main Document Type value");
		TimeUtil.shortWait();
		TimeUtil.shortWait();
		click2(advancedSearchicon, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchicon, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(title, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		sendKeys(repofindtextbox, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.",
				"Valid Document Repository ID", "Find textbox");
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(selectrepository, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		click2(radioRepoOrSec, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button should be enabled.</div>", "Section ID radio button");
		click2(buttonAddSectionList, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.", Uniquecode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("documenttitle"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.", Uniquecode,
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		scrollToViewElement(documentversiontypevalue);
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
//		
//		
//		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		TimeUtil.shortWait();

		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		scrollToViewElement(iconCalReviewbeforePublish);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");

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
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " should be displayed as confirmation message.",
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " is displayed as confirmation message.");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd_320_YD"),
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " should be displayed as confirmation message.",
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " is displayed as confirmation message.");
		}
		TimeUtil.mediumWait();

		// esign1.e_Sign(ConfigsReader.getPropValue("pwdapprover"));

		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode);
		setMainDocUniqueCode(initMainDocUniqueCode = mainDocUniqueCode);
		System.out.println("initMainDocUniqueCode=" + initMainDocUniqueCode);
		mainUniqCode=initMainDocUniqueCode;
		// .....................................................................................................................
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		click2(btnDonePopUpRevision, "Click on Done button", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");
		switchToDefaultContent(driver);

		// ............................................// Annexure

		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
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
		click2(maindocumentaddbutton, "Click on Main Document Add button.",
				"<div><b>*</b> Main Document Add button should be clicked.</div><div><b>*</b> Main Document(s) List window should be displayed.</div>",
				"Main Document Add button.</div>Main Document(s) List window is displayed.</div>",
				"Main Document Add button");
		click2(maindocumentAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(maindocumentAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		click2(documentuniquecodelabel1, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		click2(documenttitlelabel1, "Click on Documnt Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div>", "Document Title Option.</div>",
				"Document Title option");
		sendKeys(findtextbox3, "Enter valid Document Title into the Find textbox.", testData.get("documenttitle"),
				"Document Title should be entered and displayed in a textbox.", "Document Title.</div>",
				"Find textbox");
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		click2(documentuniquecodelabel1, "Click on Documnt Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(documentuniquecoderadiobutton, "Click on Document Unique Code value radio button.",
				"<div><b>*</b> Document Unique Code value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Document Unique Code value radio button.</div><div><b>*</b> Add button is enabled.</div>",
				" Document Unique Code value radio button");
		click2(buttonadd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Main Documents List window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Main Documents List window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		click2(associatedocumenttypeaddbutton, "Click on Associate Document Type Add Item button.",
				"<div><b>*</b> Associate Document Type Add Item button should be clicked.</div><div><b>*</b> Associate Document Type List window should be displayed.</div>",
				"Associate Document Type Add Item button.</div><div><b>*</b> Associate Document Type List window is displayed.</div>",
				"Associate Document Type Add Item button");
		click2(associatedocumenttypesearchthispage, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		TimeUtil.shortWait();
		sendKeys(associatedocumenttypesearchthispagetextbox,
				"Enter valid Associate Document Type into the ‘Search this Page’ search textbox.",
				testData.get("Annexure"),
				"<div><b>*</b> Associate Document Type should be entered and dsiplayed in a ‘Search this Page’ search textbox.</div>",
				"Associate Document Type.</div>", "Search this page textbox");
		click2(associatedocumenttypeAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(associatedocumenttypeAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", ("Annexure"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		click2(labeldescription, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		sendKeys(findtextbox5, "Enter valid Description into Find textbox.", testData.get("Annexure"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", testData.get("Annexure"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(valueassociatedocumenttype2, "Click on Associate Document Type hyperlink.",
				"<div><b>*</b> Associate Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Associate Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Associate Document Type hyperlink");
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(documentrepositorytitle, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		sendKeys(findtextboxvalue, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(repositoryvalue, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		click2(sectionidradiobutton, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button is enabled.</div>", "Section ID radio button");
		click2(sectionaddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Section list windown should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Section list windown is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.", AssociateUniquecode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", AssociateUniquecode,
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.",
				testData.get("assdocumentucode"),
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		scrollToViewElement(documentversiontypevalue);
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
//		
//		
//		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		TimeUtil.shortWait();
		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		scrollToViewElement(radio_Yes_ReviewRequiredPublish);
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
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
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " should be displayed as confirmation message.",
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " is displayed as confirmation message.");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd_320_YD"),
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " should be displayed as confirmation message.",
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " is displayed as confirmation message.");
		}
		TimeUtil.mediumWait();
		// save unique code of confirmation text
		saveUniqueCode(driver, Confirmationtext);
		mainDocUniqueCode2 = ActionEngine.uniqueCode;
		System.out.println("main Document value data=" + mainDocUniqueCode2);
		setMainDocUniqueCode(initMainDocUniqueCode2 = mainDocUniqueCode2);
		System.out.println("initMainDocUniqueCode2=" + initMainDocUniqueCode2);
		associateUniqCode=initMainDocUniqueCode2;
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		click2(btnDonePopUpRevision, "Click on Done button.", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");
		TimeUtil.shortWait();

	}

	public void import_ReInitiation_310V(HashMap<String, String> testData) throws Throwable {
		int s = 0;
		
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(2);
			s = TextUtils.randomNumber(3);
//			a = TextUtils.randomNumber(2);
		}
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");
		
		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");
		click2(eleMyTask, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
		switchToBodyFrame(driver);
		click4(importReinitiation_menu, "<div><b>*</b> Import Re-initiation Tasks screen should be displayed.",
				"<div><b>*</b> Import Re-initiation Tasks screen is displayed.", "Import Re-initiation menu");
		click4(searchByDD_ImportReInitiation, CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(topRecords250_ImportReInitiation, "Click on Top250Recordsoption.",
				CommonStrings.Top250Records_AC.getValue(), CommonStrings.Top250Records_AR.getValue(),
				"Top 250 Records");
		click2(applyButton_ImportReInitiation, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		click4(searchByDD_ImportReInitiation, CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		
		click2(docUniqCode_ImportReInitiation, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked."
				+ "</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code option");
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.",
				mainUniqCode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		click2(applyButton_ImportReInitiation, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		String documentTitle = documentTitleForSearch.getText();
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		
		click2(searchByDD_ImportReInitiation, "Click on Search By Dropdown.",
				CommonStrings.ImportsearchByDropdown_AC.getValue(), CommonStrings.ImportsearchByDropdown_AR.getValue(),
				"Search By Dropdown");
		
		click2(docTitle_ImportReInitiation, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");
		sendKeys(textLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.", documentTitle,
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document Title Textbox");
		click2(applyButton_ImportReInitiation, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		click2(searchByDD_ImportReInitiation, "Click on Search By Dropdown.",
				CommonStrings.ImportsearchByDropdown_AC.getValue(), CommonStrings.ImportsearchByDropdown_AR.getValue(),
				"Search By Dropdown");
		click2(initiatedBtw_ImportReInitiation, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between");
		
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		
		click2(applyButton_ImportReInitiation, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		click4(searchByDD_ImportReInitiation, CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		
		click2(docUniqCode_ImportReInitiation, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code option");
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.",
				mainUniqCode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		click2(applyButton_ImportReInitiation, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click4(selectingDoc, "</div><div><b>*</b> Import Registration Re-initiation screen should be displayed.</div>",
				"</div><div><b>*</b> Import Registration Re-initiation screen is displayed.</div>",
				"Record displayed on search criteria");
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("documentTitle") + s,
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.",
				testData.get("previousVersionNum"),
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		scrollToViewElement(documentversiontypevalue);
		
		
		
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
//		
//		
//		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		
		
		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		
		
		
		
		
		
		
		
		
		
		
		
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		
		
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		
		
		
		
		
		
		
		scrollToViewElement(lblReturned_auditTrails);
		
		
		
		
		
		click4(addHyperlink_ImportReinitiation,
				"<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
				"<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>", "+Add hyperlink");
		click2(btnSearchIcon, "Click on Search This Page icon.",

				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search This Page icon");

		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					CommonStrings.reinitiation.getValue(),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click2(btnSearchIcon, "Click on Search This Page icon.",

					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search This Page icon");
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					CommonStrings.reinitiation.getValue(),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}

		click2(rdoReIntiated, "Click on Re-Initiated Radio button.",
				"<div><b>*</b> Re-Initiated Radio button should be clicked.</div>"
						+ "<div><b>*</b> Add button should be enabled.",
				"Re-Initiated Radio button.</div>" + "<div><b>*</b> Add button is enabled.",
				"Re-Initiated Radio button");
		click2(btnAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
						+ "<div><b>*</b> Import Registration Re-initiation screen should be displayed.</div>"
						+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Import Registration Re-initiation screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " should be displayed as confirmation message.",
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " is displayed as confirmation message.");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd_320_YD"),
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " should be displayed as confirmation message.",
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " is displayed as confirmation message.");
		}

		Confirmationmsg2(lblconfirmation, Confirmationtext);		
		
		click2(btnDonePopUpRevision, "Click on Done button", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");
		TimeUtil.shortWait();
// ......................................Annexure...............................................................................
//		switchToDefaultContent(driver);
		click4(searchByDD_ImportReInitiation, CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		
		click2(docUniqCode_ImportReInitiation, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code option");
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.",
				associateUniqCode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
		click2(applyButton_ImportReInitiation, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click4(selectingDoc, "</div><div><b>*</b> Import Registration Re-initiation screen should be displayed.</div>",
				"</div><div><b>*</b> Import Registration Re-initiation screen is displayed.</div>",
				"Record displayed on search criteria");
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.",
				testData.get("documentTitleAnnexure"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.",
				testData.get("previousVersionNum"),
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		scrollToViewElement(documentversiontypevalue);
		
		
		
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
//		
//		
//		FileUploadWithSendKeys(sourcefile_Upload, ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		
		

		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		
		
		
		
		
		
		
		
		
		
		
		
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		
		
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		
		
		
		
		
		
		
		scrollToViewElement(lblReturned_auditTrails);
		
		
		
		
		
		click4(addHyperlink_ImportReinitiation,
				"<div><b>*</b> Standard Remarks/Reasons window should be displayed.</div>",
				"<div><b>*</b> Standard Remarks/Reasons window is displayed.</div>", "+Add hyperlink");
		click2(btnSearchIcon, "Click on Search This Page icon.",

				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search This Page icon");

		if (txtSearchBox.isDisplayed()) {
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					CommonStrings.reinitiation.getValue(),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		} else {
			click2(btnSearchIcon, "Click on Search This Page icon.",

					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
					"Search This Page icon");
			sendKeys(txtSearchBox, "Enter valid data into the ‘Search This Page’ search textbox.",
					CommonStrings.reinitiation.getValue(),

					"<div><b>*</b> Entered data should be displayed in the 'Search This Page' search textbox.</div>",

					"Remarks/Reasons", "Remarks/Reasons");
		}

		click2(rdoReIntiated, "Click on Re-Initiated Radio button.",
				"<div><b>*</b> Re-Initiated Radio button should be clicked.</div>"
						+ "<div><b>*</b> Add button should be enabled.",
				"Re-Initiated Radio button.</div>" + "<div><b>*</b> Add button is enabled.",
				"Re-Initiated Radio button");
		click2(btnAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div>"
						+ "<div><b>*</b> Standard Remarks/Reasons window should be closed.</div>"
						+ "<div><b>*</b> Import Registration Re-initiation screen should be displayed.</div>"
						+ "<div><b>*</b> Selected data should be displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button." + "<div><b>*</b> Standard Remarks/Reasons window is closed.</div>"
						+ "<div><b>*</b> Import Registration Re-initiation screen is displayed.</div>"
						+ "<div><b>*</b> Selected data is displayed in the 'Remarks/Reasons' textbox.</div>",
				"Add button");
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("InitiatorPWD"),
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " should be displayed as confirmation message.",
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " is displayed as confirmation message.");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("Initiatorpwd_320_YD"),
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " should be displayed as confirmation message.",
					"Import Registration Initiated Document Unique Code:{Unique Code}"
							+ " is displayed as confirmation message.");
		}
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		
		click2(btnDonePopUpRevision, "Click on Done button", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");
		TimeUtil.shortWait();

	}

	public void import_Approval_310V(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "document Manager Menu");
		click2(transMenu, "Click On Transactions Menu.", CommonStrings.TransactionMenu_AC.getValue(),
				CommonStrings.TransactionMenu_AR.getValue(), "Transaction Menu");
		click2(eleMyTask, "Click on My Task Menu.", CommonStrings.MyTaskMenu_AC.getValue(),
				CommonStrings.MyTaskMenu_AR.getValue(), "My Task Menu");
		switchToBodyFrame(driver);
		click2(importapprovallabel, CommonStrings.ImportApprovalMenu_DC.getValue(),
				CommonStrings.ImportApprovalMenu_AC.getValue(), CommonStrings.ImportApprovalMenu_AR.getValue(),
				"Import Approval Menu");

		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
//		String uniquecode = ADCR_Import_Registration_Approval_Audit_Trails_E2E.mainDocUniqueCode;
		String uniquecode=mainUniqCode;
//			sendText(textboxSearchThisPage, "importannexure561-000", "uniquecode");
		sendKeys(textboxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into 'Search this Page' textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered.</div><div><b>*</b> Records should be displayed based onthe search criteria.</div>",
				"Unique Code.</div>", "Search this page textbox");
		click2(AdvancedSearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(AdvancedSearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdowndAppTopRecords, "Click on Top250Recordsoption.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdowndAppDocUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code option");
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
//			sendText(textboxuniqCode, "importannexure561-000", "uniquecode");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdownAppDocTitle, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");
//			sendText(textLikeDocTitle, docTitle, docTitle);
		sendKeys(textLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("docTitle"),
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document Title Textbox");
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdownAppInitiatedBetween, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between");
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdowndAppDocUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

		sendKeys(textboxuniqCode, "Enter valid Unique Code into 'Document Unique Code' textbox.", uniquecode + "",
				"Document Unique Code should be entered into 'Document Uniquecode' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");
		click2(documentUiquecodevalue, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");
		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
//		
//			
//			click2(sourcedocumentdownloadhyperlink, "Click on Source Document Download hyperlink.",
//					"<div><b>*</b> Source Document Download hyperlink should be cliked.</div><div><b>*</b> Source Document should be downloaded.</div>",
//					"Source Document Download hyperlink.</div><div><b>*</b> Source Document is downloaded.</div>",
//					"Source Document Download hyperlink");
		click2(importworkflowvaluehyperlink, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Close button");
		click2(importformatevaluehyperlink, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		click2(importformateclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Approval screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Approval screen is dispalyed.</div>",
				"Close(X) icon");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		scrollToViewElement(valueversionnumbervalue);
		scrollToViewElement(remarksreasonsvalue);
		scrollToViewElement(radiobuttonApprove);
		
		// Get the current test method name
		String methodName = TestEngine.getTestMethodName().toLowerCase();
		System.out.println(methodName);
		// Fetch the appropriate data based on the method name
		String actionData = "";
		if (methodName.contains("drop")) {
			actionData = CommonStrings.DROP_ACTION_LBL.getValue();
			click4(rdoDrop, "", "", "Drop Radio button");
		} else if (methodName.contains("return")) {
			actionData = CommonStrings.RETURN_ACTION_LBL.getValue();
			click4(radiobuttonReturn, "", "", "Return Radio button");
		} else if (methodName.contains("approve")) {
			actionData = CommonStrings.approvedSugg.getValue();
			click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
					CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		}

		
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		
		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into 'Search This Page' textbox.", actionData,
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
		TimeUtil.shortWait();
		click4(selectingTheFirstRadioButton, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", actionData + " Radio button");
		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>", "Add button");
		click2(buttonsubmitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();

		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
					"</div><div><b>*</b> Confirmation Message should be displayed"
							+ " as Import Registration Approved Document Unique Code {Unique Code} "
							+ "along with Done button.</div>",
					"</div><div><b>*</b> Confirmation Message is displayed as Import Registration Approved "
							+ "Document Unique Code {Unique Code} along with Done button.</div>");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("Approverpwd_320_YD"),
					"<div><b>*</b> Confirmation Message should be displayed as Import Registration"
							+ " Apprpved Document Unique Code {Unique Code} along with Done button.</div>",
					"<div><b>*</b> Confirmation Message is displayed as Import Registration Apprpved "
							+ "Document Unique Code {Unique Code} along with Done button.</div>");
		}

		TimeUtil.shortWait();
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>", "Done button");

		// ......................................... // Annexure
		// //.......................................................................................................

		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdowndAppDocUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		String assuniquecode = ADCR_Import_Registration_Approval_Audit_Trails_E2E.mainDocUniqueCode2;
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.",
				assuniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
//			sendText(textboxuniqCode, uniquecode, uniquecode);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		
		
		
		
		
		
		
		
		
		click2(documentUiquecodevalue, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		
		
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(btnCloseExternalDocAuditTrails, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
//		
//			
//			click2(sourcedocumentdownloadhyperlink, "Click on Source Document Download hyperlink.",
//					"<div><b>*</b> Source Document Download hyperlink should be cliked.</div><div><b>*</b> Source Document should be downloaded.</div>",
//					"Source Document Download hyperlink.</div><div><b>*</b> Source Document is downloaded.</div>",
//					"Source Document Download hyperlink");
		
		
		click2(importworkflowvaluehyperlink, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		
		
		
		
		
		
		
		
		
		
		
		
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Close button");
		
		
		click2(importformatevaluehyperlink, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		// driver.switchTo().frame(0);
		
		click2(importformateclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Approval screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Approval screen is dispalyed.</div>",
				"Close(X) icon");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		scrollToViewElement(valueversionnumbervalue);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		scrollToViewElement(remarksreasonsvalue);
		
		
		
		scrollToViewElement(radiobuttonApprove);
		
		
		
		

		// Get the current test method name
		// Fetch the appropriate data based on the method name
		if (methodName.contains("drop")) {
			actionData = CommonStrings.DROP_ACTION_LBL.getValue();
			click4(rdoDrop, "", "", "Drop Radio button");
		} else if (methodName.contains("return")) {
			actionData = CommonStrings.RETURN_ACTION_LBL.getValue();
			click4(radiobuttonReturn, "", "", "Return Radio button");
		} else if (methodName.contains("approve")) {
			actionData = CommonStrings.approvedSugg.getValue();
			click2(radiobuttonApprove, "Click on Approve radio button.", CommonStrings.ApproveRadiobutton_AC.getValue(),
					CommonStrings.ApproveRadiobutton_AR.getValue(), "Approve Radio button");
		}

		
		
		
		click2(linkAdd, "Click on +Add button.", CommonStrings.ApproverAddbutton_AC.getValue(),
				CommonStrings.ApproverAddbutton_AR.getValue(), "+Add hyperlink");
		
		
		
		
		
		
		click2(buttonSearchIcon, "Click on Search this page Icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");

		sendKeys(textSearchBox, "Enter valid Remarks/Reasons into 'Search This Page' textbox.", actionData,
				"<div><b>*</b> Remarks/Reasons should be entered and dispalyed in textbox.</div>",
				"Remarks/Reasons.</div>", "Search This Page Textbox");
		TimeUtil.shortWait();
		click4(selectingTheFirstRadioButton, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", actionData + " Radio button");
		
		
		click2(buttonAddRemarks, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>", "Add button");
		
		click2(buttonsubmitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup is displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		TimeUtil.mediumWait();
		TimeUtil.shortWait();
		if (driver.getCurrentUrl().contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {
			E_sign.e_Sign(ConfigsReader.getPropValue("ApproverPWD"),
					"</div><div><b>*</b> Confirmation Message should be displayed"
							+ " as Import Registration Approved Document Unique Code {Unique Code} "
							+ "along with Done button.</div>",
					"</div><div><b>*</b> Confirmation Message is displayed as Import Registration Approved "
							+ "Document Unique Code {Unique Code} along with Done button.</div>");
		} else {
			E_sign.e_Sign(ConfigsReader.getPropValue("Approverpwd_320_YD"),
					"<div><b>*</b> Confirmation Message should be displayed as Import Registration"
							+ " Apprpved Document Unique Code {Unique Code} along with Done button.</div>",
					"<div><b>*</b> Confirmation Message is displayed as Import Registration Apprpved "
							+ "Document Unique Code {Unique Code} along with Done button.</div>");
		}
		TimeUtil.shortWait();
		waitForElementVisibile(lblconfirmation);
		Confirmationmsg2(lblconfirmation, Confirmationtext);
		
		click2(btnDonePopUpRevision, "Click on Done button",
				"<div><b>*</b> Done button should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Done button.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>", "Done button");
		TimeUtil.shortWait();

	}

	// ..........................import Audit
	// Trails//...............................................

	public void import_audittrials_310V(HashMap<String, String> testData) throws Throwable {

		TimeUtil.shortWait();
		waitForElementVisibile(docsiQIcon);
		
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		
		click2(docManagerMenu, "Click on Document Manager Menu.",
				CommonStrings.DocumentManagerAuditTrailsmenu_AC.getValue(),
				CommonStrings.DocumentManagerAuditTrailsmenu_AR.getValue(), "document Manager Menu");

		scrollToViewElement(auditTrails);
		
		click2(auditTrails, "Click on Audit Trails Menu.",
				"Audit Trails Menu should be clicked.</div><div><b>*</b> List of Menus should be displayed.</div><div><b>*</b> Import Menu should be available.</div>",
				"Audit Trails Menu.</div><div><b>*</b> List of Menus is displayed.</div><div><b>*</b> Import Menu is available.</div>",
				"Audit Trails Menu");

		scrollToViewElement(importauditTrails);
		
		click2(importauditTrails, "Click on Import Audit Trails Menu.",
				"<div><b>*</b> Import Audit Trails Menu should be clicked.</div><div><b>*</b> Import Audit Trails screen should be displayed.</div>",
				"Import Audit Trails Menu.</div><div><b>*</b> Import Audit Trails screen is displayed.</div>",
				"Import Audit Trails Menu");
		switchToBodyFrame(driver);
		
		
		click2(clientsearchbutton, "Click on 'Search this Page' icon.", CommonStrings.ClientSearch_AC.getValue(),
				CommonStrings.ClientSearch_AR.getValue(), "Search this page icon");
		String uniquecode = ADCR_Import_Registration_Approval_Audit_Trails_E2E.mainDocUniqueCode;
//			sendText(textboxSearchThisPage, "importannexure561-000", "uniquecode");
		sendKeys(textboxSearchThisPage, "<div><b>*</b> Enter valid Unique Code into 'Search this Page' textbox.",
				uniquecode,
				"<div><b>*</b> Unique Code Should be entered.</div><div><b>*</b> Records should be displayed based onthe search criteria.</div>",
				"Unique Code.</div>", "Search this page textbox");

//		sendText(clientsearchbuttontextbox, uniquecode, uniquecode);
		
		click2(AdvancedSearchbutton, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search icon");
		click2(AdvancedSearchbutton, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_2AC.getValue(),
				CommonStrings.AdvanceSearch_2AR.getValue(), "Advanced Search icon");
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		
		
		
		
		
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		
		
		
		
		
		click2(dropdowndAppTopRecords, "Click on Top250Recordsoption.", CommonStrings.Top250Records_AC.getValue(),
				CommonStrings.Top250Records_AR.getValue(), "Top 250 Records");
		
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		
		click2(dropdowndAppDocUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code option");
		
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
//			sendText(textboxuniqCode, "importannexure561-000", "uniquecode");
		
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		
		click2(dropdownAppDocTitle, "Click on Document Title option.",
				"<div><b>*</b> Document Title option should be clicked </div>"
						+ "<div><b>*</b> Document Title textbox should be displayed.</div>",
				"Document Title option,</div><div><b>*</b> Document Title textbox is displayed.", "Document Title");
		
//			sendText(textLikeDocTitle, docTitle, docTitle);
		sendKeys(textLikeDocTitle, "Enter valid Document Title into 'Document Title' textbox.",
				testData.get("docTitle"),
				"Document Title should be entered into 'Document Title' textbox and it should be displayed in a textbox.",
				"Document Title.", "Document Title Textbox");
		
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		
		click2(dropdownAppInitiatedBetween, "Click on Initiated Between option.",
				CommonStrings.InitiatedBtw_AC.getValue(), CommonStrings.InitiatedBtw_AR.getValue(),
				"Initiated Between");
		
		click2(iconCalender, "Click on calender icon.", CommonStrings.InitiatedBtwCal_AC.getValue(),
				CommonStrings.InitiatedBtwCal_AR.getValue(), "Calender Icon");
		selectDateInitiatedBtwn(btnApplyCal);
		
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		click2(dropdowndAppDocUniqCode, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");
		

//			String uniquecode2 = Import_RegistrationInitiation.mainDocUniqueCode;
		sendKeys(textboxuniqCode, "Enter valid Unique Code into 'Document Unique Code' textbox.", uniquecode,
				"Document Unique Code should be entered into 'Document Uniquecode' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");

//			sendText(textboxuniqCode, "importannexure561-000", "uniquecode");
		
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");

		
		
//			
//			
		
		
		
		
		
		
		
		
		click2(documentUiquecodevalue, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");
		driver.switchTo().frame(0);
//		
		
		
		
		
		
		
		
		
		
		
//			
//			
		
		
		
		
		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		
		
		click2(maindocumenthyperlink, "Click on Main Document hyperLink.",
				"<div><b>*</b> Main Document hyperlink should be clicked.</div><div><b>*</b> Main Document Preview should be displayed.</div>",
				"Main Document hyperLink.</div><div><b>*</b> Main Document Preview is displayed.</div>",
				"Main Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(closeExternalDocAuditTrailsbtn, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		
//			
//			click2(sourcedocumentdownloadhyperlink, "Click on Source Document Download hyperlink.",
//					"<div><b>*</b> Source Document Download hyperlink should be cliked.</div><div><b>*</b> Source Document should be downloaded.</div>",
//					"Source Document Download hyperlink.</div><div><b>*</b> Source Document is downloaded.</div>",
//					"Source Document Download hyperlink");
		
		
		click2(importworkflowvaluehyperlink, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		
		
		
		
		
		
		
		
		
		
		
		
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Close button");
		
		
		click2(importformatevaluehyperlink, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		// driver.switchTo().frame(0);
		
		click2(importformatebuttonclose, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Approval screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Approval screen is dispalyed.</div>",
				"Close(X) icon");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		scrollToViewElement(versionnumebrvalue1);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		scrollToViewElement(remarksreasonsvalue);
		
		
		
		scrollToViewElement(importaudittrailslabel);
		
		click2(importaudittrailsclosebutton, "Click on Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Audit Trails screen is displayed.</div>", "Close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

//........................................// Annexure //...........................................................................................................................................................

		
		click2(dropdowndSearchBy, "Click on Search By Dropdown.", CommonStrings.ImportsearchByDropdown_AC.getValue(),
				CommonStrings.ImportsearchByDropdown_AR.getValue(), "Search By Dropdown");
		
		click2(auditDocumentUniquecodelabl, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique code option should be cliked.</div><div><b>*</b> Document Unique Code textbox should be displayed.</div>",
				"Document Unique code option.</div><div><b>*</b> Document Unique Code textbox is displayed.",
				"Document Unique Code");

//		String assuniquecode = ADCR_Import_Registration_Approval_Audit_Trails_E2E.mainDocUniqueCode2;
		String assuniquecode=associateUniqCode;
		sendKeys(textboxuniqCode, "Enter valid Document Unique Code into 'Document Unique Code' textbox.",
				assuniquecode,
				"Document Unique Code should be entered into 'Document Unique Code' textbox and it should be displayed in a textbox.",
				"Document Unique Code.", "Document Unique Code textbox");
//			sendText(textboxuniqCode, uniquecode, uniquecode);
		
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		
		
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				" Records Count Close icon");
		
		
//			
//			
		
		
		
		
		
		
		
		
		click2(documentUiquecodevalue, "Click on Document Unique Code value.",
				"<div><b>*</b> Document Unique Code value should be clicked.</div><div><b>*</b> Import Approval Tasks screen should be displayed.</div>",
				"Document Unique Code value.</div><div><b>*</b> Import Approval Tasks screen is displayed.</div>",
				"Document Unique Code value.");
		driver.switchTo().frame(0);
		
		
		
		
		
		
		
		
		
		
		
		
		
//			
//			
		
		
		
		
		click2(existingdocumentviewhyperlink, "Click on Existing Document 'View' hyperlink.",
				"<div><b>*</b> Existing Document 'View' hyperlink should be clicked.</div><div><b>*</b> Existing Documents preview should be displayed.</div>",
				"Existing Document 'View' hyperlink.</div><div><b>*</b> Existing Documents preview is displayed.</div>",
				"Exixting Document 'View' hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		driver.switchTo().frame(1);
		TimeUtil.shortWait();
		
		
		click2(maindocumenthyperlink, "Click on Associate Document hyperLink.",
				"<div><b>*</b> Associate Document hyperlink should be clicked.</div><div><b>*</b> Associate Document Preview should be displayed.</div>",
				"Associate Document hyperLink.</div><div><b>*</b> Associate Document Preview is displayed.</div>",
				"Associate Document hyperlink");
		TimeUtil.shortWait();
		scrollDownMethodUsingFor();
		scrollUpMethodUsingFor();
		TimeUtil.shortWait();
		driver.switchTo().parentFrame();
		TimeUtil.mediumWait();
		click2(closeExternalDocAuditTrailsbtn, "Click on Existing Document Preview close(X) button.",
				"<div><b>*</b> Existing Document Preview close(X) button should be clicked.</div><div><b>*</b> Preview should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Existing Document Preview close(X) button.</div><div><b>*</b> Preview is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Existing Document Preview close(X) button");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		
//			
//			click2(sourcedocumentdownloadhyperlink, "Click on Source Document Download hyperlink.",
//					"<div><b>*</b> Source Document Download hyperlink should be cliked.</div><div><b>*</b> Source Document should be downloaded.</div>",
//					"Source Document Download hyperlink.</div><div><b>*</b> Source Document is downloaded.</div>",
//					"Source Document Download hyperlink");
		
		
		click2(importworkflowvaluehyperlink, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		
		
		
		
		
		
		
		
		
		
		
		
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Approval screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Approval screen is displayed.</div>",
				"Close button");
		
		
		click2(importformatevaluehyperlink, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		driver.switchTo().parentFrame();
		// driver.switchTo().frame(0);
		
		click2(importformatebuttonclose, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Approval screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Approval screen is dispalyed.</div>",
				"Close(X) icon");
		TimeUtil.shortWait();
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);
		driver.switchTo().frame(0);
		scrollToViewElement(versionnumebrvalue1);
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		scrollToViewElement(remarksreasonsvalue);
		
		
		
		scrollToViewElement(importaudittrailslabel);
		
		click2(importaudittrailsclosebutton, "Click on Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Audit Trails screen should be displayed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Audit Trails screen is displayed.</div>", "Close(X) icon");
		switchToDefaultContent(driver);
		switchToBodyFrame(driver);

	}

	// 50MB document upload Flow

	public void upload50MB_ImportRegistration_Initiation_310V(HashMap<String, String> testData) throws IOException {

		int s = 0;
		int a = 0;
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(2);
			s = TextUtils.randomNumber(3);
			a = TextUtils.randomNumber(2);
		}
		setUniquecode(Uniquecode = testData.get("documentuniquecode") + s);
//			setUniquecode(Uniquecode = documenttitle + s);
		setAssociateUniquecode(AssociateUniquecode = testData.get("assdocumentucode") + a);
		waitForElementVisibile(docsiQIcon);
		
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		
		
		
		
		
		
		
		// -------------------------------------------------repository/section---------------------------------------------------------------------------------------------
		
		click2(AddItemrepositoryOrSectionlabel, "Click on Main Document Type Add Item button.",
				"<div><b>*</b> Main Document Type Add Item button should be clicked.</div><div><b>*</b> Main Document Type List window should be displayed.</div>",
				"Main Document Type Add Item button.</div><div><b>*</b> Main Document Type List window is displayed.</div>",
				"Main Document Type Add Item button");
		TimeUtil.shortWait();
//			
//		
		TimeUtil.shortWait();
		click2(Searchrepositorysectionbutton, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");

		sendKeys(searchtextboxdata, "Enter valid Main Document Type into ‘Search this Page’ search textbox.",
				testData.get("maindocumenttype"),
				"<div><b>*</b> Main Document Type should be entered and dispalyed into ‘Search this Page’ search textbox .</div>",
				"Main Document Type.</div>", "Search this page textbox");

		TimeUtil.shortertWait();

		
		click2(advancedSearchRepoOrSection, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchRepoOrSection, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		
		
		
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		
		
		
//			
//			sendText(searchtextbox, mainDocumentType, mainDocumentType);
		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		
		
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		
		
		
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		
		click2(selectdescription1, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		
		sendKeys(findtextbox, "Enter valid Description into Find textbox.", testData.get("description"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		
		
		
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(searchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Main Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");

//			
		
//			

//			
//			sendText(searchtextbox, mainDocumentType, mainDocumentType);

		click2(selectmaindocumenttype, "Click on Main Document Type option.",
				"<div><b>*</b> Main Document Type option should be clicked.</div>", "Main Document Type option.</div>",
				"Main Document Type Option");
		
		
		sendKeys(findtextbox, "Enter valid Main Document Type into Find textbox.", testData.get("maindocumenttype"),
				"Valid Main Document Type should be entered and displayed in a textbox.", "Main Document Type",
				"Find textbox");
		
		
		
		click2(maindocumentttypeapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		TimeUtil.mediumWait();
		
		
		
		click2(documenttypevalue, "Click on Main Document Type hyperlink.",
				"<div><b>*</b> Main Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Main Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Main Document Type value");
		
		TimeUtil.shortWait();
		
//			click2(Searchthispageicon, "Click on 'Search this Page' icon.",
//					CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
//					"Search this page icon");
		TimeUtil.shortWait();
//			sendText(textboxSearchThisPage, Uniquecode, Uniquecode);
//			sendKeys(searchthispagetextbox, "Enter valid Document Repository ID into ‘Search this Page’ textbox.",
//					findRepositorySection, "<div><b>*</b> Document Repository ID should be entered.</div>",
//					"Document Repository ID.</div>", "Search this page textbox");
		
		click2(advancedSearchicon, "Click on Advanced search icon.", CommonStrings.AdvanceSearch_AC.getValue(),
				CommonStrings.AdvanceSearch_AR.getValue(), "Advanced Search button");
		click2(advancedSearchicon, "Again Click on Advanced search icon.", CommonStrings.AdvanceSearch_3AC.getValue(),
				CommonStrings.AdvanceSearch_3AR.getValue(), "Advanced Search button");
		

		
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		
		
		
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		
		
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		
		
		
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		
		click2(title, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		
		
		sendKeys(repofindtextbox, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		
		
		
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(dDSearchbyRepositoryOrSection, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		
		click2(documentRepositoryID, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		
		
		sendKeys(repofindtextbox, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.",
				"Valid Document Repository ID", "Find textbox");
		
		
		
		click2(labelapplybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		
		
		click2(selectrepository, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		
		
		
		
		
		
		
		
		
		
		click2(radioRepoOrSec, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button should be enabled.</div>", "Section ID radio button");
		
		
		click2(buttonAddSectionList, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		
		
		
		
		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.", Uniquecode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");
		
		
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", testData.get("documenttitle"),
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		
		
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.", Uniquecode,
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		scrollToViewElement(documentversiontypevalue);
		
		
		
		
		FileUploadWithSendKeys(externaldoc_Upload, ConfigsReader.getPropValue("PDFUpload10Pages"));
//			uploadDocument(ConfigsReader.getPropValue("PDfUpload"));
		TimeUtil.shortWait();
//		
//		
//		click2(choosefileUpldFile2, "Click on Source Document (Only Word Doc.) Choose File button.",
//				"<div><b>*</b> Source Document (Only Word Doc.) Choose File button should be clicked.</div><div><b>*</b> Required Document should be uploaded from the local system.</div><div><b>*</b> Selected file should be displayed at Source Document (Only Word Doc.) Field.</div><div><b>*</b> Once after selection of Source Document (Only Word Doc.), Import Registration initiation screen should be displayed.</div>",
//				"Source Document (Only Word Doc.) Choose File button.</div><div><b>*</b>  Required Document is uploaded from the local system.</div><div><b>*</b> Selected file is displayed at Source Document (Only Word Doc.) Field.</div><div><b>*</b> Once after selection of Source Document (Only Word Doc.), Import Registration initiation screen is displayed.</div>",
//				"Existing Document Choose File button");
//		TimeUtil.mediumWait();
//		Runtime.getRuntime().exec(ConfigsReader.getPropValue("WordUpload400KB"));
		TimeUtil.shortWait();
		
		

		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		
		
		
		
		
		
		
		
		
		
		
		
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		
		
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		
		
		
		
		
		TimeUtil.shortWait();

		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		
		
		
		
		scrollToViewElement(iconCalReviewbeforePublish);
		
		
		
		
		
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		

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
		
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Revie Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		TimeUtil.shortWait();
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Initiatorpwd1_ST"),
				CommonStrings.esign_AC.getValue(), CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		TimeUtil.shortWait();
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
		
		click2(btnDonePopUpRevision, "Click on Done button", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");
		switchToDefaultContent(driver);

		// ............................................// Annexure
		// //..........................................................................................................................

		waitForElementVisibile(docsiQIcon);
		
		click2(docsiQIcon, "Click on docs-iq Icon.", CommonStrings.DocsIqIcon_AC.getValue(),
				CommonStrings.DocsIqIcon_AR.getValue(), "Docs-iq Icon");
		
		click2(docManagerMenu, "Click on Document Manager Menu.", CommonStrings.DocumentManagermenu_AC.getValue(),
				CommonStrings.DocumentManagermenu_AR.getValue(), "Document Manager Menu");
		
		click2(transMenu, "Click on Transactions Menu.", CommonStrings.TransactionImportMenu_AC.getValue(),
				CommonStrings.TransactionImportMenu_AR.getValue(), "Transaction Menu");
		
		click2(Importmenu, "Click on Import Menu.",
				"<div><b>*</b> Import Menu should be clicked.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Import Menu.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Import Menu");
		switchToBodyFrame(driver);
		
		
		
		
		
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
		
		
		click2(maindocumentaddbutton, "Click on Main Document Add button.",
				"<div><b>*</b> Main Document Add button should be clicked.</div><div><b>*</b> Main Document(s) List window should be displayed.</div>",
				"Main Document Add button.</div>Main Document(s) List window is displayed.</div>",
				"Main Document Add button");
		
		
		
		click2(maindocumentAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(maindocumentAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		
		
		
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		
		
		
		click2(documentuniquecodelabel1, "Click on Document Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		
		
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		
		
		
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		
		click2(documenttitlelabel1, "Click on Documnt Title option.",
				"<div><b>*</b> Document Title option should be clicked.</div>", "Document Title Option.</div>",
				"Document Title option");
		
		
		sendKeys(findtextbox3, "Enter valid Document Title into the Find textbox.", testData.get("documenttitle"),
				"Document Title should be entered and displayed in a textbox.", "Document Title.</div>",
				"Find textbox");
		
		
		
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(searchbydropdown1, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Unique Code' and 'Document Title' are displayed.</div>",
				"Search By Dropdown");
		
		
		click2(documentuniquecodelabel1, "Click on Documnt Unique Code option.",
				"<div><b>*</b> Document Unique Code option should be clicked.</div>",
				"Document Unique Code Option.</div>", "Document Unique Code option");
		
		
		sendKeys(findtextbox3, "Enter valid Document Unique Code into the Find textbox.", mainDocUniqueCode,
				"Document Unique Code should be entered and displayed in a textbox.", "Document Unique Code.</div>",
				"Find textbox");
		
		
		
		click2(maindocumentttypeapplybutton1, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		
		
		
		click2(documentuniquecoderadiobutton, "Click on Document Unique Code value radio button.",
				"<div><b>*</b> Document Unique Code value radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Document Unique Code value radio button.</div><div><b>*</b> Add button is enabled.</div>",
				" Document Unique Code value radio button");
		
		
		click2(buttonadd, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Main Documents List window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Main Documents List window is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		
		
		click2(associatedocumenttypeaddbutton, "Click on Associate Document Type Add Item button.",
				"<div><b>*</b> Associate Document Type Add Item button should be clicked.</div><div><b>*</b> Associate Document Type List window should be displayed.</div>",
				"Associate Document Type Add Item button.</div><div><b>*</b> Associate Document Type List window is displayed.</div>",
				"Associate Document Type Add Item button");
		
		
		click2(associatedocumenttypesearchthispage, "Click on 'Search this Page' icon.",
				CommonStrings.ClientSearch_AC.getValue(), CommonStrings.ClientSearch_AR.getValue(),
				"Search this page icon");
		TimeUtil.shortWait();
		sendKeys(associatedocumenttypesearchthispagetextbox,
				"Enter valid Associate Document Type into the ‘Search this Page’ search textbox.",
				testData.get("Annexure"),
				"<div><b>*</b> Associate Document Type should be entered and dsiplayed in a ‘Search this Page’ search textbox.</div>",
				"Associate Document Type.</div>", "Search this page textbox");
		
		click2(associatedocumenttypeAdvancedsearchicon, "Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_AC.getValue(), CommonStrings.AdvanceSearch_AR.getValue(),
				"Advanced Search button");
		click2(associatedocumenttypeAdvancedsearchicon, "Again Click on Advanced search icon.",
				CommonStrings.AdvanceSearch_3AC.getValue(), CommonStrings.AdvanceSearch_3AR.getValue(),
				"Advanced Search button");
		
		
		
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		
		
		
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		
		
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", ("Annexure"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		
		
		
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		
		click2(labeldescription, "Click on Description option.",
				"<div><b>*</b> Description option should be clicked.</div>", "Description option.</div>",
				"Description Option");
		
		
		sendKeys(findtextbox5, "Enter valid Description into Find textbox.", testData.get("Annexure"),
				"Valid Description should be entered and displayed in a textbox.", "Description", "Find textbox");
		
		
		
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(dropdownsearchby, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Associate Document Type' and 'Description' are displayed.</div>",
				"Search By Dropdown");
		
		click2(labelassociatedocumenttype, "Click on Associate Document Type option.",
				"<div><b>*</b> Associate Document Type option should be clicked.</div>",
				"Associate Document Type option.</div>", "Associate Document Type Option");
		
		
		sendKeys(findtextbox5, "Enter valid Associate Document Type into Find textbox.", testData.get("Annexure"),
				"Valid Associate Document Type should be entered and displayed in a textbox.",
				"Associate Document Type", "Find textbox");
		
		
		
		click2(applybutton, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		
		
		click2(valueassociatedocumenttype2, "Click on Associate Document Type hyperlink.",
				"<div><b>*</b> Associate Document Type hyperlink should be clicked.</div><div><b>*</b> Repository List window should be displayed.</div>",
				"Associate Document Type hyperlink.</div><div><b>*</b> Repository List window is displayed.</div>",
				"Associate Document Type hyperlink");
		
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		
		
		
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		
		
		
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		
		click2(documentrepositorytitle, "Click on Title option.", "<div><b>*</b> Title option should be clicked.</div>",
				"Title option.</div>", "Title Option");
		
		sendKeys(findtextboxvalue, "Enter valid Title into Find textbox.", testData.get("repotitle"),
				"Valid Title should be entered and displayed in a textbox.", "Title", "Find textbox");
		
		
		
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		click2(repositorylistsearchbydropdown, "Click on Search By Dropdown.",
				"<div><b>*</b> Search By Dropdown should be clicked.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' should be displayed.</div>",
				"Search By Dropdown.</div><div><b>*</b> Options to select 'Document Repository ID' and 'Title' are displayed.</div>",
				"Search By Dropdown");
		
		click2(documentrepositoryidvalue, "Click on Document Repository ID option.",
				"<div><b>*</b> Document Repository ID option should be clicked.</div>",
				"Document Repository ID option.</div>", "Document Repository ID Option");
		
		sendKeys(findtextboxvalue, "Enter valid Document Repository ID into Find textbox.",
				testData.get("findRepositorySection"),
				"Valid Document Repository ID should be entered and displayed in a textbox.", "Document Repository ID",
				"Find textbox");
		
		
		
		click2(buttonapply, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		
		
		// click(documentrepositoryidvalue, documentrepositoryidvalue.getText());
		
		click2(repositoryvalue, "Click on Document Repository ID.",
				"<div><b>*</b> Document Reporitory ID value should be clicked.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Reporitory ID value.</div><div><b>*</b> Section List window should be displayed.</div>",
				"Document Repository ID");
		
		
		
		
		click2(sectionidradiobutton, "Click on Section Id radio button.",
				"<div><b>*</b> Section ID radio button should be clicked.</div><div><b>*</b> Add button should be enabled.</div>",
				"Section ID button.</div><div><b>*</b> Add button is enabled.</div>", "Section ID radio button");
		
		
		click2(sectionaddbutton, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked.</div><div><b>*</b> Section list windown should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Add button.</div><div><b>*</b> Section list windown is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Add button");
		
		
		
		
		sendKeys(documentuniquecodevalue, "Enter valid data into Document Unique Code textbox.", AssociateUniquecode,
				"Valid data should be entered and displayed in a Document Unique Code textbox.", "Document Unique Code",
				"Document Unique Code textbox");
		
		
		sendKeys(documenttitlevalue, "Enter valid data into Document Title textbox.", AssociateUniquecode,
				"Valid data should be entered and displayed in a Document Title textbox.", "Document Title",
				"Document Title textbox");
		
		
		sendKeys(previousdocumentnumbervalue, "Enter valid data into the Previous Document Number textbox.",
				testData.get("assdocumentucode"),
				"Valid data should be entered and displayed in a Previous Document Number textbox.",
				"Previous Document Number", "Previous Document Number textbox");
		scrollToViewElement(documentversiontypevalue);

		

		TimeUtil.shortWait();
		
		
		click2(imortworkflowvalue, "Click on Import WorkFlow hyperlink.",
				"<div><b>*</b> Import WorkFlow hyperlink should be clicked.</div><div><b>*</b> Workflow Details window should be displayed.</div>",
				"Import WorkFlow hyperlink.</div><div><b>*</b> Workflow Details window is displayed.</div>",
				"Import WorkFlow hyperlink");
		
		
		
		
		
		
		
		
		
		
		
		
		click2(buttonclose, "Click on Workflow Details Close button.",
				"<div><b>*</b> Close button should be clicked.</div><div><b>*</b> Workflow Details window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be displayed.</div>",
				"Close button.</div><div><b>*</b> Workflow Details is closed.</div><div><b>*</b> Import Registration Initiation screen is displayed.</div>",
				"Close button");
		
		
		click2(importformatvalue, "Click on Import Format hyperlink.",
				"<div><b>*</b> Import Format hyperlink should be clicked.</div><div><b>*</b> Import Format preview window should be displayed.</div>",
				"Import Format hyperlink.</div><div><b>*</b> Import Format preview window is displayed.</div>",
				"Import Format hyperlink");
		TimeUtil.mediumWait();
		
		click2(importformatclosebutton, "Click Import Format Close(X) icon.",
				"<div><b>*</b> Close(X) icon should be clicked.</div><div><b>*</b> Import Format preview window should be closed.</div><div><b>*</b> Import Registration Initiation screen should be dispalyed.</div>",
				"Close(X) icon.</div><div><b>*</b> Import Format preview window is closed.</div><div><b>*</b> Import Registration Initiation screen is dispalyed.</div>",
				"Close(X) icon");
		
		
		
		
		
		TimeUtil.shortWait();
		click2(effectiveformcalendericon, "Click on effective from calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		
		click2(yesterdaybutton, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		
		click2(effectiveformcalendericon, "Click on Effective  From calender icon and select the date.",
				CommonStrings.iconCalEffectiveFromPublish_Ac.getValue(),
				CommonStrings.iconCalEffectiveFromPublish_AR.getValue(), "Effective From Calender Icon");
		
		click2(todaybutton, "Click on Today button.",
				"<div><b>*</b> Today button should be clicked.</div><div><b>*</b> Date should be selected.<div><div><b>*</b> Calender should be closed.",
				"Today button.</div><div><b>*</b> Date is selected.<div><div><b>*</b> Calender is closed.",
				"Today button");
		
		
		
		
		scrollToViewElement(radio_Yes_ReviewRequiredPublish);
		
		
		
		
		
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		
		click2(reviewyesterdaybutton2, "Click on Yesterday button.",
				"<div><b>*</b> Yesterday button should be clicked.</div><div><b>*</b> Date should be selected.</div><div><b>*</b> Calender should be closed.",
				"Yesterday button.</div><div><b>*</b> Date is selected.</div><div><b>*</b> Calender is closed.",
				"Yesterday button");
		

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
		
		click2(iconCalReviewbeforePublish, "Click on Review Before calender icon and select the date.",
				"<div><b>*</b> Review Before calender icon should be clicked.</div><div><b>*</b> Review Before calender should be displayed.</div>",
				"Review Before calender icon.</div><div><b>*</b> Review Before calender is displayed.</div>",
				"Review Before calender Icon");
		click2(nextDayDate, "Click on Nextday date.",
				"<div><b>*</b> Nextday date shouldbe clicked.</div><div><b>*</b> Nextday date should be selected</div><div><b>*</b> calender should be closed.</div>",
				"Nextday date</div><div><b>*</b> Nextday date is selected</div><div><b>*</b> calender is closed.</div>",
				"Nextday date");
		
		sendKeys(revisionchnagedetailsvalue, "Enter the valid data into Revision/Change Details textbox.",
				testData.get("revisionchangedetails"),
				"Valid data should be entered and displayed in Revision/Change Details textbox.",
				"Revision/Change Details", "Revision/Change Details textbox");
		
		sendKeys(changecontrolnumbervalue, "Enter valid data into Change Control Number textbox.",
				testData.get("changecontrolnumber"),
				"Valid data should be entered and displayed in a Change Control Number textbox.",
				"Change Control Number", "Change Control Number textbox");
		
		click2(submitbutton, "Click on Submit button",
				"<div><b>*</b> Submit button should be clicked.</div><div><b>*</b> e-sign popup should be displayed if configured.</div>",
				"Submit button.</div><div><b>*</b> e-sign popup should be displayed.</div>", "Submit button");
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), ConfigsReader.getPropValue("Initiatorpwd1_ST"),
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
		
		click2(btnDonePopUpRevision, "Click on Done button.", "<div><b>*</b> Done button should be clicked.</div>",
				"Done button.</div>", "Done button");
		TimeUtil.shortWait();

	}
}
