package com.Automation.configuration.pages.Document_Type_Configuration;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.Utils.TimeUtil;

public class DocumentTypeRegistration_With_0_Approval_320V extends ActionEngine {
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

	@FindBy(xpath = "//ul[@id='select2-DocumentType_VersionStart-results']/child::li")
	WebElement versionNumStratsFrom_option;

	@FindBy(xpath = "//label[@for='ToUserRbl_0']")
	WebElement isToConfigReq_OptionYes;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_DocStsChgWorkflow']")
	WebElement docstatChngWorkFlow_AddItemBtn;

	@FindBy(xpath = "//span[@id='DocumentType_DocStsChgWorkflowbtnClientSearch']")
	WebElement docstatChngWorkFlow_clientSearchBtn;

	@FindBy(xpath = "//span[@id='DocumentType_DocStsChgWorkflowbtnAdvSearch']")
	WebElement docstatChngWorkFlow_AdvancedSrchBtn;

	@FindBy(xpath = "//span[@id='select2-DocumentType_DocStsChgWorkflow_selectDdl-container']")
	WebElement docstatChngWorkFlow_dd;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_DocStsChgWorkflow_selectDdl-results']/li[1]")
	WebElement docstatChngWorkFlow_UniqCodedd;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_DocStsChgWorkflow_selectDdl-results']/li[2]")
	WebElement docstatChngWorkFlow_Titledd;

	@FindBy(xpath = "//input[@id='DocumentType_DocStsChgWorkflow_FindTxt']")
	WebElement docstatChngWorkFlow_FindTxtBx;

	@FindBy(id = "DocumentType_DocStsChgWorkflow_DisplayBtn")
	WebElement docstatChngWorkFlow_ApplyBtn;

	@FindBy(xpath = "//div[@id='DocumentType_DocStsChgWorkflowWorkflowListTab_wrapper']/descendant::tbody/child::tr[1]/child::td/child::input")
	WebElement workFlow_RadioBtn;

	@FindBy(xpath = "//button[@id='DocumentType_DocStsChgWorkflow_selectBtn']")
	WebElement addBtn_docstatChngWorkFlow;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_AssDocChgReqWorkflow']")
	WebElement addItemBtn_ADCRWrkFlw;

	@FindBy(id = "DocumentType_AssDocChgReqWorkflowbtnClientSearch")
	WebElement clientSearch_ADCRWrkFlw;

	@FindBy(xpath = "//div[@id='DocumentType_AssDocChgReqWorkflowWorkflowListTab_filter']/child::label/child::input[@placeholder='Search This Page']")
	WebElement searchThisPg_TxtBx_ADCRWrkFlw;

	@FindBy(xpath = "//div[@id='DocumentType_AssDocChgReqWorkflowWorkflowListTab_filter']/child::label/child::input")
	WebElement srchThisPg_ADCRWrkFlw;

	@FindBy(id = "DocumentType_AssDocChgReqWorkflowbtnAdvSearch")
	WebElement advancedSrch_ADCRWrkFlw;

	@FindBy(xpath = "//span[@id='select2-DocumentType_AssDocChgReqWorkflow_selectDdl-container']")
	WebElement searchDD_ADCRWrkFlw;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_AssDocChgReqWorkflow_selectDdl-results']/child::li[1]")
	WebElement uniqueCodeDD_ADCRWrkFlw;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_AssDocChgReqWorkflow_selectDdl-results']/child::li[2]")
	WebElement titleDD_ADCRWrkFlw;

	@FindBy(xpath = "//input[@id='DocumentType_AssDocChgReqWorkflow_FindTxt']")
	WebElement findTxtBx_ADCRWrkFlw;

	@FindBy(xpath = "//input[@id='DocumentType_AssDocChgReqWorkflow_DisplayBtn']")
	WebElement applyBtn_ADCRWrkFlw;

	@FindBy(xpath = "//button[@id='DocumentType_AssDocChgReqWorkflow_selectBtn']")
	WebElement addBtn_ADCRWrkFlw;

	@FindBy(xpath = "//input[@name='DocumentType.ReviewBFrAlertDur']")
	WebElement reviewBfrAlrt_txtBox;

	@FindBy(xpath = "//span[@id='select2-DocumentType_ReviewBFrAlertfreq-container']")
	WebElement selectDD_RBA;

	@FindBy(xpath = "//input[@class='select2-search__field']")
	WebElement selectTxtBox_RBA;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ReviewBFrAlertfreq-results']/child::li[1]")
	WebElement selectOption_RBA_CommonConfig;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_AutoDistPrintReqValidFreq-results']/child::li")
	WebElement selectOption_RBA;

//--------------------Preparation Request Configuration-----------------------------
	@FindBy(xpath = "//h6[text()='Preparation Request Configurations']")
	WebElement preparationRequestConfigurations_Btn;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_PreparationReqGrp']")
	WebElement addItemBtn_PRIncrgGrp;

	@FindBy(xpath = "//span[@id='DocumentType_PreparationReqGrpbtnClientSearch']")
	WebElement clienSrchBtn_PRIncrgGrp;

	@FindBy(xpath = "//div[@id='DocumentType_PreparationReqGrpUserDetListTab_filter']/child::label/child::input[@placeholder='Search This Page']")
	WebElement srchThisPg_PRIncrgGrp;

	@FindBy(xpath = "//span[@id='DocumentType_PreparationReqGrpbtnAdvSearch']")
	WebElement advancedSrch_PRIncrgGrp;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PreparationReqGrp_selectDdl-container']")
	WebElement searchDD_PRIncrgGrp;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PreparationReqGrp_selectDdl-results']/child::li[1]")
	WebElement uniqCodeDD_PRIncrgGrp;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PreparationReqGrp_selectDdl-results']/child::li[2]")
	WebElement nameDD_PRIncrgGrp;

	@FindBy(xpath = "//input[@id='DocumentType_PreparationReqGrp_FindTxt']")
	WebElement findTxtBx_PRIncrgGrp;

	@FindBy(xpath = "//input[@id='DocumentType_PreparationReqGrp_DisplayBtn']")
	WebElement applyBtn_PRIncrgGrp;

	@FindBy(xpath = "//button[@id='DocumentType_PreparationReqGrp_selectBtn']")
	WebElement addBtn_PRIncrgGrp;

	@FindBy(id = "btnModal_DocumentType_PreparationReqWorkflow")
	WebElement addItemBtn_PreparationRequestWorkFlow;

	@FindBy(id = "DocumentType_PreparationReqWorkflowbtnClientSearch")
	WebElement clientSrch_PreparationRequestWorkFlow;

	@FindBy(xpath = "//div[@id='DocumentType_PreparationReqWorkflowWorkflowListTab_filter']/child::label/child::input")
	WebElement srchThisPg_PreparationRequestWorkFlow;

	@FindBy(id = "DocumentType_PreparationReqWorkflowbtnAdvSearch")
	WebElement advacedSrch_PreparationRequestWorkFlow;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PreparationReqWorkflow_selectDdl-container']")
	WebElement serachDD_PreparationRequestWorkFlow;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PreparationReqWorkflow_selectDdl-results']/child::li[1]")
	WebElement uniqCodeDD_PreparationRequestWorkFlow;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PreparationReqWorkflow_selectDdl-results']/child::li[2]")
	WebElement titleDD_PreparationRequestWorkFlow;

	@FindBy(xpath = "//input[@id='DocumentType_PreparationReqWorkflow_FindTxt']")
	WebElement findTxtBx_PreparationRequestWorkFlow;

	@FindBy(id = "DocumentType_PreparationReqWorkflow_DisplayBtn")
	WebElement appltBtn_PreparationRequestWorkFlow;

	@FindBy(xpath = "//div[@id='DocumentType_PreparationReqWorkflowWorkflowListTab_wrapper']/descendant::tbody/child::tr[1]/td/input")
	WebElement radioBtn_PreparationRequestWorkFlow;

	@FindBy(id = "DocumentType_PreparationReqWorkflow_selectBtn")
	WebElement addBtn_PreparationRequestWorkFlow;

	@FindBy(xpath = "//input[@name='DocumentType.StdRvwDurpreq']")
	WebElement standDurationGapBtwn_PrepReq_PreparationInitiation;

	@FindBy(xpath = "//input[@id='PMRqdRBL_1']/following-sibling::label")
	WebElement productMasterRequired_No;

	@FindBy(xpath = "//input[@id='ChgCntNumRbl_0']/following-sibling::label") // yes
	WebElement chngHistRequired_yes;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_ChgCntNumFor']")
	WebElement chngCntrlNumAppFor_AdditemBtn;

	@FindBy(xpath = "//span[@id='DocumentType_ChgCntNumForbtnClientSearch']")
	WebElement clientSrch_chngCntrlNumAppFor;

	@FindBy(xpath = "//div[@id='DocumentType_ChgCntNumForquickSearch']/descendant::input")
	WebElement srchTxtBx_chngCntrlNumAppFor;

	@FindBy(xpath = "//div[@id='modalBody_DocumentType_ChgCntNumFor']/descendant::tbody/tr[1]/td[2]/button")
	WebElement addBtn_chngCntrlNumAppFor;

	@FindBy(xpath = "//button[@id='DocumentType_ChgCntNumFor_selectBtn']")
	WebElement addBtn2_chngCntrlNumAppFor;

	@FindBy(xpath = "//input[@id='ChgCntNumToBeAutoRbl_1']/following-sibling::label") // No
	WebElement assDocChngRqstNumSameAs_Main_No;

	@FindBy(xpath = "//input[@id='RemarksReqRbl_1']/following-sibling::label") // No
	WebElement remarksReasonsRequired_No;

	@FindBy(xpath = "//input[@id='FileattachRBL_1']/following-sibling::label") // No
	WebElement fileAttachmentRquAt_PR_No;

	@FindBy(xpath = "//input[@id='ExtFldReqRBL_1']/following-sibling::label") // No
	WebElement additionalFieldReqAT_PR_No;

//--------------------------Preparation Configuration---------------------------------------------------
	@FindBy(xpath = "//h6[text()='Preparation Configurations']")
	WebElement preparationConfiguration_Btn;

	@FindBy(id = "btnModal_DocumentType_PreparationGrp")
	WebElement preparationInchrgGrp_Additem;

	@FindBy(id = "DocumentType_PreparationGrpbtnClientSearch")
	WebElement clientSrch_PrepInchGrp;

	@FindBy(xpath = "//div[@id='DocumentType_PreparationGrpUserDetListTab_filter']/child::label/child::input")
	WebElement srchThisPG_PrepInchGrp;

	@FindBy(id = "DocumentType_PreparationGrpbtnAdvSearch")
	WebElement advancedSrch_PrepInchGrp;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PreparationGrp_selectDdl-container']")
	WebElement searchDD_PrepInchGrp;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PreparationGrp_selectDdl-results']/child::li[1]")
	WebElement uniqueCodeDD_PrepInchGrp;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PreparationGrp_selectDdl-results']/child::li[2]")
	WebElement nameDD_PrepInchGrp;

	@FindBy(id = "DocumentType_PreparationGrp_FindTxt")
	WebElement fintTxtBx_PrepInchGrp;

	@FindBy(id = "DocumentType_PreparationGrp_DisplayBtn")
	WebElement applyBtn_PrepInchGrp;

