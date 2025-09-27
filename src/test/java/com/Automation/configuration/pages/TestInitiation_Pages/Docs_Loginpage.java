package com.Automation.configuration.pages.TestInitiation_Pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

public class Docs_Loginpage extends ActionEngine {

	@FindBy(id = "company")
	WebElement companytextbox;

	@FindBy(id = "username")
	WebElement usernametextbox;

	@FindBy(id = "password")
	WebElement passwordtextbox;

	@FindBy(id = "btnSubmit")
	WebElement loginbtn;

	@FindBy(id = "Logout")
	WebElement logoutbtn;

	@FindBy(xpath = "//button[@class='caliber-button-primary']")
	WebElement multiSession_Button;

	// .............SSO...............................
	@FindBy(xpath = "//input[@id='txtUserIdVis']")
	WebElement sso_Usernametexbox;

	@FindBy(xpath = "//input[@id='txtPasswordVis']")
	WebElement sso_Passwordtexbox;

	@FindBy(xpath = "//button[@id='LoginBtn']")
	WebElement sso_Loginbutton;

	@FindBy(xpath = "//button[@id='btnYes']")
	WebElement yesBtn;

	public Docs_Loginpage() {
		PageFactory.initElements(driver, this);
	}

	/**
	 *
	 * This method is for loginToApplication
	 *
	 */

	String applicationURL = null;

	public PlantselectionPage loginToApplication(String company, String userNme, String pwd) {
		waitForElementVisibile(companytextbox);

		applicationURL = driver.getCurrentUrl();

		companytextbox.click();

		sendKeys2(companytextbox, CommonStrings.Company_DC.getValue(), company, CommonStrings.Company_AC.getValue(),

				CommonStrings.Company_AR.getValue(), "Company");

		sendKeys2(usernametextbox, CommonStrings.UserName_DC.getValue(), userNme, CommonStrings.UserName_AC.getValue(),

				CommonStrings.UserName_AR.getValue(), "User Id");

		sendKeys2(passwordtextbox, CommonStrings.Password_DC.getValue(), pwd, CommonStrings.Password_AC.getValue(),

				CommonStrings.Password_AR.getValue(), "Password");

		click2(loginbtn, CommonStrings.Loginbutton_DC.getValue(), CommonStrings.Loginbutton_AC.getValue(),

				CommonStrings.Loginbutton_AR.getValue(), "Login button");

//		String multisessionURL = driver.getCurrentUrl();

		if (driver.getCurrentUrl().contains("MultiSessionLoginCheck")) {
			TimeUtil.shortWait();
			click2(yesBtn, "Click on Multisession button", "Multisession button should be clicked",
					"Multisession button", "Multisession button");
		}

//		if (currentURL == null || (!currentURL.equals(ConfigsReader.getPropValue("PlantselectionURL_310"))
//				&& !currentURL.equals(ConfigsReader.getPropValue("epiq320plantselectionURL")))) {
//			TimeUtil.shortWait();
//			click2(multiSession_Button, "Click on Multisession button", "Multisession button should be clicked",
//					"Multisession button", "Multisession button");
//		}

		return new PlantselectionPage();

	}

	public void loginToSSOApplication(String company, String userNme, String pwd) {

		waitForPageToLoad(1000);

		sendKeys2(companytextbox, CommonStrings.Company_DC.getValue(), company, CommonStrings.Company_AC.getValue(),
				CommonStrings.Company_AR.getValue(), "Company");

		sendKeys2(sso_Usernametexbox, CommonStrings.UserName_DC.getValue(), userNme,
				CommonStrings.UserName_AC.getValue(), CommonStrings.UserName_AR.getValue(), "User Id");

		sso_Passwordtexbox.click();

		sendKeys2(sso_Passwordtexbox, CommonStrings.Password_DC.getValue(), pwd, CommonStrings.Password_AC.getValue(),
				CommonStrings.Password_AR.getValue(), "Password");

		click2(sso_Loginbutton, CommonStrings.Loginbutton_DC.getValue(), CommonStrings.Loginbutton_AC.getValue(),
				CommonStrings.Loginbutton_AR.getValue(), "Login button");

		String currentURL = driver.getCurrentUrl();

		if (currentURL.equals(ConfigsReader.getPropValue("SSO_Multisession"))) {

			waitForElementVisibile(yesBtn);

			yesBtn.click();
		}
	}

	public void docsiqlogout() {

		switchToDefaultContent(driver);

		TimeUtil.mediumWait();

		click2(logoutbtn, "Click on Logout button.",
				"<div><b>*</b> Logout button should be clicked.</div>"
						+ "<div><b>*</b> Login page should be displayed.</div>",
				"Logout button.</div>" + "<div><b>*</b> Login page is displayed.</div>", "Logout button");

		TimeUtil.mediumWait();
	}
}
