package com.Automation.Pages.EForm_Flow_320;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TextUtils;
import com.Automation.configuration.pages.TestInitiation_Pages.ESign;

public class Register_CustomValidationFunction_320V extends ActionEngine

{
	
	ESign esign = PageFactory.initElements(driver, ESign.class);
	@FindBy(xpath = LocatorsRepository.docsiqIcon)
	WebElement docsiQIcon;

	@FindBy(xpath = LocatorsRepository.btnDonePopUp)
	WebElement btnDonePopUpFunctionName;
	@FindBy(xpath = LocatorsRepository.menuEformManager)
	WebElement eformManagerMenu;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/preceding-sibling::a[text() = 'Initiate']")
	WebElement initiateMenu;

	@FindBy(xpath = "//ul[@id = 'DMS_E-Form Manager_Initiate']/child::li/child::div[@class = 'arrow-left position-absolute']/following-sibling::a[text() = 'Custom Validation Function']")
	WebElement customValidationFunctionMenu;

	@FindBy(xpath = "//span[@id='SubTitle']/parent::div/parent::div")
	WebElement label_CustomValidationFunctionRegistrationicon;

	@FindBy(xpath = "//label[text() = 'E-Form  ']/parent::div/parent::div")
	WebElement label_FunctionRequiredAtEform;

	@FindBy(xpath = "//label[text() = 'Function Name']")
	WebElement label_FunctionName;

	@FindBy(id = "CustomValidationFunction_CustomValidationFunctionCode")
	WebElement functionNameTextbox;

	@FindBy(id = "btnSubmit_1")
	WebElement submitButton;
	
	@FindBy(id = "cfnMsg_Next")	
	 WebElement btnDonePopUpFunctionname;
	
	public static String functionName = "";
		
	public static void setFunctionname(String controlname) {
		functionName = controlname;
	}
	
	public static String getFunctionName() {
		return functionName;
	}

	public void registerCustomValidation(HashMap<String, String> testdata) throws Throwable {
		int s = 0;
//		          testdata.get("RegisterControl");
		prop = ConfigsReader.readProperties("./configs/configuration.properties");
		if (prop.getProperty("EnableAppendRandomValue").equalsIgnoreCase("YES")) {
			s = TextUtils.randomNumber(3);

			setFunctionname(functionName = testdata.get("RegisterControl") + s);

			//TimeUtil.mediumWait();
			//waitForElementVisibile(docsiQIcon);
			click2(docsiQIcon, "Click on docs-iq Icon.",
					"<div><b>*</b> Docs-iq icon should be clicked.</div>"
							+ "<div><b>*</b> Eform Manager menu should be displayed.</div>",
					"docs-iq icon.</div>" + "<div><b>*</b> Eform Manager menu is displayed.</div>", "Docs-iq Icon");

			highLightEle(driver, eformManagerMenu, "eform manager", test);

			click4(eformManagerMenu,
					"<div><b>*</b> List of menus should be displayed.</div> <div><b>*</b> Eform Manager menu should be displayed.</div>",
					"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Eform Manager Menu should be displayed.</div>",
					"Eform Manager Menu");

			highLightEle(driver, initiateMenu, "Initiate", test);
			click4(initiateMenu,
					"<div><b>*</b> List of Available menus should be displayed.</div> <div><b>*</b>  Custom Validation Function menu should be available.</div>",
					"<div><b>*</b> List of menus are displayed.</div> <div><b>*</b> Custom Validation Function menu is available.</div>",
					"Initiate menu");

			highLightEle(driver, customValidationFunctionMenu, "custom validation function", test);

			click4(customValidationFunctionMenu,

					"<div><b>*</b> Custom Validation Function Registration Initiation screen should be displayed.</div>",

					"<div><b>*</b> Custom Validation Function Registration Initiation screen is displayed.</div>",
					"CustomValidationFunctionMenu");

			switchToBodyFrame(driver);
			
			highLightEle(driver, label_CustomValidationFunctionRegistrationicon, "CustomValidationFunctionRegistrationicon",
					test);
			
			highLightEle(driver,label_FunctionRequiredAtEform,"Function Required At E-form", test);



			sendKeys(functionNameTextbox, "<div><b>*</b> Enter valid Function name into ‘Function Name textbox.", functionName,
					"<div><b>*</b> Control name Should be entered.</di><div><b>*</b>"
							+ "Records should be displayed based on the search criteria.</div>",
					"FunctionName.</div>", "Function Name textbox");

			click4(submitButton, "<div><b>*</b> Confirmation message should be displayed.</div>",
					"</div><b>*</b> Confirmation message should be displayed.</div>",

					"submit");
			esign.e_Sign(ConfigsReader.getPropValue("320Initiatorpwd_SK"),
					"<div><b>*</b> Custom Validation Function Registration Initiated"
							+ "Function Name:{Function Name} should be displayed as confirmation message",
					"<div><b>*</b> Function Name Registration Initiated"
							+ "Function Name:{Function Name} is displayed as confirmation message");

			highLightEle(driver, btnDonePopUpFunctionname, "Done button", test);
			click2(btnDonePopUpFunctionName, "Click on Done button.",
					"<div><b>*</b> Done button should be clicked.</div>", "Done button.</div>", "Done button");


		}
	}
	
	
	
}