	@FindBy(id = "DocumentType_PreparationGrp_selectBtn")
	WebElement addBtn_PrepInchGrp;

	@FindBy(xpath = "//label[@for='PrepInitSameAsPreReqRbl_1']") // No
	WebElement prepReqInitiatorSamePrepInitiator_No;

	@FindBy(id = "btnModal_DocumentType_PreparationWorkflow")
	WebElement addItem_PrepWrkFlw;

	@FindBy(xpath = "//span[@id='DocumentType_PreparationWorkflowbtnClientSearch']")
	WebElement prepWrkFlw_clientSearchBtn;

	@FindBy(xpath = "//div[@id='DocumentType_PreparationWorkflowquickSearch']/descendant::input")
	WebElement prepWrkFlw_SearchThisPgTxtBx;

	@FindBy(xpath = "//span[@id='DocumentType_PreparationWorkflowbtnAdvSearch']")
	WebElement prepWrkFlw_AdvancedSrchBtn;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PreparationWorkflow_selectDdl-container']")
	WebElement prepWrkFlw_searchDD;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PreparationWorkflow_selectDdl-results']/li[1]")
	WebElement prepWrkFlw_UniqCodedd;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PreparationWorkflow_selectDdl-results']/li[2]")
	WebElement prepWrkFlw_Titledd;

	@FindBy(xpath = "//input[@id='DocumentType_PreparationWorkflow_FindTxt']")
	WebElement prepWrkFlw_FindTxtBx;

	@FindBy(id = "DocumentType_PreparationWorkflow_DisplayBtn")
	WebElement prepWrkFlw_ApplyBtn;

	@FindBy(xpath = "//div[@id='DocumentType_PreparationWorkflowWorkflowListTab_wrapper']/descendant::tbody/child::tr[1]/child::td/child::input")
	WebElement prepWrkFlw_workFlow_RadioBtn;

	@FindBy(xpath = "//button[@id='DocumentType_PreparationWorkflow_selectBtn']")
	WebElement addBtn_prepWrkFlw;

	@FindBy(xpath = "//input[@id='DocumentType_StdRvwDurprep']")
	WebElement standrdDurationBw_PreparationAndPublish;

	@FindBy(id = "btnModal_DocumentType_Format")
	WebElement addItemBtn_Format;

	@FindBy(id = "DocumentType_FormatbtnClientSearch")
	WebElement clientSrchBtn_Format;

	@FindBy(xpath = "//div[@id='DocumentType_Formatquick-search-div']/descendant::input")
	WebElement srchThisPg_Format;

	@FindBy(id = "DocumentType_FormatbtnAdvSearch")
	WebElement advancedSrch_Format;

	@FindBy(xpath = "//span[@id='select2-DocumentType_Format_selectDdl-container']")
	WebElement searchDD_Format;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_Format_selectDdl-results']/child::li[1]")
	WebElement templateIdDD_Format;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_Format_selectDdl-results']/child::li[2]")
	WebElement titleIdDD_Format;

	@FindBy(xpath = "//input[@id='DocumentType_Format_FindTxt']")
	WebElement findTxtBx_Format;

	@FindBy(id = "DocumentType_Format_DisplayBtn")
	WebElement applyBtn_Format;

	@FindBy(xpath = "//div[@id='modalBody_DocumentType_Format']/descendant::tbody/tr[1]/child::td/input")
	WebElement radioBtn_Format;

	@FindBy(id = "DocumentType_Format_selectBtn")
	WebElement addBtn_Format;

	@FindBy(xpath = "//input[@id='FirstPageFtReqRbl_1']/following-sibling::label") // No
	WebElement fristPagFormatReq_No;

	@FindBy(xpath = "//input[@id='LastPageFtReqRbl_1']/following-sibling::label")
	WebElement lastPageFormatReq_No;

	@FindBy(xpath = "//input[@id='RevFileUploadReqRbl_0']/following-sibling::label")
	WebElement browseOptionReq_Yes;

	@FindBy(xpath = "//input[@id='BSARBL_0']/following-sibling::label")
	WebElement businessAssATPrep_Yes;

	@FindBy(xpath = "//label[@for='RevisionChgDetReqRbl_1']")
	WebElement revisionChngDetailsReq_No;

	@FindBy(xpath = "//label[@for='MarginsReqAtPrepRbl_0']")
	WebElement margisReqAtPreap_Yes;

	@FindBy(xpath = "//label[@for='ReferenceDocReqRbl_1']")
	WebElement referenceDocReq_No;

	@FindBy(xpath = "//label[@for='ParentReferenceDocReqRbl_1']")
	WebElement parentRefRequATPrep_No;

	@FindBy(xpath = "//label[@for='FrontAppPageReqRbl_1']")
	WebElement frontApprovalPgRequired_No;

//--------------------------publish configurations--------------------------
	@FindBy(xpath = "//h6[text()='Publish Configurations']")
	WebElement publishConfigurations_Btn;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_PublishGrp']")
	WebElement addItem_PublishInchGrp;

	@FindBy(xpath = "//span[@id='DocumentType_PublishGrpbtnClientSearch']")
	WebElement clientSrch_PublishInchGrp;

	@FindBy(xpath = "//div[@id='DocumentType_PublishGrpquickSearch']/descendant::input")
	WebElement srchThisPg_PublishInchGrp;

	@FindBy(xpath = "//span[@id='DocumentType_PublishGrpbtnAdvSearch']")
	WebElement advancedSrch_PublishInchGrp;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PublishGrp_selectDdl-container']")
	WebElement searchDD_PublishInchGrp;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PublishGrp_selectDdl-results']/child::li[1]")
	WebElement uniqCodeDD_PublishInchGrp;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PublishGrp_selectDdl-results']/child::li[2]")
	WebElement nameDD_PublishInchGrp;

	@FindBy(xpath = "//input[@id='DocumentType_PublishGrp_FindTxt']")
	WebElement findTxtBx_PublishInchGrp;

	@FindBy(xpath = "//input[@id='DocumentType_PublishGrp_DisplayBtn']")
	WebElement applyBtn_PublishInchGrp;

	@FindBy(xpath = "//div[@id='DocumentType_PublishGrpUserDetListTab_wrapper']/descendant::tbody/tr[1]/td[1]/input")
	WebElement radioBtn_PublishInchGrp;

	@FindBy(xpath = "//div[@id='DocumentType_PublishGrpUserDetListTab_wrapper']/descendant::tbody/tr[1]/td[1]/input/following-sibling::a")
	WebElement hyperlink_PublishInchGrp;

	@FindBy(xpath = "//span[@id='UserGroupDetCloseBtn']")
	WebElement crossIcon_userList_PublishInchGrp;

	@FindBy(xpath = "//button[@id='DocumentType_PublishGrp_selectBtn']")
	WebElement addBtn_PublishInchGrp;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_PublishWrkflow']")
	WebElement addItemBtn_PublishWrkFlow;

	@FindBy(xpath = "//span[@id='DocumentType_PublishWrkflowbtnClientSearch']")
	WebElement clientSrch_PublishWrkFlow;

	@FindBy(xpath = "//div[@id='DocumentType_PublishWrkflowquickSearch']/descendant::input")
	WebElement srchThispg_PublishWrkFlow;

	@FindBy(xpath = "//span[@id='DocumentType_PublishWrkflowbtnAdvSearch']")
	WebElement advancedSrch_PublishWrkFlow;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PublishWrkflow_selectDdl-container']")
	WebElement searchDD_PublishWrkFlow;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PublishWrkflow_selectDdl-results']/child::li[1]")
	WebElement uniqCodeDD_PublishWrkFlow;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PublishWrkflow_selectDdl-results']/child::li[2]")
	WebElement titleDD_PublishWrkFlow;

	@FindBy(xpath = "//input[@id='DocumentType_PublishWrkflow_FindTxt']")
	WebElement findTxtBx_PublishWrkFlow;

	@FindBy(xpath = "//input[@id='DocumentType_PublishWrkflow_DisplayBtn']")
	WebElement applyBtn_PublishWrkFlow;

	@FindBy(xpath = "//div[@id='DocumentType_PublishWrkflowWorkflowListTab_wrapper']/descendant::tbody/tr[1]/td[1]/input")
	WebElement radioBtn_PublishWrkFlow;

	@FindBy(xpath = "//div[@id='DocumentType_PublishWrkflowWorkflowListTab_wrapper']/descendant::tbody/tr[1]/td[1]/input/following-sibling::a")
	WebElement hyperlink_PublishWrkFlow;

	@FindBy(xpath = "//span[@id='WorkFlowDetCloseBtn']")
	WebElement closeicon_WrkFlwDetails_PublishWrkFlow;

	@FindBy(xpath = "//button[@id='DocumentType_PublishWrkflow_selectBtn']")
	WebElement addBtn_PublishWrkFlow;

	@FindBy(xpath = "//label[@for='AutoDistReqRBL_0']")
	WebElement autoDist_Yes;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_AutoDistPrintType']") // (PTAFAD-PrintTypesAllowForAutoDistribution)
	WebElement addItemBtn_PTAFAD;

	@FindBy(xpath = "//span[@id='DocumentType_AutoDistPrintTypebtnClientSearch']")
	WebElement clientSerch_PTAFAD;

	@FindBy(xpath = "//div[@id='DocumentType_AutoDistPrintTypequickSearch']/descendant::input")
	WebElement srchThisPg_PTAFAD;

	@FindBy(xpath = "//span[@id='DocumentType_AutoDistPrintTypebtnAdvSearch']")
	WebElement advancedSrch_PTAFAD;

	@FindBy(xpath = "//span[@id='select2-DocumentType_AutoDistPrintType_selectDdl-container']")
	WebElement searchDD_PTAFAD;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_AutoDistPrintType_selectDdl-results']/li[1]")
	WebElement printTypeDD_PTAFAD;

	@FindBy(xpath = "//input[@id='DocumentType_AutoDistPrintType_FindTxt']")
	WebElement findTxtBx_PTAFAD;

	@FindBy(xpath = "//input[@id='DocumentType_AutoDistPrintType_DisplayBtn']")
	WebElement applyBtn_PTAFAD;

	@FindBy(xpath = "//div[@id='modalBody_DocumentType_AutoDistPrintType']/descendant::tbody/tr[1]/td/input")
	WebElement radioBtn_PTAFAD;

	@FindBy(xpath = "//button[@id='DocumentType_AutoDistPrintType_selectBtn']")
	WebElement addBtn_PTAFAD;

	@FindBy(xpath = "//input[@id='DocumentType_AutoDistPrintReqValidDur']")
	WebElement printReqValidForAuto_TextBx;

	@FindBy(xpath = "//span[@id='select2-DocumentType_AutoDistPrintReqValidFreq-container']")
	WebElement selectDD_printReqValidForAuto;

	@FindBy(xpath = "//span[@class='select2-dropdown select2-dropdown--above']/descendant::input")
	WebElement srchBx_printReqValidForAuto;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_AutoDistPrintReqValidFreq-results']/child::li")
	WebElement option_printReqValidForAuto;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_AutoDistWrkflow']")
	WebElement addItemBtn_AutoDistWF;

	@FindBy(xpath = "//span[@id='DocumentType_AutoDistWrkflowbtnClientSearch']")
	WebElement clientSerch_AutoDistWF;

