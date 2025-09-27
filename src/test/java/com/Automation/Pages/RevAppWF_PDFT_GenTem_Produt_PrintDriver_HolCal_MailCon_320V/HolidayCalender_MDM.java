package com.Automation.Pages.RevAppWF_PDFT_GenTem_Produt_PrintDriver_HolCal_MailCon_320V;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.Automation.Base.ActionEngine;
import com.Automation.Base.LocatorsRepository;

public class HolidayCalender_MDM extends ActionEngine {

	@FindBy(xpath = LocatorsRepository.icon_MDM)
	WebElement icon_MDM;

	@FindBy(xpath = LocatorsRepository.menu_master_MDM)
	WebElement menu_Master;

	@FindBy(xpath = LocatorsRepository.Custom_HolidayCalendar)
	WebElement menu_CustomHolidayCalendar;

	@FindBy(xpath = LocatorsRepository.Standard_HolidayCalendar)
	WebElement menu_StandardHolidayCalendar;

	@FindBy(xpath = LocatorsRepository.Weekend_HolidayCalendar)
	WebElement menu_WeekendHolidayCalendar;
	
	@FindBy(xpath = LocatorsRepository.Custom_HolidayCalendar_Registration)
	WebElement menu_CustomHolidayCalendar_Registration;

	@FindBy(xpath = LocatorsRepository.Standard_HolidayCalendar_Registration)
	WebElement menu_StandardHolidayCalendar_Registration;

	@FindBy(xpath = LocatorsRepository.Weekend_HolidayCalendar_Registration)
	WebElement menu_WeekendHolidayCalendar_Registration;
	
	@FindBy(xpath = LocatorsRepository.Custom_HolidayCalendar_AuditTrails)
	WebElement menu_CustomHolidayCalendar_AuditTrails;

	@FindBy(xpath = LocatorsRepository.Standard_HolidayCalendar_AuditTrails)
	WebElement menu_StandardHolidayCalendar_AuditTrails;

	@FindBy(xpath = LocatorsRepository.Weekend_HolidayCalendar_AuditTrails)
	WebElement menu_WeekendHolidayCalendar_AuditTrails;
	
	// ---------------Custom Holidays Calendar& Standard Calendar---------------

	@FindBy(xpath="//span[@id='MainTitle']/parent::div/parent::div")
	WebElement heading_CustomCalendar;
	
	@FindBy(xpath="//label[@id='MST_CAL_CTF_001_title']")
	WebElement label_UniqueCode;
	
	@FindBy(xpath="//input[@id='MST_CAL_CTF_001']/preceding-sibling::div")
	WebElement value_UniqueCode;
	
	//-----Plant Selection
	@FindBy(xpath="//label[@id='MST_CAL_CTF_006_title']")
	WebElement label_plant;
	
	@FindBy(xpath="//button[@id='MST_CAL_CTF_006']")
	WebElement button_AddItemPlant;
	
	@FindBy(xpath="//span[@id='pageTitle'][text()=' Plant']")
	WebElement heading_plant;
	
	@FindBy(xpath="//input[@name='UniqueCode']")
	WebElement searchfilter_uniqueCodePlant;
	
	@FindBy(xpath="//input[@name='Description']")
	WebElement searchfilter_DescriptionPlant;
	
	@FindBy(xpath="//span[@id='btnClientSearch']")
	WebElement searchThisPage;
	
	@FindBy(xpath="//span[@id='btnAdvSearch']")
	WebElement advancedSearch;
	
	@FindBy(xpath="//div[@id='quickSearch']/following-sibling::span")
	WebElement button_ClosePlant;
	
	@FindBy(xpath="//button[@id='btnOk']")
	WebElement button_OkPlant;
	
	@FindBy(xpath="//button[@id='btnCancel']")
	WebElement button_CancelPlant;
	
	@FindBy(xpath="//button[@id='btnSubmitListFilter']")
	WebElement button_ApplyPlant;
	
	//-------- Year
	@FindBy(xpath="//label[@id='MST_CAL_CTF_005_title']")
	WebElement label_Year;
	
	@FindBy(xpath="//span[@id='select2-MST_CAL_CTF_005-container']")
	WebElement dropDown_Year;
	
	@FindBy(xpath="/html/body/span/span/span[1]/input")
	WebElement textBox_Year;
	
	@FindBy(xpath="//ul[@id='select2-MST_CAL_CTF_005-results']/child::li[1]")
	WebElement year_selection;
	
	//---Hoildays
	@FindBy(xpath="//div[@id='dataReoccurringObject']/div/label")
	WebElement label_Holidays;
	
	@FindBy(xpath="//div[@id='dataMonthTemplate']/descendant::th[text()='Date ']")
	WebElement label_date;
	
	@FindBy(xpath="//div[@id='dataMonthTemplate']/descendant::th[text()='Month']")
	WebElement label_month;
	
	@FindBy(xpath="//div[@id='dataMonthTemplate']/descendant::th[text()='Description']")
	WebElement label_Description;
	
	@FindBy(xpath="//*[@id='dataMonthTemplate']/table/thead/tr/th[4]/i")
	WebElement button_addHolidays;
	
	@FindBy(xpath="//*[@id='dataMonthTemplate']/table/tbody/tr/td[4]/i")
	WebElement button_removeHolidays;
	
	@FindBy(xpath="//*[@id='select2-ccus-container']")
	WebElement dropdownDate;
	
	@FindBy(xpath="//*[@id='select2-r5jb-container']")
	WebElement dropdown_Month;
	
	@FindBy(xpath="//*[@id='dataMonthTemplate']/table/tbody/tr/td[3]/input")
	WebElement textBox_Description;
	
	@FindBy(xpath="//*[@id='StdRemarks_container']/div[1]/label")
	WebElement label_remarksReasons;
	
	@FindBy(xpath="//*[@id='txtRemarks']")
	WebElement textBox_remarksReasons;
	
	@FindBy(xpath="//*[@id='StdRemarks_container']/div[2]/div/a")
	WebElement add_remaks;
	
	@FindBy(xpath="//*[@id='existingList']")
	WebElement button_viewExisting;
	
	@FindBy(xpath="//*[@id='screenactionbuttons_1']/child::button[@id='btnSave']")
	WebElement button_Save;
	
	@FindBy(xpath="//*[@id='screenactionbuttons_1']/child::button[@id='btnSubmit']")
	WebElement button_Submit;
	
	
	//-------------------Standard Holidays-------------
	@FindBy(xpath="//label[@id='MST_CAL_CTF_003_title']")
	WebElement label_Weekends;
	
	@FindBy(xpath="//input[@id='MST_CAL_CTF_003_0']/following-sibling::label")
	WebElement option_Sunday;
	
	@FindBy(xpath="//input[@id='MST_CAL_CTF_003_6']/following-sibling::label")
	WebElement option_saturday;
	
//	@FindBy(xpath="")
//	WebElement ;
//	
//	@FindBy(xpath="")
//	WebElement ;
	
}
