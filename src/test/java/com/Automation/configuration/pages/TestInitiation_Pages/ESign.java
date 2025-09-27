package com.Automation.configuration.pages.TestInitiation_Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.TimeUtil;

public class ESign extends ActionEngine {

	@FindBy(xpath = "//label[@for='txtESignPassword']/following-sibling::div/input[@id='txtESignPassword']")
	WebElement Esign;

	@FindBy(id = "Submit_Esign")
	WebElement EsignProceed;

	@FindBy(id = "UserESignUName")
	WebElement labelEsignUserName;

	public ESign() {
		PageFactory.initElements(driver, this);
	}

	public void e_Sign(String eSign, String Ac, String Ar) {

		waitForElementVisibile(Esign);
		sendKeys2(Esign, CommonStrings.esign_DS.getValue(), eSign, CommonStrings.esign_AC.getValue(),
				"Entered Password is getting displayed in 'Password' textbox with protected mode.", "Password");
		click2(EsignProceed, CommonStrings.proceedbutton_Dc.getValue(), CommonStrings.proceedbutton_AC.getValue() + Ac,
				"Proceed button." + Ar, "Proceed button");
		TimeUtil.longwait();
	}

	public void e_Sign(String eSign) {
		waitForElementVisibile(Esign);
		highLightElement(driver, labelEsignUserName, labelEsignUserName.getText(), test);
		initEsignUserName = labelEsignUserName.getAttribute("value");
		String esignUserName = initEsignUserName.replaceAll("\\s+", "");
		System.out.println("Original Attribute Value: " + initEsignUserName);
		System.out.println("Cleaned Attribute Value: " + esignUserName);
		waitForElementVisibile(Esign);
		highLightEle(driver, Esign, "e-sign Textbox", test);
		sendKeys(Esign, CommonStrings.esign_DS.getValue(), eSign, CommonStrings.esign_AC.getValue(),
				CommonStrings.esign_AR.getValue(), "e-sign Textbox");
		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
		click3(EsignProceed, CommonStrings.proceedbutton_Dc.getValue(), CommonStrings.proceedbutton_AC.getValue(),
				CommonStrings.proceedbutton_AR.getValue(), "Proceed button");
	}

	public void e_Signwithoutproceed(String eSign) {
		waitForElementVisibile(Esign);
		highLightElement(driver, labelEsignUserName, labelEsignUserName.getText(), test);
		initEsignUserName = labelEsignUserName.getAttribute("value");
		String esignUserName = initEsignUserName.replaceAll("\\s+", "");
		System.out.println("Original Attribute Value: " + initEsignUserName);
		System.out.println("Cleaned Attribute Value: " + esignUserName);
		waitForElementVisibile(Esign);
		highLightEle(driver, Esign, "e-sign Textbox", test);
		sendKeys(Esign, CommonStrings.esign_DS.getValue(), eSign, CommonStrings.esign_AC.getValue(),
				CommonStrings.esign_AR.getValue(), "e-sign Textbox");
//		highLightEle(driver, EsignProceed, "e-sign Proceed button", test);
//		click3(EsignProceed, CommonStrings.proceedbutton_Dc.getValue(), CommonStrings.proceedbutton_AC.getValue(),
//				CommonStrings.proceedbutton_AR.getValue(), "Proceed button");
	}

}