	@FindBy(xpath = "//div[@id='DocumentType_AutoDistWrkflowquickSearch']/descendant::input")
	WebElement srchThisPg_AutoDistWF;

	@FindBy(xpath = "//span[@id='DocumentType_AutoDistWrkflowbtnAdvSearch']")
	WebElement advancedSrch_AutoDistWF;

	@FindBy(xpath = "//span[@id='select2-DocumentType_AutoDistWrkflow_selectDdl-container']")
	WebElement searchDD_AutoDistWF;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_AutoDistWrkflow_selectDdl-results']/child::li[1]")
	WebElement uniqCode_AutoDistWF;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_AutoDistWrkflow_selectDdl-results']/child::li[2]")
	WebElement title_AutoDistWF;

	@FindBy(xpath = "//input[@id='DocumentType_AutoDistWrkflow_FindTxt']")
	WebElement findTxtBx_AutoDistWF;

	@FindBy(xpath = "//input[@id='DocumentType_AutoDistWrkflow_DisplayBtn']")
	WebElement applyBtn_AutoDistWF;

	@FindBy(xpath = "//div[@id='DocumentType_AutoDistWrkflowWorkflowListTab_wrapper']/descendant::tbody/tr[1]/td/input/following-sibling::a")
	WebElement hyperlink_AutoDistWF;

	@FindBy(xpath = "//span[@id='WorkFlowDetCloseBtn']")
	WebElement closeIcon_WrkFlw_AutoDistWF;

	@FindBy(xpath = "//div[@id='DocumentType_AutoDistWrkflowWorkflowListTab_wrapper']/descendant::tbody/tr[1]/td/input")
	WebElement radioBtn_AutoDistWF;

	@FindBy(xpath = "//button[@id='DocumentType_AutoDistWrkflow_selectBtn']")
	WebElement addBtn__AutoDistWF;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_AutoDistGrp']")
	WebElement addItemBtn_PrintGrpForAutoDist;

	@FindBy(xpath = "//div[@id='DocumentType_AutoDistGrpquickSearch']/descendant::input")
	WebElement srchThisPg_PrintGrpForAutoDist;

	@FindBy(xpath = "//span[@id='DocumentType_AutoDistGrpbtnClientSearch']")
	WebElement clienrSrchBtn_PrintGrpForAutoDist;

	@FindBy(xpath = "//span[@id='select2-DocumentType_AutoDistGrp_selectDdl-container']")
	WebElement searchDD_PrintGrpForAutoDist;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_AutoDistGrp_selectDdl-results']/child::li[1]")
	WebElement uniqCode_PrintGrpForAutoDist;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_AutoDistGrp_selectDdl-results']/child::li[2]")
	WebElement name_PrintGrpForAutoDist;

	@FindBy(xpath = "//input[@id='DocumentType_AutoDistGrp_FindTxt']")
	WebElement findTxtBx_PrintGrpForAutoDist;

	@FindBy(xpath = "//input[@id='DocumentType_AutoDistGrp_DisplayBtn']")
	WebElement applyBtn_PrintGrpForAutoDist;

	@FindBy(xpath = "//div[@id='DocumentType_AutoDistGrpUserDetListTab_wrapper']/descendant::tbody/tr[1]/td/input")
	WebElement radioBtn_PrintGrpForAutoDist;

	@FindBy(xpath = "//div[@id='DocumentType_AutoDistGrpUserDetListTab_wrapper']/descendant::tbody/tr[1]/td/input/following-sibling::a")
	WebElement hyperlink_PrintGrpForAutoDist;

	@FindBy(xpath = "//span[@id='UserGroupDetCloseBtn']")
	WebElement closeIcon_Userlist_PrintGrpForAutoDist;

	@FindBy(xpath = "//button[@id='DocumentType_AutoDistGrp_selectBtn']")
	WebElement addBtn_PrintGrpForAutoDist;

	@FindBy(xpath = "//label[@for='StdReviewDurReqRBL_0']")
	WebElement standrdRvwDurReqired_Yes;

	@FindBy(xpath = "//input[@id='DocumentType_StdReviewDur']")
	WebElement standrdRvwDur_Date;

	@FindBy(xpath = "//input[@id='DocumentType_StdReviewCalDur']")
	WebElement standrdRvwDur_MinusDateTxtBx;

	@FindBy(xpath = "//span[@id='select2-DocumentType_StdReviewDurFreq-container']")
	WebElement standrdRvwDur_DD;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement standrdRvwDur_textBox;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_StdReviewDurFreq-results']/child::li")
	WebElement standrdRvwDur_Option;

	@FindBy(xpath = "//input[@id='AssDocEffDateSameAsMainDocRBL_1']/following-sibling::label")
	WebElement assDocEffDateSameAsMainDoc_No;

	@FindBy(xpath = "//input[@id='AssDocRvwDateSameAsMainDocRBL_1']/following-sibling::label")
	WebElement assDocRvwDateSameAsMainDoc_No;

	@FindBy(xpath = "//input[@id='AssDocKeywrdsSameAsMainDoc_1']/following-sibling::label")
	WebElement assDocKeywrdsSameAsMainDoc_No;

	@FindBy(xpath = "//input[@id='DocumentTransferReq_1']/following-sibling::label")
	WebElement DocumentTransferReq_No;

//------------------------import configurations-----------------------------------------------------
	@FindBy(xpath = "//h6[text()='Import Configurations']")
	WebElement importConfigurations_Btn;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_ImpGrp']")
	WebElement addItemBtn_ImpInchGrp;

	@FindBy(xpath = "//span[@id='DocumentType_ImpGrpbtnClientSearch']")
	WebElement clientSrch_ImpInchGrp;

	@FindBy(xpath = "//div[@id='DocumentType_ImpGrpquickSearch']/descendant::input")
	WebElement srchThisPg_ImpInchGrp;

	@FindBy(xpath = "//span[@id='DocumentType_ImpGrpbtnAdvSearch']")
	WebElement advancedSrch_ImpInchGrp;

	@FindBy(xpath = "//span[@id='select2-DocumentType_ImpGrp_selectDdl-container']")
	WebElement searchDD_ImpInchGrp;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ImpGrp_selectDdl-results']/child::li[1]")
	WebElement uniqeCodeDD_ImpInchGrp;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ImpGrp_selectDdl-results']/child::li[2]")
	WebElement nameDD_ImpInchGrp;

	@FindBy(xpath = "//input[@id='DocumentType_ImpGrp_FindTxt']")
	WebElement findTxtBx_ImpInchGrp;

	@FindBy(xpath = "//input[@id='DocumentType_ImpGrp_DisplayBtn']")
	WebElement applyBtn_ImpInchGrp;

	@FindBy(xpath = "//div[@id='DocumentType_ImpGrpUserDetListTab_wrapper']/descendant::tbody/tr[1]/td/input")
	WebElement radioBtn_ImpInchGrp;

	@FindBy(xpath = "//div[@id='DocumentType_ImpGrpUserDetListTab_wrapper']/descendant::tbody/tr[1]/td/input/following-sibling::a")
	WebElement hyperlink_Userlist_ImpInchGrp;

	@FindBy(xpath = "//span[@id='UserGroupDetCloseBtn']")
	WebElement closeIcon_UserList_ImpInchGrp;

	@FindBy(xpath = "//button[@id='DocumentType_ImpGrp_selectBtn']")
	WebElement addBtn_ImpInchGrp;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_ImpWrkflow']")
	WebElement addItemBtn_ImpWrkFlw;

	@FindBy(xpath = "//span[@id='DocumentType_ImpWrkflowbtnClientSearch']")
	WebElement clientSrch_ImpWrkFlw;
	
	@FindBy(xpath = "//div[@id='DocumentType_ImpWrkflowquickSearch']/descendant::input")
	WebElement srchThisPage_ImpWrkFlw;

	@FindBy(xpath = "//span[@id='DocumentType_ImpWrkflowbtnAdvSearch']")
	WebElement advancedSrch_ImpWrkFlw;

	@FindBy(xpath = "//span[@id='select2-DocumentType_ImpWrkflow_selectDdl-container']")
	WebElement searchDD_ImpWrkFlw;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ImpWrkflow_selectDdl-results']/child::li[1]")
	WebElement uniqCodeDD_ImpWrkFlw;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ImpWrkflow_selectDdl-results']/child::li[2]")
	WebElement titleDD_ImpWrkFlw;
	
	@FindBy(xpath = "//input[@id='DocumentType_ImpWrkflow_FindTxt']")
	WebElement findTxtBx_ImpWrkFlw;

	@FindBy(xpath = "//input[@id='DocumentType_ImpWrkflow_DisplayBtn']")
	WebElement applyBtn_ImpWrkFlw;

	@FindBy(xpath = "//button[@id='DocumentType_ImpWrkflow_selectBtn']")
	WebElement addBtn_ImpWrkFlw;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_ImpFormat']")
	WebElement addItemBt_ImportFrmt;

	@FindBy(xpath = "//span[@id='DocumentType_ImpFormatbtnClientSearch']")
	WebElement clientSrch_ImportFrmt;

	@FindBy(xpath = "//span[@id='DocumentType_ImpFormatbtnAdvSearch']")
	WebElement advancedSrc__ImportFrmt;

	@FindBy(xpath = "//span[@id='select2-DocumentType_ImpFormat_selectDdl-container']")
	WebElement searchDD__ImportFrmt;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ImpFormat_selectDdl-results']/child::li[1]")
	WebElement templateDD_ImportFrmt;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ImpFormat_selectDdl-results']/child::li[2]")
	WebElement titleDD_ImportFrmt;

	@FindBy(xpath = "//input[@id='DocumentType_ImpFormat_FindTxt']")
	WebElement findTxtBx_ImportFrmt;

	@FindBy(xpath = "//input[@id='DocumentType_ImpFormat_DisplayBtn']")
	WebElement applyBtn_ImportFrmt;

	@FindBy(xpath = "//button[@id='DocumentType_ImpFormat_selectBtn']")
	WebElement addBtn_ImportFrmt;

//----------------------change history configuration--------------------
	@FindBy(xpath = "//h6[text()='Change History Configurations']")
	WebElement chngHistConfg_Btn;

	@FindBy(xpath = "//label[@for='ChangeHistoryReqRBL_0']")
	WebElement chngHistRequired_Yes;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_ChgHisFormat']")
	WebElement addItemBtn_ChngHistTemplate;

	@FindBy(xpath = "//span[@id='DocumentType_ChgHisFormatbtnClientSearch']")
	WebElement clientSearch_ChngHistTemplate;

	@FindBy(xpath = "//span[@id='DocumentType_ChgHisFormatbtnAdvSearch']")
	WebElement advancedSrch_ChngHistTemplate;

	@FindBy(xpath = "//span[@id='select2-DocumentType_ChgHisFormat_selectDdl-container']")
	WebElement searchDD_ChngHistTemplate;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ChgHisFormat_selectDdl-results']/child::li[1]")
	WebElement templateIdDD_ChngHistTemplate;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ChgHisFormat_selectDdl-results']/child::li[2]")
	WebElement titleDD_ChngHistTemplate;

	@FindBy(xpath = "//input[@id='DocumentType_ChgHisFormat_FindTxt']")
	WebElement findTxtBx_ChngHistTemplate;

	@FindBy(xpath = "//input[@id='DocumentType_ChgHisFormat_DisplayBtn']")
	WebElement applyBtn_ChngHistTemplate;

