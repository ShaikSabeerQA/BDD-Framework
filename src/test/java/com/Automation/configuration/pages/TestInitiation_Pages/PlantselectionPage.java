package com.Automation.configuration.pages.TestInitiation_Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.Automation.Base.ActionEngine;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.TimeUtil;

public class PlantselectionPage extends ActionEngine {

//---New Srver Build Plant-SP MASTER PLANT ( SPPM )
// Change plant name according to the buill execution

//	@FindBy(id = "selectPlant_36")
//	WebElement plant_button;
//	@FindBy(id = "selectPlant_35")
//	WebElement plant2_button;
	

//---New Server Build Plant-SP DMS PLANT
//
	@FindBy(id = "selectPlant_28")
	WebElement plant_button;

	@FindBy(id = "selectPlant_27")
	WebElement plant2_button;

	//--Exemed plants
//	@FindBy(id = "selectPlant_34")
//	WebElement plant_button;
//
//	@FindBy(id = "selectPlant_35")
//	WebElement plant2_button;
	
	//--Amneal plants
//	@FindBy(id = "selectPlant_2")
//	WebElement plant_button;
//
//	@FindBy(id = "selectPlant_3")
//	WebElement plant2_button;
	
	@FindBy(id = "selectPlant_149")
	WebElement plant320_button;

	@FindBy(id = "selectPlant_149")
	WebElement plant2320_button;

	@FindBy(id = "company")
	WebElement companyTxtBx;

	@FindBy(id = "username")
	WebElement userNameTxtBx;

	@FindBy(id = "password")
	WebElement passwordTxtBx;

	@FindBy(id = "btnSubmit")
	WebElement loginBtn;

	// This initElements method will create all WebElements
	public PlantselectionPage() {
		PageFactory.initElements(driver, this);
	}

	public void plantSelection() {

//		WebElement plantSelection = driver.findElement(By.xpath("//span[@class='text-ellipsis plant-text' and text()='"
//				+ testData.get("") + " ( " + testData.get("") + "']"));

		WebElement plantSelection = driver.findElement(By.xpath("//span[@class='text-ellipsis plant-text' and text()='"
				+ ConfigsReader.getPropValue("maintenancePlantSelection").trim() + "']"));

		TimeUtil.shortWait();

		click2(plantSelection, "Choose the required Plant and click on plant button.",
				"<div><b>*</b> Plant button should be clicked.</div><div><b>*</b> Home page should be displayed.</div>",
				"plant button.</div>" + "<div><b>*</b> Home page is displayed.</div>", "Plant button");
	}

	public void plant1() {

		TimeUtil.shortWait();

		click2(plant_button, "Choose the required Plant and click on plant button.",
				"<div><b>*</b> Plant button should be clicked.</div><div><b>*</b> Home page should be displayed.</div>",
				"plant button.</div>" + "<div><b>*</b> Home page is displayed.</div>", "Plant button");
	}

	public void plant2() {

		click2(plant2_button, "Choose the required Plant and click on plant button.",
				"<div><b>*</b> Plant button should be clicked.</div><div><b>*</b> Home page should be displayed.</div>",
				"plant button.</div>" + "<div><b>*</b> Home page is displayed.</div>", "Plant button");
	}

	public void plant1_320() {

		click2(plant320_button, "Choose the required Plant and click on plant button.",
				"<div><b>*</b> Plant button should be clicked.</div><div><b>*</b> Home page should be displayed.</div>",
				"plant button.</div>" + "<div><b>*</b> Home page is displayed.</div>", "Plant button");
	}

	public void plant2_320() {

		click2(plant2320_button, "Choose the required Plant and click on plant button.",
				"<div><b>*</b> Plant button should be clicked.</div><div><b>*</b> Home page should be displayed.</div>",
				"plant button.</div>" + "<div><b>*</b> Home page is displayed.</div>", "Plant button");
	}
}