	@FindBy(xpath = "//button[@id='DocumentType_ChgHisFormat_selectBtn']")
	WebElement addBtn_ChngHistTemplate;

	@FindBy(xpath = "//label[@for='ChgHisPrintMandatoryRBL_1']")
	WebElement chngHistryPrintMandatory_No;

	@FindBy(xpath = "//span[@id='select2-DocumentType_ChgHisVersion-container']")
	WebElement chngHistVrsnNum_dd;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement chngHistVrsnNum_TextBx;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ChgHisVersion-results']/child::li")
	WebElement chngHistVrsnNum_option;

//-----------------------prinr request and print configurations---------------------------
	@FindBy(xpath = "//h6[text()='Print Request and Print Configurations']")
	WebElement prinrConfig_Btn;

	@FindBy(xpath = "//label[@for='DefaultSelPrintCopyCouReqInitRBL_1']")
	WebElement DefaultSelPrintCopyCouReqInit_No;

	@FindBy(xpath = "//label[@for='EditablePrintCopyCouReqInitRBL_1']")
	WebElement EditablePrintCopyCouReqInit_No;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_PrintReqGrp']")
	WebElement addItemBtn_PrintReqstInchGrp;

	@FindBy(xpath = "//span[@id='DocumentType_PrintReqGrpbtnClientSearch']")
	WebElement clientSrch_PrintReqstInchGrp;

	@FindBy(xpath = "//span[@id='DocumentType_PrintReqGrpbtnAdvSearch']")
	WebElement advacedSrch_PrintReqstInchGrp;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PrintReqGrp_selectDdl-container']")
	WebElement searchDD_PrintReqstInchGrp;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PrintReqGrp_selectDdl-results']/child::li[1]")
	WebElement uiqCodeDD_PrintReqstInchGrp;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PrintReqGrp_selectDdl-results']/child::li[2]")
	WebElement nameDD_PrintReqstInchGrp;

	@FindBy(xpath = "//input[@id='DocumentType_PrintReqGrp_FindTxt']")
	WebElement findTxtBx_PrintReqstInchGrp;

	@FindBy(xpath = "//input[@id='DocumentType_PrintReqGrp_DisplayBtn']")
	WebElement appltBtn_PrintReqstInchGrp;

	@FindBy(xpath = "//button[@id='DocumentType_PrintReqGrp_selectBtn']")
	WebElement addBtn_PrintReqstInchGrp;

	@FindBy(xpath = "//label[@for='PrintInitSameAsPrintReqInitRBL_1']")
	WebElement printInitSameAsPrintReqInit_No;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_PrintReqWrkFlw']")
	WebElement addItemBtn_PrintReqWrkFlw;

	@FindBy(xpath = "//span[@id='DocumentType_PrintReqWrkFlwbtnClientSearch']")
	WebElement clientSrch_PrintReqWrkFlw;

	@FindBy(xpath = "//span[@id='DocumentType_PrintReqWrkFlwbtnAdvSearch']")
	WebElement advancedSrch_PrintReqWrkFlw;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PrintReqWrkFlw_selectDdl-container']")
	WebElement searchDD_PrintReqWrkFlw;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PrintReqWrkFlw_selectDdl-results']/child::li[1]")
	WebElement uniqCodeDD_PrintReqWrkFlw;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PrintReqWrkFlw_selectDdl-results']/child::li[2]")
	WebElement titleDD_PrintReqWrkFlw;

	@FindBy(xpath = "//input[@id='DocumentType_PrintReqWrkFlw_FindTxt']")
	WebElement findTxtBx_PrintReqWrkFlw;

	@FindBy(xpath = "//input[@id='DocumentType_PrintReqWrkFlw_DisplayBtn']")
	WebElement addBtn_PrintReqWrkFlw;

	@FindBy(xpath = "//button[@id='DocumentType_PrintReqWrkFlw_selectBtn']")
	WebElement applyBtn_PrintReqWrkFlw;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_RePrintReqWrkFlw']")
	WebElement addItemBtn_RePrintReqWrkFlw;

	@FindBy(xpath = "//span[@id='DocumentType_RePrintReqWrkFlwbtnClientSearch']")
	WebElement clientSrch_RePrintReqWrkFlw;

	@FindBy(xpath = "//span[@id='DocumentType_RePrintReqWrkFlwbtnAdvSearch']")
	WebElement advancedSrch_RePrintReqWrkFlw;

	@FindBy(xpath = "//span[@id='select2-DocumentType_RePrintReqWrkFlw_selectDdl-container']")
	WebElement searchDD_RePrintReqWrkFlw;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_RePrintReqWrkFlw_selectDdl-results']/child::li[1]")
	WebElement uniqCodeDD_RePrintReqWrkFlw;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_RePrintReqWrkFlw_selectDdl-results']/child::li[2]")
	WebElement titleDD_RePrintReqWrkFlw;

	@FindBy(xpath = "//input[@id='DocumentType_RePrintReqWrkFlw_FindTxt']")
	WebElement findTxtBx_RePrintReqWrkFlw;

	@FindBy(xpath = "//input[@id='DocumentType_RePrintReqWrkFlw_DisplayBtn']")
	WebElement addBtn_RePrintReqWrkFlw;

	@FindBy(xpath = "//button[@id='DocumentType_RePrintReqWrkFlw_selectBtn']")
	WebElement applyBtn_RePrintReqWrkFlw;

	@FindBy(xpath = "//label[@for='NoOfCopiesEditableAtPrintReqRBL_1']")
	WebElement NoOfCopiesEditableAtPrintReq_No;

	@FindBy(xpath = "//input[@id='DocumentType_PrintReqValidUptoDur']")
	WebElement PrintReqValidUptoDur;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PrintReqValidUptoDurFreq-container']")
	WebElement PrintReqValidUptoDur_dd;

	@FindBy(xpath = "//span[@class='select2-search select2-search--dropdown']/child::input")
	WebElement PrintReqValidUptoDur_TxtBx;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PrintReqValidUptoDurFreq-results']/li[1]")
	WebElement PrintReqValidUptoDur_option;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_LabelFormat']")
	WebElement addItemnBtn_LabeTtemplate;

	@FindBy(xpath = "//span[@id='DocumentType_LabelFormatbtnClientSearch']")
	WebElement clientSrch_LabeTtemplate;

	@FindBy(xpath = "//span[@id='DocumentType_LabelFormatbtnAdvSearch']")
	WebElement adancedSrch_LabeTtemplate;

	@FindBy(xpath = "//span[@id='select2-DocumentType_LabelFormat_selectDdl-container']")
	WebElement searchDD_LabeTtemplate;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_LabelFormat_selectDdl-results']/child::li[1]")
	WebElement templateIdDD_LabeTtemplate;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_LabelFormat_selectDdl-results']/child::li[2]")
	WebElement titleDD_LabeTtemplate;

	@FindBy(xpath = "//input[@id='DocumentType_LabelFormat_FindTxt']")
	WebElement findTxtBx_LabeTtemplate;

	@FindBy(xpath = "//input[@id='DocumentType_LabelFormat_DisplayBtn']")
	WebElement applyBtn_LabeTtemplate;

	@FindBy(xpath = "//button[@id='DocumentType_LabelFormat_selectBtn']")
	WebElement addBTn_LabeTtemplate;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_IssCodePrintType']")
	WebElement addItemBtn_IssCodePrintType;

	@FindBy(xpath = "//span[@id='DocumentType_IssCodePrintTypebtnClientSearch']")
	WebElement clientSrch_IssCodePrintType;

	@FindBy(xpath = "//span[@id='DocumentType_IssCodePrintTypebtnAdvSearch']")
	WebElement advancedSrch_IssCodePrintType;

	@FindBy(xpath = "//span[@id='select2-DocumentType_IssCodePrintType_selectDdl-container']")
	WebElement searchDD_IssCodePrintType;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_IssCodePrintType_selectDdl-results']/child::li")
	WebElement printType_IssCodePrintType;

	@FindBy(xpath = "//input[@id='DocumentType_IssCodePrintType_FindTxt']")
	WebElement findTxtBx_IssCodePrintType;

	@FindBy(xpath = "//input[@id='DocumentType_IssCodePrintType_DisplayBtn']")
	WebElement applyBtn_IssCodePrintType;

	@FindBy(xpath = "//input[@id='DocumentType_IssCodePrintType_NewPrintType']")
	WebElement newPrntTypTxtBx_IssCodePrintType;

	@FindBy(xpath = "//input[@id='PrintTypeSaveBtn_DocumentType_IssCodePrintType']")
	WebElement saveBtn_IssCodePrintType;

	@FindBy(xpath = "//tr[@role='row']//button[@type='button']")
	WebElement addBtn_IssCodePrintType;

	@FindBy(xpath = "//button[@id='DocumentType_IssCodePrintType_selectBtn']")
	WebElement addBtn2_IssCodePrintType;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_ObsVerPrintType']")
	WebElement addItemBtn_ObsVerPrintType;

	@FindBy(xpath = "//span[@id='DocumentType_ObsVerPrintTypebtnClientSearch']")
	WebElement clientSrch_ObsVerPrintType;

	@FindBy(xpath = "//span[@id='DocumentType_ObsVerPrintTypebtnAdvSearch']")
	WebElement advancedSrch_ObsVerPrintType;

	@FindBy(xpath = "//span[@id='select2-DocumentType_ObsVerPrintType_selectDdl-container']")
	WebElement searchDD_ObsVerPrintType;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_ObsVerPrintType_selectDdl-results']/child::li")
	WebElement printType_ObsVerPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_ObsVerPrintType_FindTxt']")
	WebElement findTxtBx_ObsVerPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_ObsVerPrintType_DisplayBtn']")
	WebElement applyBtn_ObsVerPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_ObsVerPrintType_NewPrintType']")
	WebElement newPrntTypTxtBx_ObsVerPrintType;

	@FindBy(xpath = "//input[@id='PrintTypeSaveBtn_DocumentType_ObsVerPrintType']")
	WebElement saveBtn_ObsVerPrintType;

	@FindBy(xpath = "//button[@id='DocumentType_ObsVerPrintType_selectBtn']")
	WebElement addBtn2_ObsVerPrintType;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_FutVerPrintType']")
	WebElement addItemBtn_FutrVerPrintType;

	@FindBy(xpath = "//span[@id='DocumentType_FutVerPrintTypebtnClientSearch']")
	WebElement clientSrch_FutrVerPrintType;

	@FindBy(xpath = "//span[@id='DocumentType_FutVerPrintTypebtnAdvSearch']")
	WebElement advancedSrch_FutrVerPrintType;

	@FindBy(xpath = "//span[@id='select2-DocumentType_FutVerPrintType_selectDdl-container']")
	WebElement searchDD_FutrVerPrintType;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_FutVerPrintType_selectDdl-results']/child::li")
	WebElement printType_FutrVerPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_FutVerPrintType_FindTxt']")
	WebElement findTxtBx_FutrVerPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_FutVerPrintType_DisplayBtn']")
	WebElement applyBtn_FutrVerPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_FutVerPrintType_NewPrintType']")
	WebElement newPrntTypTxtBx_FutrVerPrintType;

	@FindBy(xpath = "//input[@id='PrintTypeSaveBtn_DocumentType_FutVerPrintType']")
	WebElement saveBtn_FutrVerPrintType;

	@FindBy(xpath = "//button[@id='DocumentType_FutVerPrintType_selectBtn']")
	WebElement addBtn2_FutrVerPrintType;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_PrepInPrgsPrintType']")
	WebElement addItemBtn_PrepInProgrsPrintType;

	@FindBy(xpath = "//span[@id='DocumentType_PrepInPrgsPrintTypebtnClientSearch']")
	WebElement clientSrch_PrepInProgrsPrintType;

	@FindBy(xpath = "//span[@id='DocumentType_PrepInPrgsPrintTypebtnAdvSearch']")
	WebElement advancedSrch_PrepInProgrsPrintType;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PrepInPrgsPrintType_selectDdl-container']")
	WebElement searchDD_PrepInProgrsPrintType;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PrepInPrgsPrintType_selectDdl-results']/child::li")
	WebElement printType_PrepInProgrsPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_PrepInPrgsPrintType_FindTxt']")
	WebElement findTxtBx_PrepInProgrsPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_PrepInPrgsPrintType_DisplayBtn']")
	WebElement applyBtn_PrepInProgrsPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_PrepInPrgsPrintType_NewPrintType']")
	WebElement newPrntTypTxtBx_PrepInProgrsPrintType;

	@FindBy(xpath = "//input[@id='PrintTypeSaveBtn_DocumentType_PrepInPrgsPrintType']")
	WebElement saveBtn_PrepInProgrsPrintType;

	@FindBy(xpath = "//button[@id='DocumentType_PrepInPrgsPrintType_selectBtn']")
	WebElement addBtn2_PrepInProgrsPrintType;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_PubPrintType']")
	WebElement addItemBtn_UnderPublishPrintType;

	@FindBy(xpath = "//span[@id='DocumentType_PubPrintTypebtnClientSearch']")
	WebElement clientSrch_UnderPublishPrintType;

	@FindBy(xpath = "//span[@id='DocumentType_PubPrintTypebtnAdvSearch']")
	WebElement advancedSrch_UnderPublishPrintType;

	@FindBy(xpath = "//span[@id='select2-DocumentType_PubPrintType_selectDdl-container']")
	WebElement searchDD_UnderPublishPrintType;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_PubPrintType_selectDdl-results']/child::li")
	WebElement printType_UnderPublishPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_PubPrintType_FindTxt']")
	WebElement findTxtBx_UnderPublishPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_PubPrintType_DisplayBtn']")
	WebElement applyBtn_UnderPublishPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_PubPrintType_NewPrintType']")
	WebElement newPrntTypTxtBx_UnderPublishPrintType;

	@FindBy(xpath = "//input[@id='PrintTypeSaveBtn_DocumentType_PubPrintType']")
	WebElement saveBtn_UnderPublishPrintType;

	@FindBy(xpath = "//button[@id='DocumentType_PubPrintType_selectBtn']")
	WebElement addBtn2_UnderPublishPrintType;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_WaterMarkPrintType']")
	WebElement addItemBtn_WtrMrkPrintType;

	@FindBy(xpath = "//span[@id='DocumentType_WaterMarkPrintTypebtnClientSearch']")
	WebElement clientSrch_WtrMrkPrintType;

	@FindBy(xpath = "//span[@id='DocumentType_WaterMarkPrintTypebtnAdvSearch']")
	WebElement advancedSrch_WtrMrkPrintType;

	@FindBy(xpath = "//span[@id='select2-DocumentType_WaterMarkPrintType_selectDdl-container']")
	WebElement searchDD_WtrMrkPrintType;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_WaterMarkPrintType_selectDdl-results']/child::li")
	WebElement printType_WtrMrkPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_WaterMarkPrintType_FindTxt']")
	WebElement findTxtBx_WtrMrkPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_WaterMarkPrintType_DisplayBtn']")
	WebElement applyBtn_WtrMrkPrintType;

	@FindBy(xpath = "//input[@id='DocumentType_WaterMarkPrintType_NewPrintType']")
	WebElement newPrntTypTxtBx_WtrMrkPrintType;

	@FindBy(xpath = "//input[@id='PrintTypeSaveBtn_DocumentType_WaterMarkPrintType']")
	WebElement saveBtn_WtrMrkPrintType;

	@FindBy(xpath = "//button[@id='DocumentType_WaterMarkPrintType_selectBtn']")
	WebElement addBtn2_WtrMrkPrintType;

	@FindBy(xpath = "//button[@id='btnModal_DocumentType_InactivePrintType']")
	WebElement addItemBtn_InactivePrintType;

	@FindBy(xpath = "//span[@id='DocumentType_InactivePrintTypebtnClientSearch']")
	WebElement clientSrch_InactivePrintType;

	@FindBy(xpath = "//span[@id='DocumentType_InactivePrintTypebtnAdvSearch']//i[@class='ft-filter']")
	WebElement advancedSrch_InactivePrintType;

	@FindBy(xpath = "//span[@id='select2-DocumentType_InactivePrintType_selectDdl-container']")
	WebElement searchDD_InactivePrintType;

	@FindBy(xpath = "//ul[@id='select2-DocumentType_InactivePrintType_selectDdl-results']/child::li")
	WebElement printType_InactivePrintType;

	@FindBy(xpath = "//input[@id='DocumentType_InactivePrintType_FindTxt']")
	WebElement findTxtBx_InactivePrintType;

	@FindBy(xpath = "//input[@id='DocumentType_InactivePrintType_DisplayBtn']")
	WebElement applyBtn_InactivePrintType;

	@FindBy(xpath = "//input[@id='DocumentType_InactivePrintType_NewPrintType']")
	WebElement newPrntTypTxtBx_InactivePrintType;

	@FindBy(xpath = "//input[@id='PrintTypeSaveBtn_DocumentType_InactivePrintType']")
	WebElement saveBtn_InactivePrintType;

	@FindBy(xpath = "//button[@id='DocumentType_InactivePrintType_selectBtn']")
	WebElement addBtn2_InactivePrintType;

	@FindBy(xpath = "//label[@for='IssuanceCodeReqRBL_1']")
	WebElement issuanceCodeReq_No;

	@FindBy(xpath = "//label[@for='PrintReqExtraFldReqRBL_1']")
	WebElement addFieldsReqAtPrintReq_No;
	
	
	//--------------------------Audit Trails-------------------------------------------
	
	@FindBy(xpath = "//label[contains(text(),'Document Type')]/following-sibling::span")
	WebElement val_DocumentType;
	
	@FindBy(xpath = "//label[contains(text(),'Description')]/following-sibling::span")
	WebElement val_Description;
	
	@FindBy(xpath = "//label[contains(text(),'Unique Code Definition')]/following-sibling::span")
	WebElement val_uniqCodeDefinition;
	
	@FindBy(xpath = "//label[contains(text(),'No. Of Digits For Running Number')]/following-sibling::span")
	WebElement val_noOfDigitsForRunningNum;
	
	@FindBy(xpath = "//label[contains(text(),'Prefix')]/following-sibling::span")
	WebElement val_Prefix;
	
	@FindBy(xpath = "//label[contains(text(),'No. Of Digits For Version Number')]/following-sibling::span")
	WebElement val_noOfDigitsForVersionNum;
	
	@FindBy(xpath = "//label[contains(text(),'Version No. Starts From')]/following-sibling::span")
	WebElement val_VersionNumStartsFrom;
	
	@FindBy(xpath = "//label[contains(text(),'Is To User Configuration required')]/following-sibling::span")
	WebElement val_IsToConfigRequired;
	
	@FindBy(xpath = "//button[@id='DocStsChgWorkFlowDetBtn']")
	WebElement val_DocStatWrkFlw;
	
	
	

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
		click4(versionNumStratsFrom_option,
				"<div><b>*</b> The selected option should be displayed against " + "Version Number Strats From field.",
				"<div><b>*</b> The selected option is getting displayed against " + "Version Number Strats From field.",
				"appearded option.");
//		click4(isToConfigReq_OptionYes, "", "", "Yes button");
		scrollToViewElement(docstatChngWorkFlow_AddItemBtn);
		click4(docstatChngWorkFlow_AddItemBtn, "<div><b>*</b> Workflow List window should be displayed.",
				"<div><b>*</b> Workflow List window is displayed.",
				"Add Item Button of Document Status Change Workflow.");
		TimeUtil.shortWait();
		click4(docstatChngWorkFlow_clientSearchBtn,
				"<div><b>*</b> 'Search This Page' search textbox should be displayed.",
				"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
		sendKeys(searchThisPg_TxtBx, "Enter valid data into ‘Search this Page’ search textbox.",
				testData.get("workFlow_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
				"Document Type", "‘Search this Page’ search textbox");
		click4(docstatChngWorkFlow_dd,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(docstatChngWorkFlow_UniqCodedd, "", "", "Unique code option");
		sendKeys(docstatChngWorkFlow_FindTxtBx, "Enter valid data into the Find textbox.",
				testData.get("workFlow_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(docstatChngWorkFlow_ApplyBtn, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(docstatChngWorkFlow_dd,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(docstatChngWorkFlow_Titledd, "", "", "Title option");
		sendKeys(docstatChngWorkFlow_FindTxtBx, "Enter valid data into the Find textbox.",
				testData.get("workFlow_Title"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(docstatChngWorkFlow_ApplyBtn, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(workFlow_RadioBtn, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				"Radio button of Document Type");
		click4(addBtn_docstatChngWorkFlow, "<div><b>*</b> Workflow List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected Workflow should be displayed against Document Status Change Workflow field.",
				"<div><b>*</b> Workflow List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected Workflow is getting displayed against Document Status Change Workflow field.",
				"Add button");
		click4(addItemBtn_ADCRWrkFlw, "<div><b>*</b> Workflow List window should be displayed.",
				"<div><b>*</b> Workflow List window is displayed.",
				"Add Item Button of Assocciate Document Change Request Workflow");
		TimeUtil.shortWait();
		if (searchThisPg_TxtBx_ADCRWrkFlw.isDisplayed()) {
			sendKeys(searchThisPg_TxtBx_ADCRWrkFlw, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("workFlow_UniqCode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"‘Search this Page’ search textbox", "‘Search this Page’ search textbox");
		} else {
			click4(clientSearch_ADCRWrkFlw, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
			sendKeys(searchThisPg_TxtBx_ADCRWrkFlw, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("workFlow_UniqCode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"‘Search this Page’ search textbox", "‘Search this Page’ search textbox");
		}
		click4(searchDD_ADCRWrkFlw,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(uniqueCodeDD_ADCRWrkFlw, "", "", "Unique code option");
		sendKeys(findTxtBx_ADCRWrkFlw, "Enter valid data into the Find textbox.", testData.get("workFlow_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_ADCRWrkFlw, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(searchDD_ADCRWrkFlw,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(titleDD_ADCRWrkFlw, "", "", "Title option");
		sendKeys(findTxtBx_ADCRWrkFlw, "Enter valid data into the Find textbox.", testData.get("workFlow_Title"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_ADCRWrkFlw, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(radioButton, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				"Radio button of Document Type");
		click4(addBtn_ADCRWrkFlw, "<div><b>*</b> Workflow List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected Workflow should be displayed against Assocciate Document Change Request Workflow field.",
				"<div><b>*</b> Workflow List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected Workflow is getting displayed against Assocciate Document Change Request Workflow field.",
				"Add button");
		sendKeys(reviewBfrAlrt_txtBox, "Enter valid data into the Review Before Alert textbox.",
				testData.get("workFlow_Title"),
				"<div><b>*</b> Data should be entered and displayed into Review Before Alert textbox.</div>",
				"No Of days for Review Before Alert", "Review Before Alert textbox");
		click4(selectDD_RBA, "<div><b>*</b> Textbox to search along with options should be displayed.",
				"<div><b>*</b> Textbox to search along with options are displayed.", "Review Before Alert Dropdown");
		sendKeys(selectTxtBox_RBA, "Enter valid into the search textbox.", testData.get("daysOrMonths"),
				"<div><b>*</b> Data should be entered and displayed into search textbox.</div>", "Search textbox",
				"Search textbox");
		click4(selectOption_RBA_CommonConfig,
				"<div><b>*</b> The selected option should be displayed beside the Review Before Alert textbox. ",
				"<div><b>*</b> The selected option is displayed beside the Review Before Alert textbox. ",
				"Option appeared based on search criteria.");
		click4(preparationRequestConfigurations_Btn, "<div><b>*</b> All the available fields should be displayed.",
				"<div><b>*</b> All the available fields are displayed.", "Preparation Request");
		click4(addItemBtn_PRIncrgGrp, "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User Group List window is displayed.",
				"Preparation Request Incharge Group Add Item button");
		TimeUtil.mediumWait();
		click4(advancedSrch_PRIncrgGrp, "<div><b>*</b> All the available options should appear.",
				"<div><b>*</b> All the available options are appear.", "Advanced Search icon");

		if (srchThisPg_PRIncrgGrp.isDisplayed()) {
			sendKeys(srchThisPg_PRIncrgGrp, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("userGrp_UniqCode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		} else {
			click4(clienSrchBtn_PRIncrgGrp, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
			sendKeys(srchThisPg_PRIncrgGrp, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("userGrp_UniqCode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		}
		click4(searchDD_PRIncrgGrp,
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' are displayed.",
				"Search By dropdown");
		click4(uniqCodeDD_PRIncrgGrp, "", "", "Unique code option");
		sendKeys(findTxtBx_PRIncrgGrp, "Enter valid data into the Find textbox.", testData.get("userGrp_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_PRIncrgGrp, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(searchDD_PRIncrgGrp,
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' should be displayed.",
				"<div><b >*</b> The options to search with 'Unique code' and 'Name' are displayed.",
				"Search By dropdown");
		click4(nameDD_PRIncrgGrp, "", "", "Name option");
		sendKeys(findTxtBx_PRIncrgGrp, "Enter valid data into the Find textbox.", testData.get("userGrp_Name"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_PRIncrgGrp, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(radioButton, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				"Radio button of Document Type");
		click4(addBtn_PRIncrgGrp, "<div><b>*</b> User Group List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected User Group should be displayed against Preparation Request Incharge Group field.",
				"<div><b>*</b> User Group List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected User Group is getting displayed against Preparation Request Incharge Group field.",
				"Add button");
		click4(addItemBtn_PreparationRequestWorkFlow, "<div><b>*</b> Work Flow List window should be displayed.",
				"<div><b>*</b> Work Flow List window is displayed.", "Preparation Request Workdlow Add Item button");
//		TimeUtil.mediumWait();
//		click4(advacedSrch_PreparationRequestWorkFlow, "<div><b>*</b> All the available options should appear.",
//				"<div><b>*</b> All the available options are appear.", "Advanced Search icon");

		if (srchThisPg_PreparationRequestWorkFlow.isDisplayed()) {
			sendKeys(srchThisPg_PreparationRequestWorkFlow, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("userGrp_UniqCode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		} else {
			click4(clientSrch_PreparationRequestWorkFlow,
					"<div><b>*</b> 'Search This Page' search textbox should be displayed.",
					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
			sendKeys(srchThisPg_PreparationRequestWorkFlow, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("pr_WorkFlow_Uniqcode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		}
		click4(serachDD_PreparationRequestWorkFlow,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(uniqCodeDD_PreparationRequestWorkFlow, "", "", "Unique code option");
		sendKeys(findTxtBx_PreparationRequestWorkFlow, "Enter valid data into the Find textbox.",
				testData.get("pr_WorkFlow_Uniqcode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(appltBtn_PreparationRequestWorkFlow,
				"<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(serachDD_PreparationRequestWorkFlow,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(titleDD_PreparationRequestWorkFlow, "", "", "Title option");
		sendKeys(findTxtBx_PreparationRequestWorkFlow, "Enter valid data into the Find textbox.",
				testData.get("pr_WorkFlow_Title"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(appltBtn_PreparationRequestWorkFlow,
				"<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(radioBtn_PreparationRequestWorkFlow, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", "Radio button");
		click4(addBtn_PreparationRequestWorkFlow, "<div><b>*</b> Workflow List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected Workflow should be displayed against Preparation Request Workflow field.",
				"<div><b>*</b> Workflow List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected Workflow is getting displayed against Preparation Request Workflow field.",
				"Add button");
		sendKeys(standDurationGapBtwn_PrepReq_PreparationInitiation,
				"Enter valid data into the Standard Duration Gap Between Preparation Request"
						+ " Initiation and  Preparation Initiation textbox.",
				testData.get("pr_WorkFlow_Title"),
				"<div><b>*</b> Data should be entered and displayed into Standard Duration "
						+ "Gap Between Preparation Request Initiation and  Preparation Initiation textbox.</div>",
				"No. of days",
				"Standard Duration Gap Between Preparation Request Initiation and  Preparation Initiation textbox");
		click4(productMasterRequired_No, "", "", "No button");
		click4(chngHistRequired_yes, "", "", "Yes button");
		click4(chngCntrlNumAppFor_AdditemBtn, "<div><b>*</b> Document Type Version List window should be displayed.",
				"<div><b>*</b> Document Type Version List window is displayed.",
				"Add Item button of 'Change Control Number Applicable For'.");
		click4(clientSrch_chngCntrlNumAppFor, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
				"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
		for (int i = 1; i <= 3; i++) {
			if (i == 1) {
				sendKeys(srchTxtBx_chngCntrlNumAppFor, "Enter valid data into ‘Search this Page’ search textbox.",
						testData.get("applicablefor1"),
						"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
						"Document Type Version", "‘Search this Page’ search textbox");
			}

			if (i == 2) {
				sendKeys(srchTxtBx_chngCntrlNumAppFor, "Enter valid data into ‘Search this Page’ search textbox.",
						testData.get("applicablefor2"),
						"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
						"Document Type Version", "‘Search this Page’ search textbox");
			}
			if (i == 3) {
				sendKeys(srchTxtBx_chngCntrlNumAppFor, "Enter valid data into ‘Search this Page’ search textbox.",
						testData.get("applicablefor3"),
						"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
						"Document Type Version", "‘Search this Page’ search textbox");
			}
			click4(addBtn_chngCntrlNumAppFor,
					"<div><b>*</b> Remove button should be displayed."
							+ "<div><b>*</b> Selected Items and Clear All columns should be displayed."
							+ "<div><b>*</b> Add button should be enabled.",
					"<div><b>*</b> Remove button is displayed."
							+ "<div><b>*</b> Selected Items and Clear All columns are displayed."
							+ "<div><b>*</b> Add button is enabled.",
					"Add button");
		}

		click4(addBtn2_chngCntrlNumAppFor, "<div><b>*</b> Document Type Version List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected Document Type Version should be displayed against Change Control Number Applicable For field.",
				"<div><b>*</b> Document Type Version List List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected Document Type Version is getting displayed "
						+ "against Change Control Number Applicable For field.",
				"Add button");
		scrollToViewElement(assDocChngRqstNumSameAs_Main_No);
		click4(assDocChngRqstNumSameAs_Main_No, "", "", "No button");
		click4(remarksReasonsRequired_No, "", "", "No button");
		click4(fileAttachmentRquAt_PR_No, "", "", "No button");
		click4(additionalFieldReqAT_PR_No, "", "", "No button");
		click4(preparationConfiguration_Btn, "<div><b>*</b> All the available fields should be displayed.",
				"<div><b>*</b> All the available fields are displayed.", "Preparation Configurations Tab");
		click4(preparationInchrgGrp_Additem, "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User Group List window is displayed.", "Preparation Incharge Group Add Item button");
		TimeUtil.mediumWait();
		click4(advancedSrch_PrepInchGrp, "<div><b>*</b> All the available options should appear.",
				"<div><b>*</b> All the available options are appear.", "Advanced Search icon");
		TimeUtil.mediumWait();
		click4(advancedSrch_PrepInchGrp, "<div><b>*</b> All the available options should appear.",
				"<div><b>*</b> All the available options are appear.", "Advanced Search icon");
		if (srchThisPG_PrepInchGrp.isDisplayed()) {
			sendKeys(srchThisPG_PrepInchGrp, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("prepInchGrp_Uniqcode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		} else {
			click4(clientSrch_PrepInchGrp, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
			sendKeys(srchThisPG_PrepInchGrp, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("prepInchGrp_Uniqcode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		}
		click4(searchDD_PrepInchGrp,
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' are displayed.",
				"Search By dropdown");
		click4(uniqueCodeDD_PrepInchGrp, "", "", "Unique code option");
		sendKeys(fintTxtBx_PrepInchGrp, "Enter valid data into the Find textbox.", testData.get("prepInchGrp_Uniqcode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_PrepInchGrp, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(searchDD_PrepInchGrp,
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' should be displayed.",
				"<div><b >*</b> The options to search with 'Unique code' and 'Name' are displayed.",
				"Search By dropdown");
		click4(nameDD_PrepInchGrp, "", "", "Name option");
		sendKeys(fintTxtBx_PrepInchGrp, "Enter valid data into the Find textbox.", testData.get("prepInchGrp_Name"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_PrepInchGrp, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(radioButton, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				"Radio button of Document Type");
		click4(addBtn_PrepInchGrp, "<div><b>*</b> User Group List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected User Group should be displayed against Preparation Request Incharge Group field.",
				"<div><b>*</b> User Group List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected User Group is getting displayed against Preparation Request Incharge Group field.",
				"Add button");
		click4(prepReqInitiatorSamePrepInitiator_No, "", "", "No button");
		click4(addItem_PrepWrkFlw, "<div><b>*</b> Workflow List window should be displayed.",
				"<div><b>*</b> Workflow List window is displayed.", "Add Item Button of Preparation Workflow.");
		TimeUtil.shortWait();
		click4(prepWrkFlw_clientSearchBtn, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
				"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
		sendKeys(prepWrkFlw_SearchThisPgTxtBx, "Enter valid data into ‘Search this Page’ search textbox.",
				testData.get("prep_Wrkflw_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
				"Document Type", "‘Search this Page’ search textbox");
		click4(prepWrkFlw_searchDD,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(prepWrkFlw_UniqCodedd, "", "", "Unique code option");
		sendKeys(prepWrkFlw_FindTxtBx, "Enter valid data into the Find textbox.", testData.get("prep_Wrkflw_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(prepWrkFlw_ApplyBtn, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(prepWrkFlw_searchDD,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(prepWrkFlw_Titledd, "", "", "Title option");
		sendKeys(prepWrkFlw_FindTxtBx, "Enter valid data into the Find textbox.", testData.get("prep_Wrkflw_Title"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(prepWrkFlw_ApplyBtn, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(prepWrkFlw_workFlow_RadioBtn, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", "Radio button of Document Type");
		click4(addBtn_prepWrkFlw,
				"<div><b>*</b> Workflow List window should be closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
						+ "<div><b>*</b> The selected Workflow should be displayed against Preparation Workflow field.",
				"<div><b>*</b> Workflow List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected Workflow is getting displayed against Preparation Workflow field.",
				"Add button");
		sendKeys(standrdDurationBw_PreparationAndPublish,
				"Enter valid data into the Standard Duration "
						+ "Gap Between Preparation Initiation and Publish Initiation textbox.",
				testData.get("prep_Wrkflw_Title"),
				"<div><b>*</b> Data should be entered and displayed into Standard "
						+ "Duration Gap Between Preparation Initiation and Publish Initiation textbox.</div>",
				"No of days", "Standard Duration Gap Between Preparation Initiation and Publish Initiation textbox");
		click4(addItemBtn_Format, "<div><b>*</b> Generic Template List window should be displayed.</div>",
				"<div><b>*</b> Generic Template List window is displayed.</div>", "Add Item button of Format");
		if (srchThisPg_Format.isDisplayed()) {
			sendKeys(srchThisPg_Format, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("format_Title"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		} else {
			click4(clientSrchBtn_Format, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
			sendKeys(srchThisPg_Format, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("format_Title"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		}
		click4(searchDD_Format,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(templateIdDD_Format, "", "", "Template ID option");
		sendKeys(findTxtBx_Format, "Enter valid Template ID into Find textbox.", testData.get("format_Template"),
				"Entered  Template ID should be displayed in the Find textbox.", "Template ID", "Template ID");
		click2(applyBtn_Format, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(searchDD_Format,
				"<div><b>*</b> The options to search with 'Template ID' " + "and 'Title' should be displayed.</div>",
				"<div><b>*</b The options to search with " + "'Template ID' and 'Title' is displayed.</div>",
				"Searchg By DropDown");
		click4(titleIdDD_Format, "", "", "Title option");
		sendKeys(findTxtBx_Format, "Enter valid Title into Find textbox.", testData.get("format_Title"),
				"Entered  Title should be displayed in the Find textbox.", "Title", "Title");
		click2(applyBtn_Format, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		click4(radioBtn_Format,
				"<div><b>*</b> The required Format should be selected.</div>"
						+ "<div><b>*</b> Add button should be enabled.<div>",
				"<div><b>*</b> The required Format is selected.</div>" + "<div><b>*</b> Add button is enabled.<div>",
				"Radio button");
		click2(addBtn_Format, "Click on Add button.",
				"<div><b>*</b> Add button should be clicked." + "<div><b>*</b> Format should be selected.</div>"
						+ "<div><b>*</b> Generic Template List should be closed.</div>",
				"Add button.</div>" + "<div><b>*</b> Format is selected.</div>"
						+ "<div><b>*</b> Generic Template List should be closed.</div>",
				"Add button");
		click4(fristPagFormatReq_No, "", "", "No button");
		click4(lastPageFormatReq_No, "", "", "No button");
		click4(browseOptionReq_Yes, "", "", "Yes button");
		click4(businessAssATPrep_Yes, "", "", "Yes button");
		click4(revisionChngDetailsReq_No, "", "", "No button");
		click4(margisReqAtPreap_Yes, "", "", "Yes button");
		click4(referenceDocReq_No, "", "", "No button");
		click4(parentRefRequATPrep_No, "", "", "No button");
		click4(frontApprovalPgRequired_No, "", "", "No button");
//---------------------------publish configurations-------------------------------------
		click4(publishConfigurations_Btn, "<div><b>*</b> All the available fields should be displayed.",
				"<div><b>*</b> All the available fields are displayed.", "Publish Configurations Tab");
		click4(addItem_PublishInchGrp, "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User Group List window is displayed.", "Publish Incharge Group Add Item button");
		if (srchThisPg_PublishInchGrp.isDisplayed()) {
			sendKeys(srchThisPg_PublishInchGrp, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("publish_InchargeDrp_uniqCode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		} else {
			click4(clientSrch_PublishInchGrp, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
			sendKeys(srchThisPg_PublishInchGrp, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("publish_InchargeDrp_uniqCode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		}
		click4(searchDD_PublishInchGrp,
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' are displayed.",
				"Search By dropdown");
		click4(uniqCodeDD_PublishInchGrp, "", "", "Unique code option");
		sendKeys(findTxtBx_PublishInchGrp, "Enter valid data into the Find textbox.",
				testData.get("publish_InchargeDrp_uniqCode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_PublishInchGrp, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(searchDD_PublishInchGrp,
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' should be displayed.",
				"<div><b >*</b> The options to search with 'Unique code' and 'Name' are displayed.",
				"Search By dropdown");
		click4(nameDD_PublishInchGrp, "", "", "Name option");
		sendKeys(findTxtBx_PublishInchGrp, "Enter valid data into the Find textbox.",
				testData.get("publish_InchargeDrp_Name"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_PublishInchGrp, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(hyperlink_PublishInchGrp, "<div><b>*</b> User List window should be displayed.",
				"<div><b>*</b>User List window is displayed.", "User Group List hyperlink");
		click4(crossIcon_userList_PublishInchGrp,
				"<div><b>*</b> User List window should be closed."
						+ "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User List window is closed." + "<div><b>*</b> User Group List window is displayed.",
				"Close icon");
		click4(radioBtn_PublishInchGrp, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", "Radio button of Document Type");
		click4(addBtn_PublishInchGrp, "<div><b>*</b> User Group List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected User Group should be displayed against Publish Incharge Group field.",
				"<div><b>*</b> User Group List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected User Group is getting displayed against Publish Incharge Group field.",
				"Add button");
		click4(addItemBtn_PublishWrkFlow, "<div><b>*</b> Workflow List window should be displayed.",
				"<div><b>*</b> Workflow List window is displayed.",
				"Add Item Button of Document Status Change Workflow.");
		TimeUtil.shortWait();
		click4(clientSrch_PublishWrkFlow, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
				"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
		sendKeys(srchThispg_PublishWrkFlow, "Enter valid data into ‘Search this Page’ search textbox.",
				testData.get("publishWrkFlw_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
				"Document Type", "‘Search this Page’ search textbox");
		click4(searchDD_PublishWrkFlow,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(uniqCodeDD_PublishWrkFlow, "", "", "Unique code option");
		sendKeys(findTxtBx_PublishWrkFlow, "Enter valid data into the Find textbox.",
				testData.get("publishWrkFlw_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_PublishWrkFlow, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(searchDD_PublishWrkFlow,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(titleDD_PublishWrkFlow, "", "", "Title option");
		sendKeys(findTxtBx_PublishWrkFlow, "Enter valid data into the Find textbox.",
				testData.get("publishWrkFlw_Title"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_PublishWrkFlow, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(hyperlink_PublishWrkFlow, "<div><b>*</b> Workflow Details window should be displayed.",
				"<div><b>*</b> Workflow Details window is displayed.", "Workflow hyperlink");
		click4(closeicon_WrkFlwDetails_PublishWrkFlow,
				"<div><b>*</b> Workflow Details window should be closed."
						+ "<div><b>*</b> Workflow List window should be displayed.",
				"<div><b>*</b> Workflow Details window is closed." + "<div><b>*</b> Workflow List window is displayed.",
				"Close icon Workflow Details");
		click4(radioBtn_PublishWrkFlow, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", "Radio button of Document Type");
		click4(addBtn_PublishWrkFlow, "<div><b>*</b> Workflow List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected Workflow should be displayed against Document Status Change Workflow field.",
				"<div><b>*</b> Workflow List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected Workflow is getting displayed against Document Status Change Workflow field.",
				"Add button");
		click4(autoDist_Yes, "", "", "Yes button");
		click4(addItemBtn_PTAFAD, "<div><b>*</b> Print Types window should be displayed.",
				"<div><b>*</b> Print Types window is displayed.",
				"Add item button of Print Types Allowed For Auto Distribution.");
		click4(clientSerch_PTAFAD, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
				"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
		sendKeys(srchThisPg_PTAFAD, "Enter valid data into ‘Search this Page’ search textbox.",
				testData.get("printType"),
				"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
				"Document Type", "‘Search this Page’ search textbox");
		click4(searchDD_PTAFAD, "<div><b>*</b> The option to search with 'Print Type' should be displayed.",
				"<div><b>*</b> The option to search with 'Print Type' is displayed.", "Search By dropdown");
		click4(printTypeDD_PTAFAD, "", "", "Print Type option");
		sendKeys(findTxtBx_PTAFAD, "Enter valid data into the Find textbox.", testData.get("printType"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Print Type",
				"Find textbox");
		click4(applyBtn_PTAFAD, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(radioBtn_PTAFAD, "<div><b>*</b> Add button should be enabled.", "<div><b>*</b> Add button is enabled.",
				"Radio button of Document Type");
		click4(addBtn_PTAFAD, "<div><b>*</b> Print Types window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected Print Types should be displayed against Print Types Allowed For Auto Distribution field.",
				"<div><b>*</b> Print Types window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected Workflow is getting displayed against Print Types Allowed For Auto Distribution field.",
				"Add button");
		sendKeys(printReqValidForAuto_TextBx,
				"Enter valid data into the Print Request Valid Period For Auto Distribution textbox.",
				testData.get("printRequestValidUpto"),
				"<div><b>*</b> Data should be entered and displayed into Print "
						+ "Request Valid Period For Auto Distribution textbox.</div>",
				"No of Days(s)/Months(s)/Years(s)", "Print Request Valid Period For Auto Distribution textbox");
		click4(selectDD_printReqValidForAuto, "<div><b>*</b> Textbox to search along with options should be displayed.",
				"<div><b>*</b> Textbox to search along with options are displayed.", "Review Before Alert Dropdown");
		sendKeys(srchBx_printReqValidForAuto, "Enter valid into the search textbox.",
				testData.get("daysOrMonthsOrYear"),
				"<div><b>*</b> Data should be entered and displayed into search textbox.</div>", "Search textbox",
				"Search textbox");
		click4(option_printReqValidForAuto,
				"<div><b>*</b> The selected option should be displayed beside the Review Before Alert textbox. ",
				"<div><b>*</b> The selected option is displayed beside the Review Before Alert textbox. ",
				"Option appeared based on search criteria.");
		click4(addItemBtn_AutoDistWF, "<div><b>*</b> Workflow List window should be displayed.",
				"<div><b>*</b> Workflow List window is displayed.", "Add Item Button of Auto Distribution Workflow.");
		TimeUtil.shortWait();
		click4(clientSerch_AutoDistWF, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
				"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
		sendKeys(srchThisPg_AutoDistWF, "Enter valid data into ‘Search this Page’ search textbox.",
				testData.get("autoDistWrkFlw_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
				"Document Type", "‘Search this Page’ search textbox");
		click4(searchDD_AutoDistWF,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(uniqCode_AutoDistWF, "", "", "Unique code option");
		sendKeys(findTxtBx_AutoDistWF, "Enter valid data into the Find textbox.",
				testData.get("autoDistWrkFlw_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_AutoDistWF, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(searchDD_AutoDistWF,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(title_AutoDistWF, "", "", "Title option");
		sendKeys(findTxtBx_AutoDistWF, "Enter valid data into the Find textbox.", testData.get("autoDistWrkFlw_Title"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_AutoDistWF, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(hyperlink_AutoDistWF, "<div><b>*</b> Workflow Details window should be displayed.",
				"<div><b>*</b> Workflow Details window is displayed.", "Workflow hyperlink");
		click4(closeIcon_WrkFlw_AutoDistWF,
				"<div><b>*</b> Workflow Details window should be closed."
						+ "<div><b>*</b> Workflow List window should be displayed.",
				"<div><b>*</b> Workflow Details window is closed." + "<div><b>*</b> Workflow List window is displayed.",
				"Close icon Workflow Details");
		click4(radioBtn_AutoDistWF, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", "Radio button of Document Type");
		click4(addBtn__AutoDistWF, "<div><b>*</b> Workflow List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected Workflow should be displayed against Auto Distribution Workflow field.",
				"<div><b>*</b> Workflow List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected Workflow is getting displayed against Auto Distribution Workflow field.",
				"Add button");
		click4(addItemBtn_PrintGrpForAutoDist, "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User Group List window is displayed.",
				"Print Group For Auto Distribution Add Item button");
		if (srchThisPg_PrintGrpForAutoDist.isDisplayed()) {
			sendKeys(srchThisPg_PrintGrpForAutoDist, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("printGrpForAuto_uniqCode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		} else {
			click4(clienrSrchBtn_PrintGrpForAutoDist,
					"<div><b>*</b> 'Search This Page' search textbox should be displayed.",
					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
			sendKeys(srchThisPg_PrintGrpForAutoDist, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("printGrpForAuto_uniqCode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		}
		click4(searchDD_PrintGrpForAutoDist,
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' are displayed.",
				"Search By dropdown");
		click4(uniqCode_PrintGrpForAutoDist, "", "", "Unique code option");
		sendKeys(findTxtBx_PrintGrpForAutoDist, "Enter valid data into the Find textbox.",
				testData.get("printGrpForAuto_uniqCode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_PrintGrpForAutoDist, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(searchDD_PrintGrpForAutoDist,
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' should be displayed.",
				"<div><b >*</b> The options to search with 'Unique code' and 'Name' are displayed.",
				"Search By dropdown");
		click4(name_PrintGrpForAutoDist, "", "", "Name option");
		sendKeys(findTxtBx_PrintGrpForAutoDist, "Enter valid data into the Find textbox.",
				testData.get("printGrpForAuto_Name"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_PrintGrpForAutoDist, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(hyperlink_PrintGrpForAutoDist, "<div><b>*</b> User List window should be displayed.",
				"<div><b>*</b> User List window is displayed.", "User Group List hyperlink");
		click4(closeIcon_Userlist_PrintGrpForAutoDist,
				"<div><b>*</b> User List window should be closed."
						+ "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User List window is closed." + "<div><b>*</b> User Group List window is displayed.",
				"Close icon User List window");
		click4(radioBtn_PrintGrpForAutoDist, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", "Radio button of Document Type");
		click4(addBtn_PrintGrpForAutoDist, "<div><b>*</b> User Group List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected User Group should be displayed against Print Group For Auto Distribution field.",
				"<div><b>*</b> User Group List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected User Group is getting displayed against Print Group For Auto Distribution field.",
				"Add button");
		click4(standrdRvwDurReqired_Yes, "", "", "Yes Button of Standard Review Duration Required");
		sendKeys(standrdRvwDur_Date, "Enter valid data into the Standard Review Duration textbox.",
				testData.get("stndrdDurationDate"),
				"<div><b>*</b> Data should be entered and displayed into Standard Review Duration textbox.</div>",
				"Standard Review Duration textbox", "Standard Review Duration textbox");
		sendKeys(standrdRvwDur_MinusDateTxtBx, "Enter valid into the Standard Review Duration textbox.", "0",
				"<div><b>*</b> Data should be entered and displayed into Standard Review Duration textbox.</div>",
				"Standard Review Duration textbox", "Standard Review Duration textbox");
		click4(standrdRvwDur_DD, "<div><b>*</b> Textbox to search along with options should be displayed.",
				"<div><b>*</b> Textbox to search along with options are displayed.",
				"Standard Review Duration dropdown");
		sendKeys(standrdRvwDur_textBox, "Enter valid data into the search textbox.",
				testData.get("daysORMonthsOrYears_2"),
				"<div><b>*</b> Data should be entered and displayed into search textbox.</div>", "Search textbox",
				"Search textbox");
		click4(standrdRvwDur_Option,
				"<div><b>*</b> The selected option should be displayed beside the Standard Review Duration textbox. ",
				"<div><b>*</b> The selected option is displayed beside the Standard Review Duration textbox. ",
				"Option appeared based on search criteria.");
		click4(assDocEffDateSameAsMainDoc_No, "", "", "No button"
				+ " for Associated Document’s Default Effective Date Same As Main Document’s Effective Date.");
		click4(assDocRvwDateSameAsMainDoc_No, "", "",
				"No button for Associated " + "Document’s Default Review Date Same As Main Document’s Review Date.");
		click4(assDocKeywrdsSameAsMainDoc_No, "", "",
				"No button for " + "Associated Document’s Default Key Word Same As Main Document’s Key Word.");
		click4(DocumentTransferReq_No, "", "", "No button for Document Transfer Required");
//------------------------------import configurations---------------------------------------------------
		click4(importConfigurations_Btn, "<div><b>*</b> All the available fields should be displayed.",
				"<div><b>*</b> All the available fields are displayed.", "Import Configurations Tab");
		click4(addItemBtn_ImpInchGrp, "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User Group List window is displayed.", "Import Incharge Group Add Item button");
		TimeUtil.mediumWait();
		click4(advancedSrch_ImpInchGrp, "<div><b>*</b> All the available options should appear.",
				"<div><b>*</b> All the available options are appear.", "Advanced Search icon");

		if (srchThisPg_ImpInchGrp.isDisplayed()) {
			sendKeys(srchThisPg_ImpInchGrp, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("import_InchGrp_Uniqcode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Document Type", "‘Search this Page’ search textbox");
		} else {
			click4(clientSrch_ImpInchGrp, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
					"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
			sendKeys(srchThisPg_ImpInchGrp, "Enter valid data into ‘Search this Page’ search textbox.",
					testData.get("import_InchGrp_Uniqcode"),
					"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
					"Unique Code", "‘Search this Page’ search textbox");
		}
		click4(searchDD_ImpInchGrp,
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' are displayed.",
				"Search By dropdown");
		click4(uniqeCodeDD_ImpInchGrp, "", "", "Unique code option");
		sendKeys(findTxtBx_ImpInchGrp, "Enter valid data into the Find textbox.", testData.get("import_InchGrp_Uniqcode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_ImpInchGrp, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(searchDD_ImpInchGrp,
				"<div><b>*</b> The options to search with 'Unique code' and 'Name' should be displayed.",
				"<div><b >*</b> The options to search with 'Unique code' and 'Name' are displayed.",
				"Search By dropdown");
		click4(nameDD_ImpInchGrp, "", "", "Name option");
		sendKeys(findTxtBx_ImpInchGrp, "Enter valid data into the Find textbox.", testData.get("import_InchGrp_Name"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_ImpInchGrp, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(radioBtn_ImpInchGrp, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", "Radio button of User Group List");
		click4(hyperlink_Userlist_ImpInchGrp, "<div><b>*</b> User List window should be displayed.",
				"<div><b>*</b>User List window is displayed.", "User Group List hyperlink");
		click4(closeIcon_UserList_ImpInchGrp,
				"<div><b>*</b> User List window should be closed."
						+ "<div><b>*</b> User Group List window should be displayed.",
				"<div><b>*</b> User List window is closed." + "<div><b>*</b> User Group List window is displayed.",
				"Close icon");
		click4(addBtn_ImpInchGrp, "<div><b>*</b> User Group List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected User Group should be displayed against Import Incharge Group field.",
				"<div><b>*</b> User Group List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected User Group is getting displayed against Import Incharge Group field.",
				"Add button");
		click4(addItemBtn_ImpWrkFlw, "<div><b>*</b> Workflow List window should be displayed.",
				"<div><b>*</b> Workflow List window is displayed.", "Add Item Button of Import Workflow.");
		TimeUtil.shortWait();
		click4(clientSrch_ImpWrkFlw, "<div><b>*</b> 'Search This Page' search textbox should be displayed.",
				"<div><b>*</b> 'Search This Page' search textbox is displayed.", "Search this page icon");
		sendKeys(srchThisPage_ImpWrkFlw, "Enter valid data into ‘Search this Page’ search textbox.",
				testData.get("importWrkFlw_Uniqcode"),
				"<div><b>*</b> Data should be entered and displayed into ‘Search this Page’ search textbox.</div>",
				"Document Type", "‘Search this Page’ search textbox");
		click4(searchDD_ImpWrkFlw,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(uniqCodeDD_ImpWrkFlw, "", "", "Unique code option");
		sendKeys(findTxtBx_ImpWrkFlw, "Enter valid data into the Find textbox.",
				testData.get("autoDistWrkFlw_UniqCode"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_AutoDistWF, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		click4(searchDD_AutoDistWF,
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' should be displayed.",
				"<div><b>*</b> The options to search with 'Unique code' and 'Title' are displayed.",
				"Search By dropdown");
		click4(title_AutoDistWF, "", "", "Title option");
		sendKeys(findTxtBx_ImpWrkFlw, "Enter valid data into the Find textbox.", testData.get("autoDistWrkFlw_Title"),
				"<div><b>*</b> Data should be entered and displayed into Find textbox.</div>", "Unique Code",
				"Find textbox");
		click4(applyBtn_AutoDistWF, "<div><b>*</b> Records based on search criteria should be displayed.",
				"<div><b>*</b> Records based on search criteria are displayed.", "Apply button");
		TimeUtil.shortWait();
		click4(hyperlink_AutoDistWF, "<div><b>*</b> Workflow Details window should be displayed.",
				"<div><b>*</b> Workflow Details window is displayed.", "Workflow hyperlink");
		click4(closeIcon_WrkFlw_AutoDistWF,
				"<div><b>*</b> Workflow Details window should be closed."
						+ "<div><b>*</b> Workflow List window should be displayed.",
				"<div><b>*</b> Workflow Details window is closed." + "<div><b>*</b> Workflow List window is displayed.",
				"Close icon Workflow Details");
		click4(radioBtn_AutoDistWF, "<div><b>*</b> Add button should be enabled.",
				"<div><b>*</b> Add button is enabled.", "Radio button of Document Type");
		click4(addBtn__AutoDistWF, "<div><b>*</b> Workflow List window should be closed.</div>"
				+ "<div><b>*</b> Document Type Registration Initiation screen should be displayed.</div>"
				+ "<div><b>*</b> The selected Workflow should be displayed against Auto Distribution Workflow field.",
				"<div><b>*</b> Workflow List window is closed.</div>"
						+ "<div><b>*</b> Document Type Registration Initiation screen is displayed.</div>"
						+ "<div><b>*</b> The selected Workflow is getting displayed against Auto Distribution Workflow field.",
				"Add button");

	}

}