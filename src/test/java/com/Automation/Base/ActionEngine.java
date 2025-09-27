package com.Automation.Base;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.InputEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.file.Paths;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.hwpf.usermodel.DateAndTime;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import org.testng.util.TimeUtils;

import com.Automation.Utils.CommonStrings;
import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.Constants;
import com.Automation.Utils.DocumentText;
import com.Automation.Utils.TimeUtil;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;

public class ActionEngine extends PageInitializer {// TestEngine_Security_test
	String Currentdate = getCurrentDate("dd MMM yyyy");
	static SoftAssert soft = new SoftAssert();
	public static String tempPwd = "";
	
	public static String currentDate = getCurrentDate("dd MMM yyyy");
	public JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
	public static double screenshotCounter = 0;
	String modifiedMarkup;
	public static String initEsignUserName = "";
	protected static int n = 0;
	public static Properties prop = ConfigsReader.readProperties("./configs/configuration.properties");
	public static String currentDateProductAudiitTrails = getCurrentDate("dd MMM yyyy");
	public static String tomorrowDateProductAuditTrails = getTomorrowDate("dd MMM yyyy");
	protected static String initiatorUser = null;
	protected static String reviewer1User = null;
	protected static String reviewer2User = null;
	protected static String aproverUser = null;
	public static String uniqueCode = "";
	public static String revisionUniqueCode = "";
	public static String correctionUniqueCode = "";
	public static String extensionOfReviewDateUniqueCode = "";
	public static String documentStatusChangeUniqueCode = "";
	public static String printRequestUniqeCode = "";
	public static String rePrintRequestUniqeCode = "";

	public static String RevisionORCorrectionFlow = "";
	public static String CFT = "";
	public static String reprintRequestUniqeCode = "";
	public static Map<String, String> uniqueCodeMap = new HashMap<>();
	public static String documentTransferUniqueCode = "";
	public static String TransferuniqueCode = "";
	public static boolean isElemetPresent;

	public static String ADCR_UniqueCode = "";

	public ActionEngine(String url) {

		super(url);
	}

	public ActionEngine() {

	}

	// ================Method to send values in to fields in OQ
	// Format=============================//
	/**
	 * Enters text into a text box and logs the step details.
	 *
	 * @param element            The WebElement representing the text box.
	 * @param stepDescription    Description of the step being performed.
	 * @param text               The text to be entered into the text box.
	 * @param acceptanceCriteria The acceptance criteria for the step.
	 * @param actualResult       The actual result of the step.
	 *
	 *                           This method enters text into a text box, clears the
	 *                           element, and logs the step details. It also
	 *                           attaches a screenshot of the step.
	 *
	 */
	
	public void sendTextWithouHighlight3(WebElement element, String stepDescription, String text,
			String acceptanceCriteria, String actualResult) {
		try {
			n = n + 1;
			element.clear();
//				highLightEle(driver, element, test);
			String[][] data = {
					{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>",
							"<b>Actual Result</b>", },
					{ String.valueOf(n), stepDescription, acceptanceCriteria,
							"Successfully " + "</br>" + " entered " + "<font color=#24d5d8>" + "<b>" + text + "</b>"
									+ "</font>" + "</br>" + " as a " + "<b>" + actualResult + "</b>" + "</br>"
									+ " in a textBox" } };
			Markup tableMarkup = MarkupHelper.createTable(data);
			String modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());
			test.log(Status.PASS, modifiedMarkup);
			element.sendKeys(text);
			captureScreen(driver, true, actualResult);
//					jsExecutor.executeScript("arguments[0].style.border=''", element);
		} catch (Exception e) {
			test.log(Status.FAIL,
					" <b>Step No. " + n + "</b> " + " Failed to enter data in " + "</br>" + actualResult + " textBox");
			test.log(Status.FAIL, "Exception :" + e.getMessage());
		}
	}

	// ================Method to send values in to fields in OQ
	// Format=============================//

	/**
	 * Enters text into a text box and logs the step details.
	 *
	 * @param element            The WebElement representing the text box.
	 * @param stepDescription    Description of the step being performed.
	 * @param text               The text to be entered into the text box.
	 * @param acceptanceCriteria The acceptance criteria for the step.
	 * @param actualResult       The actual result of the step.
	 *
	 *                           This method enters text into a text box, clears the
	 *                           element and logs the step details. It also attaches
	 *                           a screenshot of the step.
	 *
	 */
	public void sendKeys2(WebElement element, String stepDescription, String text, String acceptanceCriteria,
			String actualResult) {
		try {
			n = n + 1;
			element.clear();
			String[][] data = {
					{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>",
							"<b>Actual Result</b>", },
					{ String.valueOf(n), stepDescription, acceptanceCriteria, "Successfully " + "</br>" + "entered "
							+ "<b>" + text + "</b>" + "</br>" + " as a " + actualResult + "</br>" + " textBox" } };
			Markup tableMarkup = MarkupHelper.createTable(data);
			String modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());
			test.log(Status.PASS, modifiedMarkup);
			element.sendKeys(text);
			captureScreen(driver, true, actualResult);
//			jsExecutor.executeScript("arguments[0].style.border=''", element);
		} catch (Exception e) {
			test.log(Status.FAIL,
					" <b>Step No. " + n + "</b> " + " Failed to enter data in " + "</br>" + actualResult + " textBox");
			test.log(Status.FAIL, "Exception :" + e.getMessage());
		}
	}

	// ==================================CLose Window
	// Pop-Up========================================================
	/**
	 * Method to Close the Window Pop-up Using Robot Class
	 */
	public void closeWindowApp() {

		try {
			Robot rb;
			rb = new Robot();
			TimeUtil.mediumWait();
			rb.keyPress(KeyEvent.VK_ALT);
			rb.keyPress(KeyEvent.VK_F4);
			rb.keyRelease(KeyEvent.VK_F4);
			rb.keyRelease(KeyEvent.VK_ALT);

		} catch (Exception e) {
		}
	}

	// ==============================Click on
	// Element======================================================

	/**
	 * Method to Click an Element Using Action Class
	 *
	 * @param ele
	 */
	public void clickOnElement(WebElement ele) {

		Actions actions = new Actions(driver);
		actions.moveToElement(ele).click().perform();
	}

	// ==========================Method for Modify Column
	// Width====================================//

	/**
	 * Modifies the column width of a table in HTML markup.
	 *
	 * @param originalMarkup The original HTML markup of the table.
	 * @return The modified HTML markup with adjusted column widths.
	 *
	 *         This method modifies the column widths of the table in the provided
	 *         HTML markup. It adjusts the width of the table to 100 pixels and the
	 *         width of table headers to 25 pixels. It also sets a maximum width of
	 *         25 pixels for table data cells and adjusts their alignment and word
	 *         wrapping.
	 *
	 */

	private static String modifyColumnWidth(String originalMarkup) {

		// Add CSS style to adjust the column width

		String modifiedMarkup = originalMarkup.replaceAll("<table>", "<table style=\"width: 100px;\">");

		modifiedMarkup = modifiedMarkup.replaceAll("<th>", "<th style=\"width: 25px\"; >");

		modifiedMarkup = modifiedMarkup.replaceAll("<td>",

				"<td style=\"max-width: 25px; vertical-align:top!important; word-break: break-all; white-space: normal; word-break: keep-all\";>");

		return modifiedMarkup;

	}
	// =======================Method to click Web Element in OQ
	// Format====================================//

	/**
	 * Clicks on a WebElement and logs the step details.
	 *
	 * @param element            The WebElement to be clicked.
	 * @param stepDescription    Description of the step being performed.
	 * @param acceptanceCriteria The acceptance criteria for the step.
	 * @param actualResult       The actual result of the step.
	 * @param actualScreenshot   The actual screenshot of the step.
	 *
	 *                           This method clicks on a WebElement, highlights it,
	 *                           and logs the step details. It also attaches a
	 *                           screenshot of the step before and after the click.
	 *
	 */
	public void click3(WebElement element, String stepDescription, String acceptanceCriteria, String actualResult,
			String scName) {
		try {
			n = n + 1;
			highlightElement2(element);
			String[][] data = {
					{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>",
							"<b>Actual Result</b>" },
					{ String.valueOf(n), "Click on " + stepDescription, acceptanceCriteria,
							"Successfully clicked on " + actualResult } };
			Markup tableMarkup = MarkupHelper.createTable(data);
			String modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());
			test.log(Status.PASS, modifiedMarkup);
			captureScreen(driver, true, actualResult, scName);
			element.click();
		} catch (Exception e) {
			n = n + 1;
			test.log(Status.FAIL, " <b>Step No. " + n + "</b> " + " Failed to click " + "</br>" + actualResult);
			test.log(Status.FAIL, "Exception :" + e.getMessage());
		}
	}

	// ======================Method for Validate Multiple Date
	// Formats=========================//

	/**
	 * Validates multiple date formats for a given WebElement.
	 *
	 * @param dateInput The WebElement containing the date.
	 *
	 *                  This method validates multiple date formats for the
	 *                  specified WebElement. It iterates through a list of date
	 *                  formats and checks if the date in the WebElement matches any
	 *                  of them. If a valid date format is found, it prints a
	 *                  message indicating the format is valid, highlights the
	 *                  WebElement, captures a screenshot, and prints the actual
	 *                  date value.
	 */

	public static void validateMultipleDateFormats(WebElement dateInput) {

		List<String> dateFormats = Arrays.asList(

				"yyyy-MM-dd", "MM/dd/yyyy", "dd-MM-yyyy", "yyyy/MM/dd", "dd/MM/yyyy", "dd MMM yyyy", "dd-MM-yy",
				"yyyy MMM dd", "MMM dd, yyyy", "dd-MMM-yyyy", "dd MMMM yyyy", "MMMM dd, yyyy", "yy-MM-dd", "MM/dd/yy",
				"yy/MM/dd", "dd/MM/yy", "yy MMM dd", "MMM yy dd", "yy dd MMM", "dd yy MMM", "MMM dd yyyy", "dd.MM.yyyy",
				"yyyy dd MMM", "dd MMMM yy", "yy MMMM dd", "MMMM dd yy", "dd/MMM/yyyy", "dd-MMM-yy", "MMM dd, yy",
				"dd MMMM, yyyy", "yyyy/MMM/dd", "dd.MM.yy"
		// Add other formats as needed
		);

		for (String dateFormat : dateFormats) {

			boolean isValid = validateDateFormat(dateInput, dateFormat);

			if (isValid) {

				System.out.println("Date format: " + dateFormat + " is valid.");
				verifyCaptionContains(dateInput, dateFormat, " Date");
				waitForElementVisibile(dateInput);
				highLightEle(driver, dateInput, dateInput.getText(), test);
				captureScreen(driver, true, dateInput.getText());
				String actualCaptionValue = dateInput.getText().trim();
				System.out.println("Date format:" + actualCaptionValue);

				break;
			} else {
				System.out.println("Date format: " + dateFormat + " is not valid.");
			}
		}
	}

	// =================================Method for Validate Date
	// Format=================================//
	/**
	 * Validates if the date format of a WebElement matches the specified date
	 * format string.
	 *
	 * @param dateInput  The WebElement containing the date.
	 * @param dateFormat The expected date format string (e.g., "dd-MM-yyyy").
	 * @return true if the date format matches the specified format, false
	 *         otherwise.
	 *
	 *         This method retrieves the current date in the specified format and
	 *         compares it with the text in the WebElement. If the text in the
	 *         WebElement matches the current date format, it returns true;
	 *         otherwise, it returns false.
	 *
	 */

	public static boolean validateDateFormat(WebElement dateInput, String dateFormat) {
		try {

			String currentDateStr = new SimpleDateFormat(dateFormat).format(new Date());

			String enteredDateStr = dateInput.getText().trim();

			if (enteredDateStr.contains(currentDateStr)) {
				System.out.println("Date format: " + dateFormat + " is valid.");
				return true;

			} else {
				// System.out.println("Date format: " + dateFormat + " is not valid.");
				return false;
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	// ===============================Audit Trails
	// Validation========================================
	/**
	 * Method for Audit Trails Initiation Validations
	 */

	public void auditTrailInitiation(WebElement lblInitiated, WebElement initiated_By, WebElement initiation_Date,

			WebElement lblinitiationRemarks, WebElement initiationRemarks) {
		scrollToViewElement(lblInitiated);
		verifyExactCaption(lblInitiated, Constants.INIT_ACTION_LBL, "Initiated");
		verifyExactCaption(initiated_By, initiatorUser, "Initiated By");
		verifyCaptionContains(initiation_Date, currentDate, "currentDate");
		verifyExactCaption(lblinitiationRemarks, Constants.EVENTS_REMARKS_REASON, "Remarks/Reasons");
		verifyCaptionContains(initiationRemarks, Constants.BLANK_REMARK, "Remarks Reasons Value");

	}

	// ===============================Audit Trails
	// Validation========================================
	/**
	 * Method for Audit Trails Return Validations
	 */

	public void auditTrailReturned(WebElement lblReturned, WebElement returned_By, WebElement returned_Date,
			WebElement lblReturnedRemarks, WebElement returnedRemarks) {
		scrollToViewElement(lblReturned);
		verifyExactCaption(lblReturned, CommonStrings.RETURN_ACTION_LBL.getValue(), "Returned");

//				highLightElement(driver, initiatedBy, "initiatedBy", test);

		verifyExactCaption(returned_By, initEsignUserName, "skumar4.4(4)");// User

		verifyCaptionContains(returned_Date, currentDate, "currentDate");

//				highLightElement(driver, initiateddate, "initiateddate", test);

		verifyExactCaption(lblReturnedRemarks, CommonStrings.EVENTS_REMARKS_REASON.getValue(), "Remarks/Reasons");

		highLightElement(driver, returnedRemarks, "Remarks_Reasons", test);// remarks

	}

	// ===============================Audit Trails Re-Initiation
	// Validation========================================
	/**
	 * Method for Audit Trails Re-Initiation Validations
	 */
	public void auditTrailReInitiated(WebElement lblRe_Initiated, WebElement reinitiated_By,
			WebElement reinitiated_Date, WebElement lblRe_initiatedRemarks, WebElement reinitiatedRemarks) {
//				scrollToViewElement(lblRe_Initiated);
		verifyExactCaption(lblRe_Initiated, CommonStrings.RE_INITIATE_ACTION_LBL.getValue(), "Re-Initiation");

//				highLightElement(driver, initiatedBy, "initiatedBy", test);

		verifyExactCaption(reinitiated_By, initEsignUserName, "skumar5.5(5)");// User

		verifyCaptionContains(reinitiated_Date, currentDate, "currentDate");

		verifyExactCaption(lblRe_initiatedRemarks, CommonStrings.EVENTS_REMARKS_REASON.getValue(), "Remarks/Reasons");

		highLightElement(driver, reinitiatedRemarks, "Remarks_Reasons", test);// remarks
	}

	// ===============================Audit Trails Approval
	// Validation========================================
	/**
	 * Method for Audit Trails Approval Validations
	 */

	public void auditTrailApproval(WebElement lblApproved, WebElement approved_By, WebElement approved_Date,
			WebElement lblApprovedRemarks, WebElement approvedRemarks) {
		scrollToViewElement(lblApproved);
		verifyExactCaption(lblApproved, CommonStrings.APPROVE_ACTION_LBL.getValue(), "Approved");
		verifyExactCaption(approved_By, aproverUser, "Approved By");
		verifyCaptionContains(approved_Date, currentDate, "currentDate");
		verifyExactCaption(lblApprovedRemarks, Constants.EVENTS_REMARKS_REASON, "Remarks/Reasons");
		verifyExactCaption(approvedRemarks, Constants.APPROVE_ACTION_LBL, "Remarks/Reasons");

	}

	// ===============================Audit Trails Drop
	// Validation========================================
	/**
	 * Method for Audit Trails Drop Validations
	 */
	public void auditTrailDropped(WebElement lblDropped, WebElement dropped_By, WebElement dropped_Date,
			WebElement lblDroppedRemarks, WebElement droppedRemarks) {
//				scrollToViewElement(lblDropped);
		verifyExactCaption(lblDropped, CommonStrings.DROP_ACTION_LBL.getValue(), "Dropped");

//				highLightElement(driver, initiatedBy, "initiatedBy", test);

		verifyExactCaption(dropped_By, CommonStrings.DROP_ACTIONBY_VAL.getValue(), "skumar4.4(4)");// User
		currentDate = getCurrentDate("dd-MMM-yyyy");
//				System.out.println(Currentdate);
//				getCurrentDate_1();
		verifyCaptionContains(dropped_Date, currentDate, "currentDate");

//				highLightElement(driver, initiateddate, "initiateddate", test);

		verifyExactCaption(lblDroppedRemarks, CommonStrings.EVENTS_REMARKS_REASON.getValue(), "Remarks/Reasons");

		highLightElement(driver, droppedRemarks, "Remarks_Reasons", test);// remarks
	}

	// ===============================Download Document through Chrome and
	// Edge========================================
	/**
	 * This method simulates keyboard actions to handle download prompts in Chrome
	 * and Edge browsers. For Chrome, it presses the Tab key once and then the Enter
	 * key. For Edge, it presses the Tab key multiple times before pressing the
	 * Enter key.
	 *
	 * @throws AWTException         If the Robot instance cannot be created.
	 * @throws InterruptedException If the thread is interrupted during sleep.
	 */
	public void robotForEdgeAndChromeDocumentDownLoadList() throws AWTException, Throwable {
		Robot robot = new Robot();
		String value = ConfigsReader.getPropValue("BrowserName");
		if (value.equals("chrome")) {
			robot.keyPress(KeyEvent.VK_TAB);
			Thread.sleep(1000);
			robot.keyRelease(KeyEvent.VK_TAB);
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

		} else {
			for (int i = 1; i <= 10; i++) {

				robot.keyPress(KeyEvent.VK_TAB);
				Thread.sleep(1000);
				robot.keyRelease(KeyEvent.VK_TAB);
			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

		}
	}

	// ======================================List of
	// Names====================================================//
	/**
	 * This method iterates over the first 6 columns of a table located by the xpath
	 * "//div[@id='ListTab_wrapper']/descendant::thead/tr/th". For each column, it
	 * checks if the header element is displayed, waits for the element to be
	 * visible, and then highlights it.
	 */

	public static void MyDocTasksListTabNames() {

		for (int i = 1; i <= 6; i++) {
//			for (int j = 10; j <= 20; j++) {

			WebElement ele = driver
					.findElement(By.xpath("//div[@id='ListTab_wrapper']/descendant::thead/tr/th[" + i + "]"));

//				WebElement ele2 = driver
//						.findElement(By.xpath("//div[@id='ListTab_wrapper']/descendant::thead/tr/th[" + j + "]"));

			if (ele.isDisplayed()) {
				waitForElementVisibile(ele);
				highLightElement(driver, ele, "MyDocTasksListTabNames", test);
			}
			if (!ele.isDisplayed())
				break;

//			break;

//			if (i2 == i && ele2.isDisplayed()) {
//				highLightElement(driver, ele2, "MyDocTasksListTabNames", test);
//				i2++;
//

//
//			break;
		}
	}

	// ================================Method to HighLight Displayed Element
	// Row============================
	/**
	 * Highlights all displayed elements in the first row of the specified table.
	 *
	 * This method iterates through the first row of the table and highlights each
	 * cell.
	 */
	public static void highlightDisplayedElementsInRow() {

//		List<WebElement> AudittrailNames = driver
//				.findElements(By.xpath("(//div[@class='table'])[1]/descendant::tr"));
		for (int i = 1; i <= 1; i++) {
//	WebElement ele=driver.findElement(By.xpath("(//div[@class='table'])["+i+"]/descendant::tr/th"));
			List<WebElement> AudittrailNames = driver
					.findElements(By.xpath("//div[@class='table'])[1]/descendant::tr/th"));

			if (!AudittrailNames.isEmpty()) {

				int j;

				for (j = 1; j <= AudittrailNames.size(); j++) {
					System.out.println(AudittrailNames.size());

					WebElement auditTrail = driver
							.findElement(By.xpath("(//div[@class='table'])[1]/descendant::tr/th[" + j + "]"));

//				highLightElement(driver, auditTrail, "auditTrail", test);
					highLightElement(driver, auditTrail, "auditTrail", test);

				}

			}
		}

	}
	// ===============================Select Preview
	// Document============================

	/**
	 * Method to Select the Preview Document
	 */
	public static void selectPreviewDocument() {

		List<WebElement> docPreviewLink = driver.findElements(
				By.xpath("//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr/td/a"));

		if (!docPreviewLink.isEmpty()) {

			int i;

			for (i = 1; i <= docPreviewLink.size(); i++) {
				System.out.println(docPreviewLink.size());

				WebElement selectDocPreviewLink = driver.findElement(By.xpath(
						"//th[contains(text(),'Document List')]/../../following-sibling::tbody/tr[" + i + "]/td/a"));

//				highLightElement(driver, auditTrail, "auditTrail", test);
				waitForElementVisibile(selectDocPreviewLink);
				highLightElement(driver, selectDocPreviewLink, "selectDocPreviewLink", test);
				click(selectDocPreviewLink, "selectDocPreviewLink");
				scrollDownMethodUsingFor();
				scrollUpMethodUsingFor();

			}

		}

	}

	// ==============================Click Date After 6
	// Days================================================

	/**
	 * Method to click Date 6 Date Onwards
	 *
	 * @param driver
	 */

	public static void clickDateAfter6Days(WebDriver driver) {
		// Get the current date
		Calendar calendar = Calendar.getInstance();

		// Add 6 days to the current date
		calendar.add(Calendar.DAY_OF_MONTH, 6);

		// Get the date in the desired format
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		String sixDaysLater = df.format(calendar.getTime());

		// Find the date element for 6 days later
		WebElement date = driver.findElement(By.xpath("//td[@data-date='" + sixDaysLater + "']"));

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.elementToBeClickable(date));
		date.click();
	}

	// =========================================Verify Sign Unique
	// Code=============================================
	/**
	 * Method to perform Validations for Sign Unique Code
	 *
	 * @param confirmationHeading
	 * @param Confirmationtext
	 * @param btnDonePopUp
	 */
	public void verifyeSignUniqueCode(WebElement confirmationHeading, WebElement Confirmationtext,
			WebElement btnDonePopUp) {
		waitForClickability(confirmationHeading);
		highLightElement(driver, confirmationHeading, confirmationHeading.getText(), test);
		jsClick(confirmationHeading, "eSignConfirmation_H");
		waitForElementVisibile(Confirmationtext);
		jsClick(Confirmationtext, "txtConfirmationEsignPopUp");
		TimeUtil.shortWait();
		WebElement getcode = driver.findElement(By.xpath("//span[@class='confirmation_text']"));
		String getCode = getcode.getText();
		System.out.println(getCode);
		TimeUtil.shortWait();
		verifyCaptionContains(Confirmationtext, getCode, getCode);
		highLightEle(driver, btnDonePopUp, "done button", test);
		jsClick(btnDonePopUp, "done Esign");

	}

	// =====================================HighLight unique
	// Code==============================================//
	/**
	 * Method to Highlight Unique Code
	 *
	 * @param confirmationHeading
	 * @param Confirmationtext
	 * @param btnDonePopUp
	 */
	public void HighlightUniqueCode(WebElement confirmationHeading, WebElement Confirmationtext,
			WebElement btnDonePopUp) {
		highLightElement(driver, confirmationHeading, confirmationHeading.getText(), test);
//		jsClick(confirmationHeading, "eSignConfirmation_H");
		waitForElementVisibile(Confirmationtext);
		highLightElement(driver, Confirmationtext, Confirmationtext.getText(), test);
//		jsClick(Confirmationtext, "txtConfirmationEsignPopUp");
		TimeUtil.shortWait();
		WebElement getcode = driver.findElement(By.xpath("//span[@class='confirmation_text']"));
		String getCode = getcode.getText();
		System.out.println(getCode);
		TimeUtil.shortWait();

//		verifyCaptionContains(Confirmationtext, getCode, getCode);
//		highLightEle(driver, btnDonePopUp, "done button", test);
//		click2(btnDonePopUp, "Click on Done button.",
//				"<div><b>*</b> Done button should be clicked.</div> "
//				+ "<div><b>*</b> Document Tasks Document List screen should be displayed.</div>",
//				"Done button.</div>" + "<div><b>*</b> Document Task Document List screen is displayed.</div>",
//
//				"Done button");

	}

	// =====================================ScrollDown======================================================//
	/**
	 * Method to Scroll Down for 100 MB
	 */

	public static void scrollDownMethodUsingFor100MB() {
		try {
			Robot robot = new Robot();

			for (int i = 0; i < 30; i++) {
				robot.keyPress(KeyEvent.VK_PAGE_DOWN);
				robot.delay(200); // add a delay of 1 second
				robot.keyRelease(KeyEvent.VK_PAGE_DOWN);
			}

		} catch (AWTException e) {
			e.printStackTrace();
		}
	}

	// =====================================Scroll
	// Up======================================================//
	/**
	 * Method to Scroll Up for 100 MB
	 */

	public static void scrollUpMethodUsingFor100MB() {
		try {
			Robot robot = new Robot();

			for (int i = 0; i < 30; i++) {
				robot.keyPress(KeyEvent.VK_PAGE_UP);
				robot.delay(300); // add a delay of 1 second
				robot.keyRelease(KeyEvent.VK_PAGE_UP);
			}

		} catch (AWTException e) {
			e.printStackTrace();
		}
	}

	// =====================================Scroll
	// Down======================================================//
	/**
	 * Method to Scroll Down for
	 */
	public static void scrollDownMethodUsingFor() {
		try {
			Robot robot = new Robot();

			for (int i = 0; i < 50; i++) {
				robot.keyPress(KeyEvent.VK_PAGE_DOWN);
				robot.delay(150); // add a delay of 1 second
				robot.keyRelease(KeyEvent.VK_PAGE_DOWN);
			}

		} catch (AWTException e) {
			e.printStackTrace();
		}
	}

	// =====================================Scroll
	// Up======================================================//
	/**
	 * Method to Scroll Up for
	 */
	public static void scrollUpMethodUsingFor() {
		try {
			Robot robot = new Robot();

			for (int i = 0; i < 50; i++) {
				robot.keyPress(KeyEvent.VK_PAGE_UP);
				robot.delay(150); // add a delay of 1 second
				robot.keyRelease(KeyEvent.VK_PAGE_UP);
			}

		} catch (AWTException e) {
			e.printStackTrace();
		}
	}

	// =====================================ScrollDown for Small
	// Document======================================================//
	/**
	 * Method to Scroll Down for Small Document
	 */

	public static void scrollDownMethodUsingForSmallDoc() {
		try {
			Robot robot = new Robot();

			for (int i = 0; i < 9; i++) {
				robot.keyPress(KeyEvent.VK_PAGE_DOWN);
				robot.delay(300); // add a delay of 1 second
				robot.keyRelease(KeyEvent.VK_PAGE_DOWN);
			}

		} catch (AWTException e) {
			e.printStackTrace();
		}
	}

	// =====================================Run Time Preview Scroll
	// Up======================================================//
	/**
	 * Method for Run TIme Preview Scroll Up
	 * 
	 * @throws InterruptedException
	 */

	public void runTimePreviewScrollUpAndDown() throws InterruptedException {

//		TimeUtil.longwait();
//		TimeUtil.longwait();
//		TimeUtil.longwait();
		TimeUtil.longwait();
		for (int i = 1; i <= 40; i++) {
			WebElement scrollnextPage = driver.findElement(By.xpath("//button[@id='next']"));
			scrollnextPage.click();
		}
//		TimeUtil.longwait();
//		TimeUtil.longwait();
//		TimeUtil.longwait();
		TimeUtil.longwait();
		for (int j = 1; j <= 40; j++) {
			WebElement scrollPreviousPage = driver.findElement(By.xpath("//button[@id='previous']"));
			scrollPreviousPage.click();
		}

	}

	// =====================================ScrollUp for Small
	// Document======================================================//
	/**
	 * Method to Scroll Up for Small Document
	 */
	public static void scrollUpMethodUsingForSmallDoc() {
		try {
			Robot robot = new Robot();

			for (int i = 0; i < 9; i++) {
				robot.keyPress(KeyEvent.VK_PAGE_UP);
				robot.delay(300); // add a delay of 1 second
				robot.keyRelease(KeyEvent.VK_PAGE_UP);
			}

		} catch (AWTException e) {
			e.printStackTrace();
		}
	}

	// =====================================Scroll======================================================//
	/**
	 * Method to Scroll
	 */
	public void scrollMethod2() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
	}

	// ==================================Robot Class to Close
	// Tab=================================================//

	/**
	 * Method to Close the Tab Using Robot Class
	 *
	 * @throws AWTException
	 * @throws Throwable
	 */
	public void robotToCloseTab() throws AWTException, Throwable {
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_TAB);
		r.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(1000);
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);

	}

	// =======================================Dcoument Scroll Up and Down
	// =========================================//

	/**
	 * Method to Scroll Up and Scroll Down Document
	 */
	public static void documentScrollUpDown() {

		WebElement pdf_element = driver.findElement(By.xpath("//div[@id='viewerContainer']//div[@id='textLayerID1']"));

		TimeUtil.mediumWait();

		JavascriptExecutor js = (JavascriptExecutor) driver;

		TimeUtil.shortWait();

		js.executeScript("arguments[0].scrollTop += 300", pdf_element);

		TimeUtil.shortWait();

		js.executeScript("arguments[0].scrollTop += 300", pdf_element);

		TimeUtil.shortWait();

		js.executeScript("arguments[0].scrollTop += 300", pdf_element);

		TimeUtil.shortWait();

		js.executeScript("arguments[0].scrollTop += 300", pdf_element);

		TimeUtil.shortWait();

		js.executeScript("arguments[0].scrollTop -= 300", pdf_element);

		TimeUtil.shortWait();

		js.executeScript("arguments[0].scrollTop -= 300", pdf_element);

		TimeUtil.shortWait();

		js.executeScript("arguments[0].scrollTop -= 300", pdf_element);

		TimeUtil.shortWait();

		js.executeScript("arguments[0].scrollTop -= 300", pdf_element);

	}

	// =========================================Element
	// Enabled=====================================================//

	/**
	 * Method to check Element Enabled or Not
	 *
	 * @param element
	 */

	public void elementEnabled(String element) {
		WebElement ele = driver.findElement(By.xpath(element));
		if (ele.isEnabled()) {
			System.out.println("element is enabled");
		} else if (!ele.isEnabled()) {
			ele.click();
			System.out.println("element clicked");
		} else {
			System.out.println("element not clicked");
		}
	}

	// ===============================Element Not
	// Interactable==================================================//

	/**
	 * Method to check Whether Element not Intractable
	 *
	 * @param element
	 */
	public void elementNotIntaractable(WebElement element) {
//		getWaitObject().until(ExpectedConditions.elementToBeClickable(element));
//		getWaitObject().until(ExpectedConditions. invisibilityOfElementLocated(By.id(element)));
//	//fix with JavaScript executor
		WebElement m = driver.findElement(By.id("element"));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].click();", m);

	}
	// =====================================Scroll to view
	// element===============================================//

	/**
	 * Method to Scroll TO View Element
	 *
	 * @param element
	 */
	public static void scrollToViewElement(WebElement element) {
		getJSExecutor().executeScript("arguments[0].scrollIntoView();", element);
	}

	// ====================================Scroll To Bottom
	// Page==================================================//

	/**
	 * Method to Scroll To Bottom Page
	 *
	 * @param driver
	 */
	public void scrollToBottomPage(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		TimeUtil.shortWait();
	}
	// ====================================Scroll To Up
	// Page==================================================//

	/**
	 * Method to Scroll To Up Page
	 *
	 * @param driver
	 */
	public void scrollUpPage(WebDriver driver) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(document.body.scrollHeight, 0)");
		TimeUtil.shortWait();
	}
	// =============================================Scroll=============================================================//

	/**
	 * Method to Scroll
	 *
	 * @param driver
	 */
	public void scroll() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollTo(0,300)", "");
	}
	// =================================Click the
	// Element========================================================//

	/**
	 * Clicks on the specified web element and captures a screenshot.
	 * 
	 * @param webElement    the web element to click on
	 * @param UIElementName the name of the UI element for logging purposes
	 */

	public static void click(WebElement element, String UIElementName) {

		try {

			waitForElementVisibile(element);

			// highLightEle(driver, element, UIElementName, test);

			element.click();

		} catch (TimeoutException e) {

			String errorMsg = "Element " + UIElementName + " was not found within the specified timeout period.";

			Assert.fail(errorMsg, e);

		} catch (WebDriverException e) {

			String errorMsg = "An exception occurred while clicking on " + UIElementName + ": " + e.getMessage();
			Assert.fail(errorMsg, e);
		}

	}
	// =====================================Click Global Search
	// =====================================================//

	/**
	 * Method to Click Global Search
	 *
	 * @param element
	 * @param elementName
	 */

	public static void clickInGlobalSearch(WebElement element, String elementName) {
		try {
			waitForElementVisibile(element);
			element.click();
			captureScreen(driver, true, elementName);
		} catch (TimeoutException e) {
			String errorMsg = "Element " + elementName + " was not found within the specified timeout period.";
			captureScreen(driver, true, elementName);
			Assert.fail(errorMsg, e);
		}

	}

	// ============================================Double
	// Click=======================================================//
	/**
	 * This method double clicks the specified element.
	 *
	 * @param driver        The WebDriver instance to use.
	 * @param element       The element to double click.
	 * @param UIElementName The name of the element.
	 * @return A boolean indicating whether the double click was successful.
	 */
	public static boolean doubleClick(WebDriver driver, WebElement element, String UIElementName) {
		try {
			waitForElementVisibile(element);
			highLightEle(driver, element, UIElementName, test);
			scrollToViewElement(element);
			TimeUtil.mediumWait();
			Actions actions = new Actions(driver);
//			actions.doubleClick(element).build().perform();
			actions.moveToElement(element).doubleClick().build().perform();

//			test.log(Status.PASS, "Double click action performed successfully on " + UIElementName + ".");
			return true;
		} catch (TimeoutException e) {
			String errorMsg = "Element " + UIElementName + " was not found within the specified timeout period.";
//			captureScreen(driver, true, UIElementName);
			Assert.fail(errorMsg, e);
			return false;
		} catch (WebDriverException e) {
			String errorMsg = "An exception occurred while double clicking on " + UIElementName + ": " + e.getMessage();
//			captureScreen(driver, true, UIElementName);
			Assert.fail(errorMsg, e);
			return false;
		}
	}

	// =======================================Initiated
	// Between======================================================//
	/**
	 * Method to Click Initiated Between Option
	 */

	public void initiatedBetweenAllOptions(WebElement searchByNew, WebElement searchByInitiatedBetweenDropdown,
			WebElement initiatedBtwnCalenderIcon, WebElement btnApplyApp, WebElement btnTotal_Records_Count,

			WebElement btnTotalRecordCountMsg, WebElement btnCloseTotal_RecordsCount, WebElement element,
			WebElement btnApply_Calendar_Date, WebElement advSearchbtn) {
		{
			for (int i = 1; i <= 6; i++) {

//				click(advSearchbtn, "advSearchbtn");
				waitForElementVisibile(searchByNew);
				click(searchByNew, "searchByNew");
				waitForElementVisibile(searchByInitiatedBetweenDropdown);
				click(searchByInitiatedBetweenDropdown, "searchByNewDropdown");
				click(initiatedBtwnCalenderIcon, "initiatedBtwnCalenderIcon");
				WebElement ele = driver.findElement(
						By.xpath("//div[@class='daterangepicker ltr show-ranges show-calendar opensleft']/div/ul/li["
								+ i + "]"));
				highLightElement(driver, ele, "ele", test);
				TimeUtil.shortWait();
				ele.click();

				click(btnApplyApp, "btnApplyApp");
				TimeUtil.shortWait();
				click(btnTotal_Records_Count, "btnTotalRecordCount");
				TimeUtil.shortWait();
				waitForElementVisibile(btnTotalRecordCountMsg);
				highlightElement(driver, btnTotalRecordCountMsg);
				TimeUtil.shortWait();
				waitForElementVisibile(btnCloseTotal_RecordsCount);
				jsClick(btnCloseTotal_RecordsCount, "btnCloseTotalRecordCount");

			}
		}
	}

	// ==================================================Select
	// Date================================================//
	/**
	 * Method to Select Date from Initiated
	 *
	 * @param element
	 */
	public static void selectDateInitiatedBtwn(WebElement element) {
		try {
			List<WebElement> previousDate = driver.findElements(By.xpath(
					"//body[1]//div/div[@class='drp-calendar left']/div/table/tbody/tr/td[contains(@class,'today')]/preceding-sibling::td[1]"));
			TimeUtil.shortWait();
			previousDate.get(0).click();

			TimeUtil.shortWait();
			List<WebElement> currentDate = driver.findElements(By.xpath(
					"//body[1]//div/div[@class='drp-calendar left']/div/table/tbody/tr/td[contains(@class,'today')]"));
			TimeUtil.shortWait();
			currentDate.get(0).click();
			TimeUtil.shortWait();

			element.click();
		} catch (Exception e1) {
			e1.printStackTrace();

		}
	}

	// =================================Future
	// Date===============================================================//
	/**
	 * Method to Select Future Date
	 *
	 * @param driver
	 * @param datePickerId
	 */
	public void selectFutureDate(WebDriver driver, String datePickerId) {
		@SuppressWarnings("unused")
		LocalDate currentDate = LocalDate.now();
//		 LocalDate futureDate = currentDate.plusDays(daysToAdd);
//		 DateTimeFormatter formatter = DateTimeFormatter.ofPattern(dateFormat);
		// String dateAsString = futureDate.format(formatter);
		@SuppressWarnings("unused")
		WebElement datePicker = driver.findElement(By.xpath(datePickerId));
		// datePicker.sendKeys(dateAsString);
	}

	// ===================================Close
	// Window============================================================//
	/**
	 * Method to Close Window Using Robot Class
	 *
	 * @param test
	 */

	public static void closeWindow(ExtentTest test) {

		Robot robo;
		try {
			robo = new Robot();
			robo.keyPress(KeyEvent.VK_ALT);
			Thread.sleep(2000);
			robo.keyPress(KeyEvent.VK_F4);
			Thread.sleep(1000);
			robo.keyRelease(KeyEvent.VK_ALT);
			robo.keyRelease(KeyEvent.VK_F4);
			Thread.sleep(1000);
			test.pass("Successfully closed the window.");
		}

		catch (Exception e) {

		}

	}
	// ==================================Remove
	// Focus============================================================//

	/**
	 * Method for Remove Focus
	 *
	 * @param element
	 */
	public static void removeFocus(WebElement element) {
		try {
			waitForElementVisibile(element);
			WebElement webElement = element;
			webElement.sendKeys(Keys.TAB);
			// test.log(Status.PASS, "Focus has been changed successfully.");
			if (prop.getProperty("ScreenCapture").equalsIgnoreCase("YES")) {
				// test.pass("The specified locator Webelement found in the given time
				// interval");
			}
		} catch (org.openqa.selenium.NoSuchElementException e) {
		} catch (org.openqa.selenium.TimeoutException e) {
			try {
				test.fail(
						"The specified locator Webelement not found in the given time interval: Please check the provided locator value");
			} catch (Exception e1) {
				e1.printStackTrace();
			}
		} catch (org.openqa.selenium.WebDriverException e) {

			try {

				test.fail("Step is get failed becuase of this exception:-------" + e.toString());

			} catch (Exception e1) {

				e1.printStackTrace();
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	// ===========================================Get
	// Size=========================================================//
	/**
	 * Method to get Size
	 * 
	 * @param element
	 * @return
	 */
	public static int getSize(List<WebElement> element) {
		return element.size();
	}

	// ========================================Send
	// Text=============================================================//
	/**
	 * Method that sends text to a given WebElement
	 * 
	 * @param element     the WebElement to send text to
	 * @param text        the text to send
	 * @param elementName a String representing the name of the element
	 */
	public static void sendText(WebElement element, String text, String elementName) {

		try {

			waitForElementVisibile(element);

			// highLightEle(driver, element, elementName, test);

			element.clear();

			element.sendKeys(text);

			test.log(Status.PASS, "Successfully entered \"" + text + "\" in the \"" + elementName + "\" textbox");

			captureScreen(driver, true, elementName);

		} catch (WebDriverException e) {

			test.log(Status.FAIL, "Failed to enter data in \"" + elementName + "\" textbox");

			test.log(Status.FAIL, "Exception: " + e.getCause().getMessage());

			String errorMsg = "Failed to enter data in \"" + elementName + "\" textbox" + e.getMessage();

			captureScreen(driver, true, elementName);

			Assert.fail(errorMsg, e);

		}

	}

	// ================================================ScreenShot==========================================================//
	/**
	 * Captures a screenshot of the current screen.
	 * 
	 * @param driver         The WebDriver instance to take the screenshot from.
	 * @param testCaseResult The result of the test case (true for pass, false for
	 *                       fail).
	 * @param elementName    The name of the UI element for which the screenshot is
	 *                       taken.
	 * @return The path to the saved screenshot file.
	 */
	public static String ScreenCapture(WebDriver driver, boolean testCaseResult, String elementName) {
		String screenshotPath = null;

		try {
			String dateName = new SimpleDateFormat("dd_MMM_yyyy_hh_mm_ss").format(new Date());
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			String className = Thread.currentThread().getStackTrace()[2].getClassName().split("\\.")[2];
			String fileName = className + "-" + dateName + ".png";
			screenshotPath = Paths.get(System.getProperty("user.dir"), "ScreenShots", fileName).toString();
			File finalDestination = new File(screenshotPath);
			FileUtils.copyFile(source, finalDestination, true);
			if (testCaseResult) {
				if (prop.getProperty("captureScreen").equalsIgnoreCase("YES")) {
					test.pass("The specified locator " + elementName + " found in the given time interval.",
							MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath, elementName).build());
				}
			} else {
				test.fail(
						"The specified locator Webelement not found in the given time interval: Please check the provided locator value.",
						MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath, elementName).build());
			}
		} catch (IOException e) {
			test.log(Status.FAIL, "Exception at Screen Capturing :" + e.getMessage());
		}
		return screenshotPath;
	}

	// =========================================SendKeys==========================================================//
	/**
	 * Method that sends Keys to any given element
	 * 
	 * @param element
	 * @param initWorkFlowUniqueCode
	 */
	public static void sendKeys(WebElement element, String initWorkFlowUniqueCode, String elementName) {

		waitForElementVisibile(element);
		highLightEle1(driver, element, test);
		element.clear();
		element.sendKeys(initWorkFlowUniqueCode);
		testresult(driver, test, elementName);
	}

	// =================================SendKeys without Clearing the
	// Field=========================================//
	/**
	 * Method to Clear the Field before SendKeys
	 *
	 * @param element
	 * @param text
	 * @param elementName
	 */
	public static void sendTextWithOutClear(WebElement element, String text, String elementName) {
		try {

			waitForPageToLoad(1000);
			waitForElementVisibile(element);
			highLightEle(driver, element, elementName, test);
			element.sendKeys(text);
			test.log(Status.PASS,
					"Successfully Entered " + text + " in " + "<b><i><u>" + elementName + "</u></i></b>" + " TextBox");
			captureScreen(driver, true, elementName);
		} catch (Exception e) {
			test.log(Status.FAIL, "Failed to enter data in " + elementName);
			test.log(Status.FAIL, "Exception :" + e.getMessage());
			String errorMsg = "Failed to enter data in \"" + elementName + "\" textbox" + e.getMessage();
			captureScreen(driver, true, elementName);
			Assert.fail(errorMsg, e);
		}
	}

	// =========================================SendText In Global
	// Search=========================================//
	/**
	 * Method to sendText in Global Search
	 *
	 * @param element
	 * @param text
	 * @param elementName
	 */
	public static void sendTextInGlobalSearch(WebElement element, String text, String elementName) {
		try {
			waitForPageToLoad(1000);
			waitForElementVisibile(element);
			element.sendKeys(text);
			test.log(Status.PASS,

					"Successfully Entered " + text + " in " + "<b><i><u>" + elementName + "</u></i></b>" + " TextBox");
			captureScreen(driver, true, elementName);
		} catch (Exception e) {
			test.log(Status.FAIL, "Failed to enter data in " + elementName);
			test.log(Status.FAIL, "Exception :" + e.getMessage());
			String errorMsg = "Failed to enter data in \"" + elementName + "\" textbox" + e.getMessage();
			captureScreen(driver, true, elementName);
			Assert.fail(errorMsg, e);
		}

	}
	// ================================= Wait for Element
	// Visibility===============================================//

	/**
	 * Method that waitforElementVisibile
	 * 
	 */
	public static void waitForElementVisibile(WebElement ele) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	// ================================= Wait for Element
	// Visibility===============================================//

	/**
	 * Method that waitforElementVisibileError Error Preview
	 *
	 */
	public static void waitForElementVisibileErrorWordPreview(WebElement ele) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofMinutes(2));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}

	// =========================================Java Script
	// Executor==================================================//
	/**
	 * Method return Object of JavaScript Executor type
	 * 
	 * @return js object
	 */
	public static JavascriptExecutor getJSExecutor() {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		return js;
	}

	// =============================================JsClick=========================================================//
	/**
	 * 
	 * Method that performs a click on a web element using JavaScript executor.
	 * 
	 * @param element       The web element to click.
	 * @param UIElementName The name of the UI element.
	 */
	public static void jsClick(WebElement element, String UIElementName) {
		try {
			((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
			element.click();
//			test.log(Status.PASS, "Successfully clicked on " + UIElementName);
//			captureScreen(driver, true, UIElementName);
			captureScreen(driver, true, UIElementName);
		} catch (Exception e) {
			String errorMsg = "Failed to click on " + UIElementName + ": " + e.getMessage();
//			captureScreen(driver, true, UIElementName);
			Assert.fail(errorMsg, e);
		}
	}

	// =========================================SendText Using JavaScript
	// Executor==================================//
	/**
	 * Method performs SendText using JavaScript executor
	 * 
	 * @param element
	 */

	public static void sendTextUsingJS(WebElement element, String text, String elementName) {
		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("arguments[0].value='" + text + "';", element);
			test.log(Status.PASS, "Successfully Entered " + text + " in " + elementName + " TextBox");
		} catch (Exception e) {
			test.log(Status.FAIL, "Failed to enter data in " + elementName);
			test.log(Status.FAIL, "Exception :" + e.getMessage());
			captureScreen(driver, false, elementName);
		}
	}
	// =============================SendText Using Javascript
	// Executor==========================================

	/**
	 * Method performs SendText in InnerText using JavaScript executor
	 * 
	 * @param element
	 */
	public static void SendTextUsingJSInnerText(WebElement element, String text, String elementName) {
		try {
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("arguments[0].innerHTML='" + text + "';", element);
			test.log(Status.PASS, "Successfully Entered " + text + " in " + elementName + " TextBox");
		} catch (Exception e) {
			test.log(Status.FAIL, "Failed to enter data in " + elementName);
			test.log(Status.FAIL, "Exception :" + e.getMessage());
			captureScreen(driver, false, elementName);
		}
	}

	// ==========================================Scroll
	// Up==============================================================
	/**
	 * Methods scrolls up using JavaScript executor
	 * 
	 * @param pixel
	 */
	public static void scrollUp(int pixel) {
		getJSExecutor().executeScript("window.scrollBy(0, -" + pixel + ")");
	}

	// ======================================Scroll
	// Down=================================================================
	/**
	 * Methods scrolls down using JavaScript executor
	 * 
	 * @param pixel
	 */
	public static void scrollDown(int pixel) {
		getJSExecutor().executeScript("window.scrollBy(0," + pixel + ")");
	}

	// =======================================Explicit
	// Wait==========================================================
	/**
	 * Returns a WebDriverWait object with a timeout of 30 seconds.
	 *
	 * This method is used to wait for specific conditions to occur before
	 * proceeding further in the code.
	 *
	 * @return A WebDriverWait object with a 30-second timeout.
	 */

	public static WebDriverWait getWaitObject() {
		return new WebDriverWait(driver, Duration.ofSeconds(60));
	}

	/**
	 * Waits until the specified element is clickable.
	 *
	 * @param element The WebElement to wait for clickability.
	 */
	public static void waitForClickability(WebElement element) {
		getWaitObject().until(ExpectedConditions.elementToBeClickable(element));
	}

	// ========================================Current
	// Name===========================================================
	/**
	 * Method to get Current ClassName
	 *
	 * @return
	 */
	private static String getCurrentClassName() {
		List<String> listClassName = Arrays
				.asList(Thread.currentThread().getStackTrace()[2].getClassName().split("\\."));
		return listClassName.get(listClassName.size() - 1);
	}

	// =========================================Log
	// Result======================================================
	/**
	 * Logs the result of a test step
	 *
	 * @param result         The result of the test step
	 * @param successMessage The message to log if the test step was successful
	 * @param failureMessage The message to log if the test step failed
	 */
	public static void logResult(Object result, String successMessage, String failureMessage) {
		if (result != null) {
			test.log(Status.PASS, successMessage);
		} else {
			test.log(Status.FAIL, failureMessage);
		}
	}

	// ===========================================Take
	// ScreenShot====================================================
	/**
	 * 
	 * Method that will take a screenshot and store with name in specified location
	 * 
	 * with .png extension
	 *
	 * 
	 * 
	 * @param fileName
	 * 
	 */

	public static void takeScreenshot(String fileName) {

		TakesScreenshot ts = (TakesScreenshot) driver;

		File src = ts.getScreenshotAs(OutputType.FILE);

		try {

			FileUtils.copyFile(src, new File(Constants.SCREENSHOT_FILEPATH + fileName + getTimeStamp() + ".png"));

		} catch (IOException e) {

			e.printStackTrace();

		}

	}
	// ===================================================Wait for Page to
	// Load=====================================

	/**
	 * Methods wait for page Load
	 * 
	 * @param pixel
	 */
	public static void waitForPageToLoad(int timeInMilliSeconds) {
		try {
			Thread.sleep(timeInMilliSeconds);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	// ===================================================getTimeStamp===============================================
	/**
	 * This method will generate timeStamp
	 * 
	 * @return
	 */
	public static String getTimeStamp() {
		Date date = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd_HH_mm_ss");
		return sdf.format(date);
	}

	// ===============================Wait for Invisibility Of
	// Element==================================================
	/**
	 * This method wait for Invisibility of element
	 * 
	 * @return
	 */

	public static void waitForInvisibilityOfElement(WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.invisibilityOf(ele));

	}

	// ======================================TimeWait===========================================================
	/**
	 * This method wait for some seconds
	 * 
	 * @return
	 */

	public static void WaitFor(int timeInMilliSeconds) {
		try {
			Thread.sleep(timeInMilliSeconds);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

	// =====================================Paste Data Using
	// Robot=====================================================
	/**
	 * This method used for paste Data Using Robot
	 * 
	 * @return
	 */
	public static void pasteDataUsingRobot(String textToCopy) {

		// String text = "Hello World";
		WaitFor(5000);
		StringSelection stringSelection = new StringSelection(textToCopy);
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, stringSelection);
		try {
			Robot robot = new Robot();
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_V);
			robot.keyRelease(KeyEvent.VK_CONTROL);
		} catch (Exception e) {
		}
		WaitFor(5000);

	}
	// =========================================GetText==================================================

	/**
	 * Method for getting Text
	 * 
	 * @return
	 */
	public static String getText(WebElement element, String elementName) {
		String gettxt = "";

		waitForPageToLoad(1000);
		waitForElementVisibile(element);
		highLightEle1(driver, element, test);
		gettxt = element.getText();
		testresult(driver, test, elementName);
		return gettxt;
	}

	// =============================================Dropdown
	// Selection===============================================
	/**
	 * Metid for dropdown Selection Using Visible Text
	 * 
	 * @return
	 */
	public static void selectDropdownUsingVisisbleText(WebElement element, String text, String elementName) {

		waitForPageToLoad(1000);
		waitForElementVisibile(element);
		highLightEle1(driver, element, test);
		Select select = new Select(element);
		select.selectByVisibleText(text);
		testresult(driver, test, elementName);
	}

	// ===============================================Click HIdden
	// Button===================================================
	/**
	 * Method to click HIdden Button
	 *
	 * @param driver
	 * @param element
	 */
	public static void clickHiddenButton(WebDriver driver, WebElement element) {
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", element);

	}

	// ==============================================Dropdown Selection Using
	// Value======================================
	/**
	 * This method for select Dropdown Using Value
	 *
	 */
	public static void selectDropdownUsingValue(WebElement element, String text, String elementName) {

		waitForPageToLoad(1000);
		waitForElementVisibile(element);
		highLightEle1(driver, element, test);
		Select select = new Select(element);
		select.selectByValue(text);
		testresult(driver, test, elementName);

	}

	// ==============================================Dropdown Selection Using
	// Index==================================
	/**
	 * This method for select Dropdown Using Index
	 *
	 */
	public static void selectDropdownUsingIndex(WebElement element, int indexNo, String elementName) {

		waitForPageToLoad(1000);
		waitForElementVisibile(element);
		highLightEle1(driver, element, test);
		Select select = new Select(element);
		select.selectByIndex(indexNo);
		testresult(driver, test, elementName);
	}

	// ==============================================AssertText=====================================================
	/**
	 * This method for assert Text
	 * 
	 * @return
	 */
	public static void assertText(WebElement element, String expectedText, String elementName) {
		String actualText = "";

		waitForPageToLoad(1000);
		waitForElementVisibile(element);
		highLightEle1(driver, element, test);
		actualText = element.getText();
		Assert.assertEquals(actualText, expectedText);
		testresult(driver, test, elementName);
	}

	// ==================================================BodyFrame======================================================
	/**
	 * This method for switchTo BodyFrame
	 * 
	 * @return
	 */
	public static void switchToBodyFrame(WebDriver driver) {

		driver.switchTo().frame("bodyFrame");
		TimeUtil.shortWait();

	}
	

	// ========================================getScreenShot=========================================================
	/**
	 * This method used for getScreenshot
	 * 
	 * @return
	 */
	public static String getScreenshot(WebDriver driver, String classname) {

		String destination = null;
		try {
			String dateName = new SimpleDateFormat("dd_MMM_yyyy_hh_mm_ss").format(new Date());
			TakesScreenshot ts = (TakesScreenshot) driver;
			File source = ts.getScreenshotAs(OutputType.FILE);
			destination = System.getProperty("user.dir") + "//FailedTestsScreenshots//" + classname + "-" + dateName
					+ ".png";
			destination = System.getProperty("user.dir") + "//ScreenShots//" + classname + "-" + dateName + ".png";
			File finalDestination = new File(destination);
			FileUtils.copyFile(source, finalDestination, true);
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
		return destination;
	}

	// =============================================ScreenShot=======================================================

	/**
	 * This method for get Failed Screenshot
	 *
	 */
	public static String getFailScreenshot(WebDriver driver, String classname) {
		String destination = null;
		String scrBase64 = null;
		try {
			String dateName = new SimpleDateFormat("dd_MMM_yyyy_hh_mm_ss").format(new Date());
			TakesScreenshot ts = (TakesScreenshot) driver;
			scrBase64 = ts.getScreenshotAs(OutputType.BASE64);
			File source = OutputType.FILE.convertFromBase64Png(scrBase64);
			destination = System.getProperty("user.dir") + "//FailedTestsScreenshots//" + classname + "-" + dateName
					+ ".png";
			File finalDestination = new File(destination);
			FileUtils.copyFile(source, finalDestination, true);
		} catch (IOException e) {
			System.out.println(e.getMessage());
		}
		return scrBase64;
	}

	// ===================================================HandleException=================================================
	/**
	 * This method to handle the exception and take the Screenshot
	 * 
	 */

	@SuppressWarnings("unused")
	private static void handleExceptionWithScreenshot(String className, ExtentTest test, String errorMessage) {

		if (prop.getProperty("captureScreen", "NO").equalsIgnoreCase("YES")) {
			try {
				test.fail(errorMessage);
				captureScreen(driver, true, className);
			} catch (Exception e) {
				test.warning("Failed to capture screenshot: " + e.getMessage());
			}
		} else {
			test.fail(errorMessage);
		}
	}

	// ===================================================HandleException=================================================
	/**
	 * Method to Handle Exception
	 */
	public static void handleException(ExtentTest test, String errorMessage, Exception e) {
		test.fail(errorMessage);
		captureScreen(driver, true, errorMessage);
	}

	// ===============================================isAlertPresent=================================================
	/**
	 * This method for isAlertPresent
	 * 
	 * @return
	 */
	public static void isAlertPresent(WebDriver driver) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			if (wait.until(ExpectedConditions.alertIsPresent()) == null) {

			} else {
				Alert alert = driver.switchTo().alert();
				TimeUtil.shortWait();
				alert.accept();
				TimeUtil.shortWait();
				test.info("Checking for alert: If present then click 'Ok'.");
				TimeUtil.shortWait();
				test.log(Status.PASS, "Successfully clicked 'Ok' at alert");
				TimeUtil.shortWait();
			}
		} catch (org.openqa.selenium.NoAlertPresentException e) {
		} catch (org.openqa.selenium.WebDriverException e) {

		}

	}

	// ============================================RadioButtonandCheckBox===================================================
	/**
	 * This method for SelectRadioBtn And Checkbox
	 * 
	 * @return
	 */
	public static void SelectRadioBtnAndCheckbox(WebDriver driver, WebElement element, String elementName) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
		highLightEle(driver, element, elementName, test);
		boolean status = element.isSelected();

		if (status == true) 
		{
			test.log(Status.PASS, "Element state is already in selected mode.");
		} else
		{
			element.click();
			test.log(Status.PASS, "Element selected successfully");
		}

	}

	// =================================================HighLightElement======================================================
	/**
	 * This method for highLightElement
	 *
	 */
	public static void highLightElement(WebDriver driver, WebElement element, String elementname, ExtentTest test) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		if (prop.getProperty("HighlightElement").equalsIgnoreCase("YES")) {
			js.executeScript("arguments[0].style.background='yellow'", element);
			// captureScreen(driver, true, elementname);
		}
		try {
			Thread.sleep(150);
		} catch (InterruptedException e) {
			System.out.println(e.getMessage());
		} catch (org.openqa.selenium.NoSuchElementException e) {
			System.out.println("");
		}
		js.executeScript("arguments[0].setAttribute('style','border: solid 2px transparent');", element);
	}

	// ==================================switchToDefaultContent====================================================
	/**
	 * Method for Switch to Default Content
	 *
	 * @param driver
	 */
	public static void switchToDefaultContent(WebDriver driver) {

		driver.switchTo().defaultContent();
		TimeUtil.shortWait();
	}

	// =================================================HighLightElement======================================================
	/**
	 * This method for highLightElement
	 *
	 */

	public static void highLightEle1(WebDriver driver, WebElement element, ExtentTest test) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('style',' border: 2px solid red;');", element);

		try {
			Thread.sleep(500);
		} catch (InterruptedException e) {
			System.out.println(e.getMessage());

		} catch (org.openqa.selenium.NoSuchElementException e) {
			System.out.println("");
		}
		// js.executeScript("arguments[0].setAttribute('style','border: solid
		// 2px white');", element);
		js.executeScript("arguments[0].setAttribute('style','border: solid 2px transparent');", element);
	}

	// =================================================HighLightElement======================================================
	/**
	 * This method for highLightElement
	 *
	 */
	public static void highLightEle_(WebDriver driver, WebElement element, String elementname, ExtentTest test) {

		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("arguments[0].setAttribute('style',' border: 2px solid red;');", element);
		js.executeScript("arguments[0].style.background='yellow'", element);
		captureScreen(driver, true, elementname);
		try {
			Thread.sleep(400);
		} catch (InterruptedException e) {
			System.out.println(e.getMessage());
//			captureScreen(driver, false, elementname);
			captureScreen(driver, true, elementname);
		} catch (org.openqa.selenium.NoSuchElementException e) {
			System.out.println("");
//			captureScreen(driver, false, elementname);
			captureScreen(driver, true, elementname);
		}
		// js.executeScript("arguments[0].setAttribute('style','border: solid
		// 2px white');", element);
		js.executeScript("arguments[0].setAttribute('style','border: solid 2px transparent');", element);
	}

	// =================================================HighLightElement======================================================
	/**
	 * This method for highLightElement
	 *
	 */

	public static void highLightEle(WebDriver driver, WebElement element, String elementname, ExtentTest test) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		if (prop.getProperty("HighlightElement").equalsIgnoreCase("YES")) {
			TimeUtil.shortWait();
			js.executeScript("arguments[0].style.background='yellow'", element);

//			captureScreen(driver, true, elementname);

		}

//		try {
//
//			Thread.sleep(200);
//
//		} catch (InterruptedException e) {
//
//			System.out.println(e.getMessage());
//
//		} catch (org.openqa.selenium.NoSuchElementException e) {
//
//			System.out.println("");
//
//		}
		// TimeUtil.leastShortWait();
		js.executeScript("arguments[0].setAttribute('style','border: solid 2px transparent');", element);

	}

	// ===================================ConfirmationMessage=================================================
	/**
	 * Method to get Confirmation Message
	 *
	 * @param driver
	 * @param element
	 * @return
	 */
	public static String getConfirmationmsg(WebDriver driver, WebElement element) {

		waitForElementVisibile(element);
		String msg = element.getText().trim();
		return msg;
	}

	// ===================================ConfirmationMessage=================================================
	/**
	 * Method to verify Confirmation Message
	 *
	 */
	public static void VerifyConfrmmsg(WebElement element, String configurationVal) {

		String msg = element.getText().trim();
		String cnfrmMsg = (msg.split("Unique Code_New")[0]).trim();
		cnfrmMsg = cnfrmMsg.replace("\n", " ").replace("\r", "");
		List<String> ListClassname = Arrays
				.asList(Thread.currentThread().getStackTrace()[2].getClassName().split("\\."));
		String Classname = ListClassname.get(ListClassname.size() - 1);

		if (cnfrmMsg.equalsIgnoreCase(configurationVal)) {
			test.log(Status.PASS, "Expected value is (" + configurationVal + ")        Actual value is (" + cnfrmMsg
					+ ") Actual and Expected value matched.");
		}

		else {

			try {
				test.fail(
						"Expected value is (" + configurationVal + ")        Actual Value is (" + cnfrmMsg
								+ ") Actual and Expected value does not matched.",
						MediaEntityBuilder.createScreenCaptureFromBase64String(getScreenshot(driver, Classname))
								.build());

			}

			catch (Exception e1) {

				e1.printStackTrace();
			}
		}
	}

	// ==============================================UncheckRadioButton====================================================

	/**
	 * Method for UncheckRadioButton and CheckBox
	 *
	 * @param driver
	 * @param element
	 */
	public static void unCheckRadioBtnCheckbox(WebDriver driver, WebElement element) {
		try {
			waitForElementVisibile(element);
			boolean isChecked = element.isSelected();
			if (isChecked) {
				element.click();
				test.log(Status.PASS, "Element unchecked successfully.");
			} else {
				test.log(Status.PASS, "Element is already in unchecked state.");
			}
		} catch (TimeoutException e) {
			String className = getCurrentClassName();
			test.fail("The specified locator WebElement not found in the given time interval: "
					+ "Please check the provided locator value");
			captureScreen(driver, true, className);
		} catch (WebDriverException e) {
			test.fail("Step failed due to this exception: " + e.getMessage());
		}
	}
	// ==============================================UncheckRadioButton====================================================

	/**
	 * Method for UncheckRadioButton and CheckBox
	 *
	 * @param driver
	 * @param element
	 */
	public static void unCheckRadioBtnCheckbox(WebDriver driver, WebElement locator, String elementName) {

		try {

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.visibilityOf(locator));
			highLightEle(driver, locator, elementName, test);
			captureScreen(driver, true, elementName);
			List<String> ListClassname = Arrays
					.asList(Thread.currentThread().getStackTrace()[2].getClassName().split("\\."));
			String Classname = ListClassname.get(ListClassname.size() - 1);
			boolean flag = locator.isSelected();
			if (flag == true) {

				locator.click();
				test.log(Status.PASS, "Element unchecked successfully.");
				try {
					test.pass(
							"The specified locator Webelement not found in the given time interval: Please check the provided locator value",
							MediaEntityBuilder.createScreenCaptureFromBase64String(getFailScreenshot(driver, Classname))
									.build());
				} catch (Exception e) {
					e.printStackTrace();
					captureScreen(driver, false, elementName);
				}

			}

			else {
				test.log(Status.PASS, "Element is already in Uncheck state.");
				highLightEle(driver, locator, elementName, test);

			}

		} catch (org.openqa.selenium.TimeoutException e) {
			try {

				test.fail(
						"The specified locator Webelement not found in the given time interval: Please check the provided locator value");
				captureScreen(driver, false, elementName);
			}

			catch (Exception e1) {

				e1.printStackTrace();
				captureScreen(driver, false, elementName);
			}

		}

		catch (org.openqa.selenium.WebDriverException e) {

			try {
				test.fail("Step is get failed becuase of this exception:-------");
				captureScreen(driver, false, elementName);

			}

			catch (Exception e1) {

				e1.printStackTrace();
				captureScreen(driver, false, elementName);
			}

		}
	}

	// ================================================CaptionContains===============================================
	/**
	 * Method for CaptionContains using Soft Assertions
	 *
	 * @param element
	 * @param expectedCaption
	 * @param UIElementName
	 */
	public static void verifyCaptionContains(WebElement element, String expectedCaption, String UIElementName) {
		try {
			waitForElementVisibile(element);
			highLightEle(driver, element, UIElementName, test);
			String actualCaptionValue = element.getText().trim();
			System.out.println(actualCaptionValue);
			System.out.println(expectedCaption);
			if (actualCaptionValue.contains(expectedCaption)) {
				test.pass("Expected result: " + "<b><i><u>" + expectedCaption + "</u></i></b>"
						+ ", and actual result was: " + "<u><i><b>" + actualCaptionValue + "</u></i></b>"
						+ "<b><font color=green> Test passed </font></b>");
//				captureScreen(driver, true, UIElementName);
			} else {
				test.fail("Expected result: " + "<b><i><u>" + expectedCaption + "</u></i></b>"
						+ ", and actual result was: " + "<b><i><u>" + actualCaptionValue + "</u></i></b>"
						+ "<b><font color=red> Test failed </font></b>");
				captureScreen(driver, true, UIElementName);
				soft.assertEquals(actualCaptionValue, expectedCaption,
						"The actual Value does not match the expected Value.");
			}
		} catch (TimeoutException e) {
			test.fail(
					"The specified locator WebElement not found in the given time interval. Please check the provided locator value.");
		} catch (AssertionError e) {
			test.fail(UIElementName + " does not contain the expected caption: " + expectedCaption);
		} catch (Exception e) {
			test.fail("Step failed due to an unexpected exception: " + e.getMessage());
			captureScreen(driver, true, UIElementName);
		}
	}

	// ==========================================SwithcWindowTwo=======================================================
	/**
	 * Method to Switch To Window
	 */
	public static void switchToWindowTwo() {
		Set<String> allWindows = driver.getWindowHandles();
		String windowTwo = (String) allWindows.toArray()[1];
		driver.switchTo().window(windowTwo);
		TimeUtil.shortWait();
	}

	// ==========================================SwithcWindow=======================================================
	/**
	 * Method to Switch To Window
	 */
	public static void switchtoWidowOne() {
		Set<String> allwidows = driver.getWindowHandles();
		Object[] windows = allwidows.toArray();
		String win1 = windows[0].toString();
		driver.switchTo().window(win1);
		TimeUtil.shortWait();
	}

	// =============================================TestResults=======================================================
	/**
	 * This method logs the result of the action performed on the element specified
	 * by `elementName` to the Extent report and takes a screenshot of the current
	 * state of the application if the `ScreenCapture` property in the configuration
	 * file is set to "YES".
	 *
	 * @param driver      the WebDriver instance
	 * @param test        the ExtentTest instance
	 * @param elementName the name of the element on which an action was performed
	 */
	public static void testresult(WebDriver driver, ExtentTest test, String elementName) {
		try {
			test.log(Status.PASS, "Successfully performed action on " + elementName);
			if (prop.getProperty("captureScreen").equalsIgnoreCase("YES")) {
				test.pass("The specified locator WebElement found in the given time interval.");
				captureScreen(driver, true, elementName);
			} else {
				test.pass("The specified locator WebElement found in the given time interval.");
			}
		} catch (Exception e) {
			try {
				captureScreen(driver, true, elementName);
			} catch (Exception e1) {
				e1.printStackTrace();
			}
			test.log(Status.FAIL, "Failed to perform action on " + elementName);
			test.log(Status.FAIL, "Exception: " + e.getMessage());
		}
	}

	// =========================================EnterUniqueCode======================================================
	/**
	 * This method gets the unique code from the saved uniqueCode and enters the
	 * unique code in text box
	 * 
	 */
	public static void enterUniqueCode(WebDriver driver, WebElement element) {

		waitForElementVisibile(element);
		element.sendKeys(uniqueCode);

	}

	// =========================================getUniqueCode======================================================
	/**
	 * This method gets the unique code from the saved uniqueCode and enters the
	 * unique code in text box
	 *
	 */
	public static String getUniqueCode() {

		return uniqueCode;
	}

	// ===========================================VerifyExactCaption===============================================
	/**
	 * Method to verify Exact Captions using Assertions
	 *
	 * @param element
	 * @param expectedCaption
	 * @param elementName
	 */
	public boolean isElementPresent(WebElement element) {
	    try {
	        return element.isDisplayed();  // Returns true if the element is visible
	    } catch (NoSuchElementException | StaleElementReferenceException e) {
	        return false;  // Returns false if the element is not found or stale
	    }
	}
	public static void verifyExactCaption(WebElement element, String expectedCaption, String elementName) {
		waitForElementVisibile(element);
		String className = getCurrentClassName();
		highLightEle(driver, element, className, test);
		String actualCaptionValue = element.getText().trim();
		System.out.println(actualCaptionValue);
		System.out.println(expectedCaption);
		try {
			if (actualCaptionValue.contains(expectedCaption)) {
				test.pass("Expected result: " + "<b><i><u>" + expectedCaption + "</u></i></b>"
						+ ", and actual result was: " + "<u><i><b>" + actualCaptionValue + "</u></i></b>"
						+ "<b><font color=green> Test passed </font></b>");
				// captureScreen(driver, true, elementName);
			} else {
				test.fail("Expected Caption (" + "<b><i><u>" + expectedCaption + "<b><i><u>"
						+ ") is not matching with actual Caption (" + actualCaptionValue + ").");
				captureScreen(driver, true, expectedCaption);
				soft.assertEquals(actualCaptionValue, expectedCaption,
						"The actual Value does not match the expected Value.");
			}
		} catch (TimeoutException e) {
			test.fail(
					"The specified locator WebElement not found in the given time interval. Please check the provided locator value.");
		} catch (AssertionError e) {
			test.fail(elementName + " does not contain the expected caption: " + expectedCaption);
		} catch (Exception e) {
			test.fail("Step failed due to an unexpected exception: " + e.getMessage());
			captureScreen(driver, true, elementName);
		}
	}

	// ===========================================VerifyExactCaptionInField===============================================
	/**
	 * Method to verify Exact Caption in Field using Assertions
	 *
	 * @param element
	 * @param expectedCaption
	 * @param elementName
	 */
	public static void verifyExactValueInFeild(WebElement element, String expectedFeildValue, String elementName) {

		waitForElementVisibile(element);
		String className = getCurrentClassName();
		highLightEle(driver, element, className, test);
		String actualFeildValue = element.getAttribute("value");
		System.out.println(actualFeildValue);
		System.out.println(expectedFeildValue);
		try {
			if (actualFeildValue.equals(expectedFeildValue)) {
				test.log(Status.PASS, "Expected result: " + "<b><i><u>" + expectedFeildValue + "</u></i></b>"
						+ ", and actual result was: " + "<b><i><u>" + actualFeildValue + "</u></i></b>\"");
				captureScreen(driver, true, elementName);
			} else {
				test.fail("Expected result: " + "<b><i><u>" + expectedFeildValue + "</u></i></b>"
						+ ", and actual result was: " + "<b><i><u>" + actualFeildValue + "</u></i></b>"
						+ "<b><font color=red> Test failed </font></b>");
				captureScreen(driver, true, elementName);
				soft.assertEquals(actualFeildValue, expectedFeildValue,
						"The actual Feild Value does not match the expected Feild Value.");
			}
		} catch (TimeoutException e) {
			test.fail(
					"The specified locator WebElement not found in the given time interval. Please check the provided locator value.");
		} catch (AssertionError e) {
			test.fail(elementName + " does not contain the expected caption: " + expectedFeildValue);
		} catch (Exception e) {
			test.fail("Step failed due to an unexpected exception: " + e.getMessage());
			captureScreen(driver, true, elementName);
		}
	}

	// ===========================================VerifyUniqueCode===================================================
	/**
	 * Method to Verify Unique Code using Assertions
	 */
	public static void verifyUniqueCode(WebElement element, String elementName) {
		waitForElementVisibile(element);
		String className = getCurrentClassName();
		highLightEle(driver, element, className, test);
		String UniqueCode = uniqueCode;
		String actualUniqueCodeValue = element.getText();
		System.out.println(actualUniqueCodeValue);
		System.out.println(UniqueCode);
		try {
			if (actualUniqueCodeValue.equals(UniqueCode)) {
				test.log(Status.PASS, "Expected result: " + "<b><i><u>" + UniqueCode + "</u></i></b>"
						+ ", and actual result was: " + "<b><i><u>" + actualUniqueCodeValue + "</u></i></b>\"");
				captureScreen(driver, true, elementName);
			} else {
				test.fail("Expected result: " + "<b><i><u>" + UniqueCode + "</u></i></b>" + ", and actual result was: "
						+ "<b><i><u>" + actualUniqueCodeValue + "</u></i></b>"
						+ "<b><font color=red> Test failed </font></b>");
				captureScreen(driver, true, elementName);
				soft.assertEquals(actualUniqueCodeValue, UniqueCode,
						"The actual Feild Value does not match the expected Feild Value.");
			}
		} catch (TimeoutException e) {
			test.fail(
					"The specified locator WebElement not found in the given time interval. Please check the provided locator value.");
		} catch (AssertionError e) {
			test.fail(elementName + " does not contain the expected caption: " + UniqueCode);
		} catch (Exception e) {
			test.fail("Step failed due to an unexpected exception: " + e.getMessage());
			captureScreen(driver, true, elementName);
		}
	}

	// ================================================VerifyConfirmationText=================================================

	/**
	 * Verifies Confirmation text after every transaction
	 */

	public void verifyConfirmationText(WebElement confirmationText, String MenuName, String ConfirmationText) {

		verifyCaptionContains(confirmationText, MenuName + "\n" + ConfirmationText, "confirmationText");
	}

	// ============================================getCurrentDate=========================================================

	/**
	 * Method to get Current Date
	 */
	
//	public static String getCurrentDate(String desiredFormat) {
//
//		DateFormat df = new SimpleDateFormat(desiredFormat);
//		Date dateobj = new Date();
//		String currentDate = df.format(dateobj);
//		return currentDate;
//
//	}
	public static String incrementLastNumber(String text) {
        if (text.matches(".*\\d+-000$")) { // Ensure correct format
            int lastHyphenIndex = text.lastIndexOf("-");
            int lastDigitStart = lastHyphenIndex - 1;

            // Find the start of the last numeric sequence
            while (lastDigitStart >= 0 && Character.isDigit(text.charAt(lastDigitStart))) {
                lastDigitStart--;
            }

            // Extract and increment the last numeric value
            String prefix = text.substring(0, lastDigitStart + 1);
            int number = Integer.parseInt(text.substring(lastDigitStart + 1, lastHyphenIndex)) + 1;
            String suffix = text.substring(lastHyphenIndex); // Keep "-000" part unchanged

            return prefix + number + suffix;
        }
        return text; // Return original if format is incorrect
    }

	 public static String getCurrentDate(String desiredFormat) {
	        // Replace 'MM' with 'M' and 'dd' with 'd' to remove leading zeros
	        String formatWithoutLeadingZero = desiredFormat.replaceAll("MM", "M").replaceAll("dd", "d");

	        // Use SimpleDateFormat to apply the final date format
	        DateFormat df = new SimpleDateFormat(formatWithoutLeadingZero);
	        Date date = new Date();
	        return df.format(date);
	    }
	
	// ============================================getCurrentDate=========================================================

	/**
	 * Method to get Current Date 1
	 */
	public String getCurrentDate_1() {

		SimpleDateFormat formatter = null;

		Date date = null;

		try {

			formatter = new SimpleDateFormat("yyyy-mm-dd");

			date = new Date();

			System.out.println(formatter.format(date));

		} catch (Exception e) {
			e.printStackTrace();
			return formatter.format(date);
		}
		return formatter.format(date);

	}

	// ===================================================getCurrentDateTime==========================================

	/**
	 * Method to get Current Date and Time
	 *
	 * @param desiredFormat
	 */
	public static String getCurrentDateTime(String desiredFormat) {

		DateFormat df = new SimpleDateFormat(desiredFormat);
		DateAndTime dateobj = new DateAndTime();
		String currentDateTime = df.format(dateobj);
		return currentDateTime;
	}

	// =================================================ClearField======================================================
	/**
	 * Method to clear the date Field
	 *
	 * @param element
	 * @param UIElementName
	 */

	public static void clearField(WebElement element, String UIElementName) {
		try {
			waitForElementVisibile(element);
			highLightEle(driver, element, UIElementName, test);
			if (!isreadOnly(driver, element)) {
				String value = element.getAttribute("value");
				if (!value.isEmpty()) {
					element.clear();
					test.pass("Value successfully cleared from " + UIElementName + ".");
				}
			} else if (!element.getTagName().matches("(input|textarea)")) {
				test.fail(
						"To clear the value, the specified locator WebElement should be a Textbox or Textarea and editable in nature.");
				captureScreen(driver, true, UIElementName);
			}
		} catch (NullPointerException | WebDriverException e) {
			String errorMsg;
			if (e instanceof TimeoutException) {
				errorMsg = "The specified locator WebElement not found in the given time interval: Please check the provided locator value.";
			} else if (e instanceof NullPointerException) {
				errorMsg = "Make sure the passed locator has a 'value' attribute.";
			} else {
				errorMsg = "Step failed because of this exception: " + e.toString();
			}
			test.fail(errorMsg);
			captureScreen(driver, true, UIElementName);
		}
	}

	// =================================================isReadOnly=========================================================

	/**
	 * Method to ReadOnly
	 *
	 * @param driver
	 * @param element
	 * @return
	 */
	public static boolean isreadOnly(WebDriver driver, WebElement element) {

		WebElement ele = element;
		Boolean readOnly = false;
		readOnly = ((ele.getAttribute("disabled") != null) || (ele.getAttribute("readonly") != null));
		return readOnly;
	}
	// ================================================UploadDocument=================================================

	/**
	 * Method to Upload Document
	 *
	 * @param documentPathWithExtension
	 */
	public static void uploadDocument(String documentPathWithExtension) {

		Robot rb;
		try {
			rb = new Robot();

			StringSelection str = new StringSelection(documentPathWithExtension);
			Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
			clipboard.setContents(str, null);

			Thread.sleep(3000);

			rb.keyPress(KeyEvent.VK_CONTROL);

			Thread.sleep(3000);

			rb.keyPress(KeyEvent.VK_V);

			Thread.sleep(3000);

			rb.keyRelease(KeyEvent.VK_CONTROL);
			rb.keyRelease(KeyEvent.VK_V);
			Thread.sleep(3000);
			rb.keyPress(KeyEvent.VK_ENTER);
			rb.keyRelease(KeyEvent.VK_ENTER);
//			test.pass("Document uploaded successfully.");

		} catch (Exception e) {

		}
	}

	// --------------------------------------------------------------------------------------------------------------------------
//	public static void EsignCnfrm(String eSign, WebElement ConfirmMsg, String configurationVal, WebElement NextButton) {
//
//		boolean esign1 = e_SignAvailabe();
//
//		if (esign1 == true) {
//			ESign E_sign = PageFactory.initElements(driver, ESign.class);
//			E_sign.e_Sign(eSign);
//
//		}
//		String msg = ConfirmMsg.getText().trim();
//		String cnfrmMsg = (msg.split("Unique Code_New")[0]).trim();
//		cnfrmMsg = cnfrmMsg.replace("\n", " ").replace("\r", "");
//		TimeUtil.shortWait();
//		saveUniqueCode(driver, ConfirmMsg);
//		String msg1 = getConfirmationmsg(driver, ConfirmMsg);
//		String uniqueCode = getUniqueCode();
//		verifyCaptionContains(ConfirmMsg, uniqueCode, uniqueCode);
//		click(NextButton, "Next Button");
//
//		if (cnfrmMsg.equalsIgnoreCase(configurationVal)) {
//			test.log(Status.PASS, "Expected value is (" + configurationVal + ")        Actual value is (" + cnfrmMsg
//					+ ") Actual and Expected value matched.");
//		}
//	}

//	public void Confirmationmsg(WebElement confirmationHeading, WebElement Confirmationtext,
//
//			WebElement btnDonePopUp) {
//
//		highLightEle(driver, confirmationHeading, confirmationHeading.getText(), test);
//
//		jsClick(confirmationHeading, "eSignConfirmation_H");
//
//		waitForElementVisibile(Confirmationtext);
//
//		highLightEle(driver, Confirmationtext, Confirmationtext.getText(), test);
//
//		// jsClick(Confirmationtext, "txtConfirmationEsignPopUp");
//
//		TimeUtil.shortWait();
//
//		WebElement getcode = driver.findElement(By.xpath("//span[@class='confirmation_text']"));
//
//		String getCode = getcode.getText();
//
//		System.out.println(getCode);
//
//		TimeUtil.shortWait();
//
//		// verifyCaptionContains(Confirmationtext, getCode, getCode);
//
//		highLightEle(driver, btnDonePopUp, "Done button", test);
//
//		jsClick(btnDonePopUp, "done Esign");
//
//	}

	// =====================================================Esign==============================================================

	/**
	 * Method for Esign
	 *
	 * @param eSignpsw
	 */
	public static void Esign(String eSignpsw) {
		try {
			boolean esign = driver.findElement(By.xpath(
					"//div[@class=\"modal-content esign-body\"]//div//span[contains(text(),'Meaning of This Electronic Signature')]"))
					.isDisplayed();
			if (esign == true) {
				WebElement esign_psw = driver.findElement(By.id("txtESignPassword"));
				sendText(esign_psw, eSignpsw, "enter password");
				WebElement proceed = driver.findElement(By.id("Submit_Esign"));
				click(proceed, "proceed");
			}
		} catch (NoSuchElementException e) {

		}
	}

	// ===============================================AlerAccept=====================================================
	/**
	 * Method to accept Alert
	 *
	 * @param driver
	 */
	public static void alertAccept(WebDriver driver) {
		driver.switchTo().alert().accept();
		test.log(Status.PASS, "Clicked 'Ok' at alert.");
	}

	// ===============================================EsignAvailable=================================================
	/**
	 * Method for E-sign Availability
	 *
	 * @return
	 */
	public static boolean e_SignAvailabe() {
		List<String> ListClassname = Arrays
				.asList(Thread.currentThread().getStackTrace()[2].getClassName().split("\\."));
		String Classname = ListClassname.get(ListClassname.size() - 1);
		boolean esign = false;

		try {

			driver.findElement(By.xpath("//span[contains(text(),'Meaning of This Electronic Signature_New')]"))
					.isDisplayed();

			TimeUtil.shortWait();
			esign = true;

		}

		catch (org.openqa.selenium.NoSuchFrameException e) {

		}

		catch (org.openqa.selenium.WebDriverException e) {

			try {
				test.fail("Step is get failed becuase of this exception:-------" + e.toString(), MediaEntityBuilder
						.createScreenCaptureFromBase64String(getScreenshot(driver, Classname)).build());

			}

			catch (Exception e1) {

				e1.printStackTrace();
			}
		}

		return esign;
	}

	// ======================================================MaxLength=====================================================

	/**
	 * Verifies that the 'maxLength' attribute of a text box matches the expected
	 * value.
	 */

	public static void textBoxMaxlength(WebDriver driver, WebElement element, String UIElementName,
			String expectedMaxValue) {
		try {
			waitForElementVisibile(element);
			highLightEle(driver, element, UIElementName, test);
			String actualMaxValue = element.getAttribute("maxLength");
			soft.assertEquals(actualMaxValue, expectedMaxValue, "Max length attribute value mismatched");
			test.log(Status.PASS, "Max length attribute value matched");
		} catch (NullPointerException e) {
			handleException(test, "MaxLength Attribute is not present for this element", e);
		} catch (TimeoutException e) {
			handleException(test,
					"The specified locator Webelement not found in the given time interval: Please check the provided locator value",
					e);
		} catch (WebDriverException e) {
			handleException(test, "Step failed because of this exception: " + e.toString(), e);
		}
	}

	// ======================================================MinLength=====================================================

	/**
	 * Verifies that the 'minLength' attribute of a text box matches the expected
	 * value.
	 */
	public static void textBoxMinlength(WebDriver driver, WebElement element, String UIElementName,
			String expectedMaxValue) {
		try {
			waitForElementVisibile(element);
			highLightEle(driver, element, UIElementName, test);
			String actualMaxValue = element.getAttribute("Minlength");
			soft.assertEquals(actualMaxValue, expectedMaxValue, "Minlength attribute value is not as expected.");
			test.log(Status.PASS, "Minlength attribute value is as expected: " + expectedMaxValue);
		} catch (NullPointerException e) {
			handleException(test, "Minlength attribute is not present for this element", e);
		} catch (TimeoutException e) {
			handleException(test,
					"The specified locator Webelement not found in the given time interval: Please check the provided locator value",
					e);
		} catch (WebDriverException e) {
			handleException(test, "Step failed because of this exception: " + e.toString(), e);
		}
	}

	// ======================================================MinLength=====================================================

	/**
	 * Verifies that text box default Value attribute of a text box matches the
	 * expected value.
	 */
	public static void textBoxDefaultval(WebElement element, String UIElement, String expectedMaxValue) {
		String actualMaxValue = null;
		try {
			waitForElementVisibile(element);
			highLightEle(driver, element, UIElement, test);
			actualMaxValue = element.getAttribute("Minlength");
			if (actualMaxValue.equals(expectedMaxValue)) {
				test.log(Status.PASS, "Expected value is (" + expectedMaxValue + ") Actual value is (" + actualMaxValue
						+ ") Actual and Expected value is matched.");
			} else {
				test.log(Status.FAIL, "Expected value is (" + expectedMaxValue + ") Actual value is (" + actualMaxValue
						+ ") Actual and Expected value is not matched.");
			}
		} catch (NullPointerException e) {
			handleException(test, "MaxLength Attribute is not present for this element", e);
		} catch (TimeoutException e) {
			handleException(test,
					"The specified locator Webelement not found in the given time interval: Please check the provided locator value",
					e);
		} catch (WebDriverException e) {
			handleException(test, "Step failed because of this exception: " + e.toString(), e);
		}
	}

	// ===================================================verifyAttribute=============================================

	/**
	 * Method to verify Attribute of a value
	 *
	 * @param element
	 * @param attribute
	 * @param expectedValue
	 */
	public static void verifyAttribute(WebElement element, String attribute, String expectedValue) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
		highLightEle1(driver, element, test);
		String actualAttributeValue = element.getAttribute(attribute);

		if (actualAttributeValue.equals(expectedValue)) {

		}

	}

	// =====================================SelectDateonREQualification=======================================================

	/**
	 * Method for Date Selection for Re-Qualification
	 */
	public static void selectDateonReQualification(WebElement Melement, WebElement Yelement, String month, String year,
			String day) {

		try {

			String actualMonth = Melement.getText();
			String actualYear = Yelement.getText();
			if (!actualMonth.equals(month)) {
				selectOptionFromDropdownByName(Melement, month, "month");
				if (!actualYear.equals(year)) {
					selectOptionFromDropdownByName(Yelement, year, "year");
				}
				List<WebElement> from_date_tr = driver.findElements(By
						.xpath("//body[1]/div[2]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'available')]"));

//				System.out.println("start date  " + from_date_tr.size());

				for (int j = 0; j < from_date_tr.size(); j++) {
//					System.out.println("start date Displayed " + from_date_tr.get(j).getText());
					String dayval = from_date_tr.get(j).getText();
					if (dayval.equals(day)) {

						from_date_tr.get(j).click();
						break;

					}
				}

			}

		} catch (Exception e1) {

			e1.printStackTrace();
		}

	}

	// =====================================SelectDateOnCalender======================================================

	/**
	 * Method to Select Date on Calendar
	 */
	public static void selectDateonCalender(WebElement Melement, WebElement Yelement, String month, String day,
			String year) {

		try {

			String actualMonth = Melement.getText();
			String actualYear = Yelement.getText();
			if (!actualMonth.equals(month)) {
				selectOptionFromDropdownByName(Melement, month, "month");
				if (!actualYear.equals(year)) {
					selectOptionFromDropdownByName(Yelement, year, "year");
				}
				List<WebElement> from_date_tr = driver.findElements(
						By.xpath("//body[1]/div[5]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'active')]"));

				System.out.println("start date  " + from_date_tr.size());

				for (int j = 0; j < from_date_tr.size(); j++) {
					System.out.println("start date Displayed " + from_date_tr.get(j).getText());
					String dayval = from_date_tr.get(j).getText();
					if (dayval.equals(day)) {

						from_date_tr.get(j).click();
						break;

					}
				}

			}

		} catch (Exception e1) {

			e1.printStackTrace();
		}

	}

	// ======================================SelectNextDate==============================================================

	/**
	 * Method to select Next date on Review Calendar
	 */
	public static void selectDateonNextReviewCalender(WebElement Melement, WebElement Yelement, String month,
			String day, String year) {

		try {

			String actualMonth = Melement.getText();
			String actualYear = Yelement.getText();
			if (!actualMonth.equals(month)) {
				selectOptionFromDropdownByName(Melement, month, "month");
				if (!actualYear.equals(year)) {
					selectOptionFromDropdownByName(Yelement, year, "year");
				}
				List<WebElement> from_date_tr = driver.findElements(
						By.xpath("//body[1]/div[3]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'active')]"));

				System.out.println("start date  " + from_date_tr.size());

				for (int j = 0; j < from_date_tr.size(); j++) {
					System.out.println("start date Displayed " + from_date_tr.get(j).getText());
					String dayval = from_date_tr.get(j).getText();
					System.out.println(dayval);
					if (dayval.equals(day)) {

						from_date_tr.get(j).click();
						break;

					}
				}

			}

		} catch (Exception e1) {

			e1.printStackTrace();
		}

	}
	// ==============================================SelectNextDate==============================================================

	/**
	 * Method to select Next date on Review Calendar
	 */
	public static void selectDateonNextReviewCalender2(WebElement Melement, WebElement Yelement, String month,
			String day, String year) {

		try {

			String actualMonth = Melement.getText();
			System.out.println(actualMonth);
			String actualYear = Yelement.getText();
			if (!actualMonth.equals(month)) {
				selectOptionFromDropdownByName(Melement, month, "month");
				if (!actualYear.equals(year)) {
					selectOptionFromDropdownByName(Yelement, year, "year");
				}
				// Calculate tomorrow's date
				LocalDate tomorrow = LocalDate.now().plusDays(1);
				System.out.println(tomorrow);
				String tomorrowDay = DateTimeFormatter.ofPattern("dd").format(tomorrow);
				System.out.println(tomorrowDay);
//				LocalDate futureDate = LocalDate.now().plusDays(5);
//				String futureMonth = DateTimeFormatter.ofPattern("MMMM").format(futureDate);
//
//				String futureDay = DateTimeFormatter.ofPattern("dd").format(futureDate);

				List<WebElement> from_date_tr = driver
						.findElements(By.xpath("//body[1]/div[3]/div[2]/div[1]/table[1]//tbody//tr//td"));

				System.out.println("start date  " + from_date_tr.size());

				for (WebElement date : from_date_tr) {
					String classAttributeValue = ((WebElement) from_date_tr).getAttribute("class");
					System.out.println(classAttributeValue);
					System.out.println(from_date_tr);
					String dayval = date.getText();
					System.out.println("dayval:-" + dayval);
					if (date.getAttribute("class").contains("off")) {
						if (dayval.equals(tomorrowDay)) {
							date.click();
							break;
						}
					}
				}

			}

		} catch (Exception e1) {

			e1.printStackTrace();
		}

	}

	// ==============================================SelectNextDate==============================================================

	/**
	 * Method to select Next date on Review Calendar
	 */
	public static void selectDateonLastDateResponseCalender(WebElement Melement, WebElement Yelement, String month,
			String day, String year) {

		try {

			String actualMonth = Melement.getText();
			String actualYear = Yelement.getText();

			if (!actualMonth.equals(month)) {

				selectOptionFromDropdownByName(Melement, month, "month");

				if (!actualYear.equals(year)) {

					selectOptionFromDropdownByName(Yelement, year, "year");

				}

				List<WebElement> from_date = driver
						.findElements(By.xpath("//body[1]/div[4]/div[2]/div[1]/table[1]/tbody[1]//tr//td"));

				for (int i = 0; i < from_date.size(); i++) {
					String dayval = from_date.get(i).getText();

					if (dayval.equals(day)) {
						from_date.get(i).click();
						break;
					}

				}
			}

		} catch (Exception e1) {

			e1.printStackTrace();
		}

	}
	// =====================================================SelecDate================================================

	/**
	 * Method for Date Selection
	 */
	public static void selectDate(WebDriver driver, String targetDate) {
		try {
			// Parse the target date
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			Date date = dateFormat.parse(targetDate);

			// Calculate row and column based on the date
			Calendar cal = Calendar.getInstance();
			cal.setTime(date);
			int dayOfMonth = cal.get(Calendar.DAY_OF_MONTH);
			int weekDay = cal.get(Calendar.DAY_OF_WEEK);

			int row = (dayOfMonth + weekDay - 2) / 7 + 1;
			int column = (weekDay - 1) % 7 + 1;

			// Create dynamic XPath for the specified row and column
			String xpath = "(//td[@data-title='r" + row + "c" + column + "'])[3]";
			System.out.println("Generated XPath: " + xpath);
			// Find the WebElement and click to select the date
			WebElement dateElement = driver.findElement(By.xpath(xpath));
			dateElement.click();

		} catch (ParseException e) {
			e.printStackTrace();
		}
	}

	// =============================================DropDownSelection================================================

	/**
	 * Method for Drop down selection by Name
	 */
	public static void selectOptionFromDropdownByName(WebElement element, String option, String elementname) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
		highLightEle1(driver, element, test);
		Select select = new Select(element);

		select.selectByVisibleText(option);
		if (option.equals(select.getFirstSelectedOption().getText())) {

			test.log(Status.PASS, "Successfully selected (" + option + ") option in the Dropdown");
		}

		testresult(driver, test, elementname);
	}
	// ============================================DateSelection===============================================================================

	/**
	 * Method for Next date Selection on Review Calendar
	 */
	public static void selectDateonNextReviewCal(WebDriver driver, WebElement Melement, WebElement Yelement,
			String month, String day, String year) {

		try {

			String actualMonth = Melement.getText();
			String actualYear = Yelement.getText();
			if (!actualMonth.equals(month)) {
				selectOptionFromDropdownByName(Melement, month, "month");
				if (!actualYear.equals(year)) {
					selectOptionFromDropdownByName(Yelement, year, "Year");
				}
				List<WebElement> from_date_tr = driver.findElements(
						By.xpath("//body[1]/div[3]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'active')]"));

				System.out.println("start date  " + from_date_tr.size());

				for (int j = 0; j < from_date_tr.size(); j++) {
					System.out.println("start date Displayed " + from_date_tr.get(j).getText());
					String dayval = from_date_tr.get(j).getText();
					if (dayval.equals(day)) {

						from_date_tr.get(j).click();
						break;

					}
				}

			}

		} catch (Exception e1) {

			e1.printStackTrace();

		}

	}
	// ===========================================Date
	// Selection=====================================================

	/**
	 * Method for date selection from Effective Date
	 */

	public static void selectDateonEffectivefromCalender(WebDriver driver, WebElement Melement, WebElement Yelement,
			String month, String day, String year) {

		try {

			String actualMonth = Melement.getText();
			String actualYear = Yelement.getText();
			if (!actualMonth.equals(month)) {
				selectOptionFromDropdownByName(Melement, month, "Month");
				if (!actualYear.equals(year)) {
					selectOptionFromDropdownByName(Yelement, year, "Year");
				}
				List<WebElement> from_date_tr = driver.findElements(
						By.xpath("//body[1]/div[2]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'active')]"));

				// System.out.println("start date " + from_date_tr.size());

				for (int j = 0; j < from_date_tr.size(); j++) {
					// System.out.println("start date Displayed " +
					// from_date_tr.get(j).getText());
					String dayval = from_date_tr.get(j).getText();
					if (dayval.equals(day)) {

						from_date_tr.get(j).click();
						break;

					}
				}

			}

		} catch (Exception e1) {

			e1.printStackTrace();

		}

	}

	// ================================================CurrentDateSelection==========================================

	/**
	 * Method for Current Date Selection
	 */
	public static void selectCurrentdate() {

		try {

			List<WebElement> from_date_tr = driver.findElements(
					By.xpath("//body[1]/div[2]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'today')]"));
			from_date_tr.get(0).click();

		} catch (Exception e1) {

			e1.printStackTrace();
		}

	}
	// ===============================================Start Date
	// Selection==========================================

	/**
	 * Method for Start Date Selection
	 */
	public static void selectStartdateCurrentdate() {

		try {

			List<WebElement> from_date_tr = driver.findElements(
					// By.xpath("//body[1]//div[5]//div[2]//table[@class='table-condensed']//tbody//tr//td[@class='today
					// active start-date active end-date available']");
					// By.xpath("//body[1]/div[3]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'today
					// active start-date active end-date available')]"));
					By.xpath("//body[1]/div[3]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'today')]"));
			from_date_tr.get(0).click();

		} catch (Exception e1) {

			e1.printStackTrace();
		}

	}
	// =====================================================Select
	// Date===============================================

	/**
	 * Method for End date from Current Calendar
	 */

	public static void selectEnddateCurrentdate() {

		try {

			List<WebElement> from_date_tr = driver.findElements(
					// By.xpath("//body[1]/div[4]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'today
					// active start-date active end-date available')]"));
					By.xpath("//body[1]/div[4]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'today')]"));
			from_date_tr.get(0).click();

		} catch (Exception e1) {

			e1.printStackTrace();
		}

	}

	// ==============================================Date
	// Selection===================================================

	/**
	 * Method for Last Date Selection from Current Date
	 */
	public static void selectlastdateCurrentdate() {

		try {

			List<WebElement> from_date_tr = driver.findElements(
					// By.xpath("//body[1]/div[5]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'today
					// active start-date active end-date available')]"));
					By.xpath("//body[1]/div[5]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'today')]"));
			from_date_tr.get(0).click();

		} catch (Exception e1) {

			e1.printStackTrace();
		}

	}
	// ====================================================NextDate
	// Selection==========================================

	/**
	 * Method for Next Date Selection
	 */
	public static void selectNextdate() {

		try {

			List<WebElement> from_date_tr = driver.findElements(By.xpath(
					"//body[1]/div[3]/div[2]/div[1]/table[1]//tbody//tr//td[contains(@class,'active start-date active end-date available')]"));
			from_date_tr.get(0).click();

		} catch (Exception e1) {

			e1.printStackTrace();
		}

	}

	// ================================================SelectCourse======================================================

	/**
	 * Method for Course Selection
	 */

	public static void SelectCourse(String CourseName) {

		List<WebElement> allcourseName = driver.findElements(By.xpath("//table[@id='ListTab']/tbody//tr"));
		for (int i = 1; i <= allcourseName.size(); i++) {
			String tempcourseName = driver.findElement(By.xpath("//table[@id='ListTab']/tbody//tr[" + i + "]/td[1]"))
					.getText();
			System.out.println(tempcourseName);

			if (tempcourseName.equals(CourseName)) {
				driver.findElement(By.xpath("//table[@id='ListTab']/tbody/tr[" + i + "]/td[1]")).click();

				break;

			}
		}
	}
	// ============================================Save Temporary
	// Password==========================================

	/**
	 * Method for saving Temporary Password
	 */
	public static void saveTempPassword(WebDriver driver, WebElement element, ExtentTest test) {
		String tempPwd = "";

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(element));
		highLightEle1(driver, element, test);
		tempPwd = element.getAttribute("value");
		test.pass("Successfully saved the value (" + tempPwd + ").");
		ActionEngine.tempPwd = tempPwd;

	}

	// ===============================================Enter Temporary
	// Password=========================================

	/**
	 * Method to enter Temporary Password
	 *
	 * @param driver
	 * @param element
	 */
	public static void enterTempPwd(WebDriver driver, WebElement element) {
		List<String> ListClassname = Arrays
				.asList(Thread.currentThread().getStackTrace()[2].getClassName().split("\\."));
		String Classname = ListClassname.get(ListClassname.size() - 1);
		try {
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			wait.until(ExpectedConditions.visibilityOf(element));
			element.sendKeys(ActionEngine.tempPwd);
			test.pass("Successfully entered the (" + ActionEngine.tempPwd + ") in the specified locator.");
			if (prop.getProperty("captureScreen").equalsIgnoreCase("YES")) {
				try {
					test.pass(
							"The specified locator Webelement  found in the given time interval: Please check the provided locator value.",
							MediaEntityBuilder
									.createScreenCaptureFromBase64String(ActionEngine.getScreenshot(driver, Classname))
									.build());
				} catch (Exception e) {
					e.printStackTrace();
				}
				// Below assertion is for summary report count
				soft.assertTrue(true);
			}
		} catch (org.openqa.selenium.TimeoutException e) {
			try {
				test.fail(
						"The specified locator Webelement not found in the given time interval: Please check the provided locator value",
						MediaEntityBuilder
								.createScreenCaptureFromBase64String(ActionEngine.getScreenshot(driver, Classname))
								.build());

			}

			catch (Exception e1) {

				e1.printStackTrace();
			}

		}

	}

	// ===============================================Highlight
	// Element=====================================================

	/**
	 * Method to HighLight Element
	 */

	public static void highlightElement(WebDriver driver, WebElement element) {
		JavascriptExecutor jsExecutor = (JavascriptExecutor) driver;
		jsExecutor.executeScript("arguments[0].style.background='yellow'", element);
		TimeUtil.shortWait();
		jsExecutor.executeScript("arguments[0].style.background='none'", element);
	}

	// -------------------------------------------------------------------------------------------------------------
	/*
	 * 
	 * This captureScreen Method is only used for whenever we used Report as a PDF
	 * 
	 * not html.
	 * 
	 */
//	public static String captureScreen(WebDriver driver, boolean testCaseResult, String elementName) {
//
//		String screenshotspath = null;
//
//		screenshotCounter = screenshotCounter + 1;
//
//		try {
//
//			TakesScreenshot ts = (TakesScreenshot) driver;
//
//			File source = ts.getScreenshotAs(OutputType.FILE);
//
//			String className = Thread.currentThread().getStackTrace()[2].getClassName().split("\\.")[2];
//
//			String dateName = new SimpleDateFormat("dd_MMM_yyyy_hh_mm_ss").format(new Date());
//
//			String filename = className + "_" + dateName + ".png";
//
//			screenshotspath = Paths.get(System.getProperty("user.dir"), "ScreenShots", filename).toString();
//
//			FileUtils.copyFile(source, new File(screenshotspath), true);
//
//			if (testCaseResult) {
//
//				if (prop.getProperty("ScreenCapture").equalsIgnoreCase("YES")) {
//
//					test.pass(MediaEntityBuilder
//
//							.createScreenCaptureFromPath(screenshotspath, "Step No." + " - " + screenshotCounter)
//
//							.build());
//				}
//
//			} else {
//
//				test.fail(MediaEntityBuilder.createScreenCaptureFromPath(screenshotspath, elementName).build());
//
//			}
//
//		} catch (IOException e) {
//
//
//			e.printStackTrace();
//
//		}
//
//		return screenshotspath;
//
//	}

//	public static String captureScreen(WebDriver driver, boolean testCaseResult, String elementName) {
//
//		String scrBase64 = null;
//		screenshotCounter = screenshotCounter + 1;
//
//		try {
//
//			TakesScreenshot ts = (TakesScreenshot) driver;
//
//			scrBase64 = ts.getScreenshotAs(OutputType.BASE64);
//
//			File source = OutputType.FILE.convertFromBase64Png(scrBase64);
//
//			String className = Thread.currentThread().getStackTrace()[2].getClassName().split("\\.")[2];
//
//			String dateName = new SimpleDateFormat("dd_MMM_yyyy_hh_mm_ss").format(new Date());
//
//			String filename = className + "_" + dateName + ".png";
//
//			String destination = System.getProperty("user.dir") + "//Screenshots//" + " - " + filename;
//
//			File finalDestination = new File(destination);
//
//			FileUtils.copyFile(source, finalDestination);
//
//			if (testCaseResult) {
//
//				if (prop.getProperty("ScreenCapture").equalsIgnoreCase("YES")) {
//
//					test.pass(MediaEntityBuilder
//
//							.createScreenCaptureFromPath(scrBase64, "Step No." + " - " + screenshotCounter)
//
//							.build());
//
//				}
//
//			} else {
//
//				test.fail(MediaEntityBuilder.createScreenCaptureFromBase64String(scrBase64, elementName).build());
//
//			}
//
//		} catch (IOException e) {
//
//
//			e.printStackTrace();
//
//		}
//
//		return scrBase64;
//
//	}
	// ================================================Take
	// Screenshot==============================================

	/**
	 * Method to Take screenshot
	 */
	public static String takeScreenshot(WebDriver driver, String classname) {

		String scrBase64 = null;

		try {

			String dateName = new SimpleDateFormat("dd_MMM_yyyy_hh_mm_ss").format(new Date());

			TakesScreenshot ts = (TakesScreenshot) driver;

			scrBase64 = ts.getScreenshotAs(OutputType.BASE64);

			File source = OutputType.FILE.convertFromBase64Png(scrBase64);
			String destination = ConfigsReader.getPropValue("Screenshots") + screenshotCounter + " - "

					+ classname + " - " + dateName + ".png";

			File finalDestination = new File(destination);

			FileUtils.copyFile(source, finalDestination);

		} catch (IOException e) {

			System.out.println(e.getMessage());

		}

		return scrBase64;

	}
	// =============================================Capture
	// Screenshot=============================================

	/**
	 * Method to Capture Screenshot
	 */
	public static void captureScreen(WebDriver driver, boolean testCaseResult, String elementName) {
		List<String> listClassName = Arrays
				.asList(Thread.currentThread().getStackTrace()[2].getClassName().split("\\."));
		String className = listClassName.get(listClassName.size() - 1);

		screenshotCounter = screenshotCounter + 1;

		try {
			if (testCaseResult) {
				if (prop.getProperty("ScreenCapture").equalsIgnoreCase("YES")) {
					test.pass(MediaEntityBuilder.createScreenCaptureFromBase64String(takeScreenshot(driver, className),
							"Step No." + " - " + screenshotCounter).build());
				}
			} else {
				test.fail(MediaEntityBuilder.createScreenCaptureFromBase64String(takeScreenshot(driver, className),
						"Step No." + " - " + screenshotCounter).build());
//				+"</br>"+elementName)

			}
		} catch (Exception e) {
			test.log(Status.FAIL, "Exception at Screen Capturing :" + e.getMessage());
		}
	}

	// =============================================Capture
	// Screenshot=============================================

	/**
	 * Method to Capture Screenshot
	 */
	public static void captureScreen(WebDriver driver, boolean testCaseResult, String elementName, String scName) {
		List<String> listClassName = Arrays
				.asList(Thread.currentThread().getStackTrace()[2].getClassName().split("\\."));
		String className = listClassName.get(listClassName.size() - 1);

		screenshotCounter = screenshotCounter + 1;

		try {
			if (testCaseResult) {
				if (prop.getProperty("ScreenCapture").equalsIgnoreCase("YES")) {
					test.pass(MediaEntityBuilder.createScreenCaptureFromBase64String(takeScreenshot(driver, className),
							"Step No." + " - " + screenshotCounter + "</br>" + scName).build());
				}
			} else {
				test.fail(MediaEntityBuilder.createScreenCaptureFromBase64String(takeScreenshot(driver, className),
						"Step No." + " - " + screenshotCounter + "</br>" + scName).build());
//				+"</br>"+elementName)

			}
		} catch (Exception e) {
			test.log(Status.FAIL, "Exception at Screen Capturing :" + e.getMessage());
		}
	}
	// ================================================ConfirmationMessage==============================================

	/**
	 * Method to generate Confirmation Message
	 */
	public void Confirmationmsg(WebElement confirmationHeading, WebElement Confirmationtext,

			WebElement btnDonePopUp) {

		highLightEle(driver, confirmationHeading, confirmationHeading.getText(), test);

		jsClick(confirmationHeading, "eSignConfirmation_H");

		waitForElementVisibile(Confirmationtext);

		highLightEle(driver, Confirmationtext, Confirmationtext.getText(), test);

		// jsClick(Confirmationtext, "txtConfirmationEsignPopUp");

		TimeUtil.shortWait();

		WebElement getcode = driver.findElement(By.xpath("//span[@class='confirmation_text']"));

		String getCode = getcode.getText();

		System.out.println(getCode);

		TimeUtil.shortWait();

		// verifyCaptionContains(Confirmationtext, getCode, getCode);

		highLightEle(driver, btnDonePopUp, "Done button", test);

		jsClick(btnDonePopUp, "done Esign");

	}

	// ================================================ConfirmationMessage==============================================

	/**
	 * Method to generate Confirmation Message
	 */
	public void Confirmationmsg2(WebElement confirmationHeading, WebElement Confirmationtext) {

		highLightEle(driver, confirmationHeading, confirmationHeading.getText(), test);

//				jsClick(confirmationHeading, "eSignConfirmation_H");

		waitForElementVisibile(Confirmationtext);

		highLightEle(driver, Confirmationtext, Confirmationtext.getText(), test);

		// jsClick(Confirmationtext, "txtConfirmationEsignPopUp");

		TimeUtil.shortWait();

		WebElement getcode = driver.findElement(By.xpath("//span[@class='confirmation_text']"));

		String getCode = getcode.getText();

		System.out.println(getCode);

		TimeUtil.shortWait();

		// verifyCaptionContains(Confirmationtext, getCode, getCode);

//				highLightEle(driver, btnDonePopUp, "Done button", test);
		//
//				jsClick(btnDonePopUp, "done Esign");

	}

	// ==============================================Close
	// Window====================================================

	/**
	 * Method to close the window using Robot Class
	 */

	public void closeWindowApp1() {

		try {

			Robot rb;

			rb = new Robot();

			TimeUtil.mediumWait();

			rb.keyPress(KeyEvent.VK_ALT);

			rb.keyPress(KeyEvent.VK_F4);

			rb.keyRelease(KeyEvent.VK_F4);

			rb.keyRelease(KeyEvent.VK_ALT);

		} catch (Exception e) {

		}

	}

	// =============================================HighLight
	// Element===================================================

	/**
	 * Method to HighLight Element
	 * 
	 * @param element
	 */

	public void highlightElement2(WebElement element) {
		try {
			if (prop.getProperty("ExecutionMode").equalsIgnoreCase("slow")) {

				jsExecutor.executeScript("arguments[0].style.background='yellow'", element);
				jsExecutor.executeScript("arguments[0].style.border='2px solid red'", element);
				TimeUtil.shortertWait();
				jsExecutor.executeScript("arguments[0].style.background=''", element);
			} else {
				jsExecutor.executeScript("arguments[0].style.background='yellow'", element);
				jsExecutor.executeScript("arguments[0].style.border='2px solid red'", element);
				TimeUtil.shortertWait();
				jsExecutor.executeScript("arguments[0].style.background=''", element);
			}

		} catch (Exception e) {
//			test.log(Status.FAIL, " <b>Step No. " + n + "</b> " + " Failed to displayed " + elementName);
			test.log(Status.FAIL, "Exception :" + e.getMessage());

		}
	}
	// =================================================SendKeys=========================================================

	/**
	 * Method to sendText in OQ Format
	 */
	public void sendKeys(WebElement element, String stepDescription, String text, String acceptanceCriteria,

			String actualResult, String scName) {

		try {
			n = n + 1;
			waitForElementVisibile(element);
			element.clear();
			highlightElement2(element);
			String[][] data = {

					{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>",

							"<b>Actual Result</b>", },

					{ String.valueOf(n), stepDescription, acceptanceCriteria,

							"Successfully " + "</br>" + "entered " + "<font color=#24d5d8>" + "<b>" + text + "</b>"

									+ "</font>" + "</br>" + " as a " + "<b>" + actualResult + "</b>" + "</br>"

									+ " in a textbox." } };
			Markup tableMarkup = MarkupHelper.createTable(data);
			modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());
			test.log(Status.PASS, modifiedMarkup);
			waitForElementVisibile(element);
			element.sendKeys(text);

			attachScreenshot(driver, true, scName, "sendKeys");
			jsExecutor.executeScript("arguments[0].style.border=''", element);
//			logger.info("Step No. {} completed successfully.", n);
		} catch (Exception e) {
			n = n + 1;
			attachScreenshot(driver, true, scName, "sendKeys");
			test.log(Status.FAIL,
					" <b>Step No. " + n + "</b> " + " Failed to enter data in " + "</br>" + actualResult + " textBox");
			test.log(Status.FAIL, "Exception :" + e.getMessage());
//			logger.error("Step No. {}: Failed to enter data in {} textbox", n, actualResult);
//			logger.error("Exception: {}", e.getMessage());

		}

	}

	// =============================================SendKeys Without
	// Highlight======================================

	/**
	 * Method to SendText without Highlighting the respective Webelement
	 */

	public void sendKeysWithoutHighlight(WebElement element, String stepDescription, String text,
			String acceptanceCriteria,

			String actualResult, String scName) {

		try {
			n = n + 1;
//			element.clear();
//			highlightEle2(element);
			String[][] data = {

					{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>",

							"<b>Actual Result</b>", },

					{ String.valueOf(n), stepDescription, acceptanceCriteria,

							"Successfully " + "</br>" + "entered " + "<font color=#24d5d8>" + "<b>" + text + "</b>"

									+ "</font>" + "</br>" + " as a " + "<b>" + actualResult + "</b>" + "</br>"

									+ " in a textbox." } };
			Markup tableMarkup = MarkupHelper.createTable(data);
			modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());
			test.log(Status.PASS, modifiedMarkup);

			element.sendKeys(text);

			attachScreenshot(driver, true, scName, "sendKeysWithoutHighlight");
			jsExecutor.executeScript("arguments[0].style.border=''", element);
//				logger.info("Step No. {} completed successfully.", n);
		} catch (Exception e) {
			n = n + 1;
			attachScreenshot(driver, true, scName, "sendKeysWithoutHighlight");
			test.log(Status.FAIL,
					" <b>Step No. " + n + "</b> " + " Failed to enter data in " + "</br>" + actualResult + " textBox");
			test.log(Status.FAIL, "Exception :" + e.getMessage());
//				logger.error("Step No. {}: Failed to enter data in {} textbox", n, actualResult);
//				logger.error("Exception: {}", e.getMessage());

		}

	}

	// ===============================================Click the
	// WebElement==========================================

	/**
	 * Method to click the WebElement
	 */

	public void waitForElementToBeVisible(WebElement element, int timeoutInSeconds, int pollingIntervalInMilliseconds) {
		try {
			// Create a WebDriverWait with custom timeout and polling interval
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));

			// Set the polling interval for checking visibility
			wait.pollingEvery(Duration.ofMillis(pollingIntervalInMilliseconds)).ignoring(NoSuchElementException.class) // Ignore
																														// if
																														// element
																														// is
																														// not
																														// found
																														// initially
					.ignoring(StaleElementReferenceException.class); // Ignore if element becomes stale during wait
			// Wait until the element is visible or the timeout is reached
			wait.until(new ExpectedCondition<Boolean>() {
				public Boolean apply(WebDriver driver) {
					try {
						// Check if the element is displayed and return true if visible
						return element.isDisplayed();
					} catch (StaleElementReferenceException e) {
						// If the element becomes stale, retry visibility check
						return false;
					}
				}
			});
		} catch (TimeoutException e) {
			// If element is not visible after the timeout
			throw new TimeoutException("Element was not visible after waiting for " + timeoutInSeconds + " seconds.");
		}
	}


//update waitForElementToBeVisible for future releasebuilt
//public void waitForElementToBeVisible(WebElement element, int timeoutInSeconds, int pollingIntervalInMilliseconds) {
//    try {
//        // Create a WebDriverWait with custom timeout and polling interval
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
//        
//        // Set the polling interval for checking visibility
//        wait.pollingEvery(Duration.ofMillis(pollingIntervalInMilliseconds))
//            .ignoring(NoSuchElementException.class) // Ignore if element is not found initially
//            .ignoring(StaleElementReferenceException.class); // Ignore if element becomes stale during wait
//
//        // Wait until the element is visible or the timeout is reached
//        wait.until(ExpectedConditions.visibilityOf(element));
//    } catch (TimeoutException e) {
//        // If element is not visible after the timeout
//        throw new TimeoutException("Element was not visible after waiting for " + timeoutInSeconds + " seconds.");
//    }
//}
	
	

	public void click2(WebElement element, String stepDescription, String acceptanceCriteria, String actualResult,
			String scName) {

		try {
			n = n + 1;
			waitForElementToBeVisible(element, 120, 500);
			highlightElement2(element);

			String[][] data1 = {
					{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>",
							"<b>Actual Result</b>" },
					{ String.valueOf(n), stepDescription, acceptanceCriteria,
							"<div><b>*</b> Successfully clicked on " + actualResult } };

			Markup tableMarkup = MarkupHelper.createTable(data1);
			String modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());
			test.log(Status.PASS, modifiedMarkup);
			attachScreenshot(driver, true, scName, "click2");
			jsExecutor.executeScript("arguments[0].style.border=''", element);
//			jsExecutor.executeScript("arguments[0].scrollIntoView();",element );

			boolean clickSuccessful = false;
			int attempts = 0;
			while (!clickSuccessful && attempts < 3) {
				try {
					// Wait for the element to be clickable
					waitForElementVisibile(element);
					element.click();
					clickSuccessful = true; // Set to true if the click is successful
				} catch (Exception e) {
					attempts++;
					if (attempts == 3) {
						// Fallback to Actions Class click if Simple click fails after 3 attempts
						Actions actions = new Actions(driver);
						waitForElementVisibile(element);
						actions.moveToElement(element).click().perform();
						clickSuccessful = true;
					}
				}
			}

			if (!clickSuccessful) {
				throw new Exception("Failed to click the element after multiple attempts.");
			}

			// TimeUtil.shortWait();
			--screenshotCounter;
			attachScreenshot(driver, true, scName, "click2");
			screenshotCounter = Math.round(screenshotCounter);
		} catch (Exception e) {
			test.log(Status.FAIL, " <b>Step No. " + n + "</b> " + " Failed to click " + actualResult);
			test.log(Status.FAIL, "Exception :" + e.getMessage());
			attachScreenshot(driver, true, scName, "click2");
		}

	}


//update click2 method for future release build forloading issues
//public void click2(WebElement element, String stepDescription, String acceptanceCriteria, String actualResult, String scName) {
//    try {
//        n = n + 1;
//        waitForElementToBeVisible(element, 120, 500);
//        highlightElement2(element);
//
//        String[][] data1 = {
//            { "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>", "<b>Actual Result</b>" },
//            { String.valueOf(n), stepDescription, acceptanceCriteria, "<div><b>*</b> Successfully clicked on " + actualResult }
//        };
//
//        Markup tableMarkup = MarkupHelper.createTable(data1);
//        String modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());
//        test.log(Status.PASS, modifiedMarkup);
//        attachScreenshot(driver, true, scName, "click2");
//        jsExecutor.executeScript("arguments[0].style.border=''", element);
//
//        boolean clickSuccessful = false;
//        int attempts = 0;
//        while (!clickSuccessful && attempts < 3) {
//            try {
//                // Wait for the element to be clickable
//                waitForElementToBeVisible(element, 10, 500);
//                element.click();
//                clickSuccessful = true; // Set to true if the click is successful
//            } catch (Exception e) {
//                attempts++;
//                if (attempts == 3) {
//                    // Fallback to Actions Class click if Simple click fails after 3 attempts
//                    Actions actions = new Actions(driver);
//                    waitForElementToBeVisible(element, 10, 500);
//                    actions.moveToElement(element).click().perform();
//                    clickSuccessful = true;
//                }
//            }
//        }
//
//        if (!clickSuccessful) {
//            throw new Exception("Failed to click the element after multiple attempts.");
//        }
//
//        --screenshotCounter;
//        attachScreenshot(driver, true, scName, "click2");
//        screenshotCounter = Math.round(screenshotCounter);
//    } catch (Exception e) {
//        test.log(Status.FAIL, " <b>Step No. " + n + "</b> " + " Failed to click " + actualResult);
//        test.log(Status.FAIL, "Exception :" + e.getMessage());
//        attachScreenshot(driver, true, scName, "click2");
//    }
//}

	// ===============================================Click the
	// WebElement==========================================

	/**
	 * Method to click the WebElement
	 */

	public void click4(WebElement element, String acceptanceCriteria, String actualResult, String scName) {
		try {
			n = n + 1;

			highlightElement2(element);

			TimeUtil.shortertWait();

			String[][] data1 = {
					{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>",
							"<b>Actual Result</b>" },
					{ String.valueOf(n), "Click on " + scName + ".",
							"<div><b>*</b> " + scName + " Should be clicked." + acceptanceCriteria,
							"<div><b>*</b> Successfully clicked on " + scName + "." + actualResult } };

			Markup tableMarkup = MarkupHelper.createTable(data1);
			String modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());
			test.log(Status.PASS, modifiedMarkup);
			attachScreenshot(driver, true, scName, "click4");
			jsExecutor.executeScript("arguments[0].style.border=''", element);
			element.click();
			TimeUtil.shortWait();
			--screenshotCounter;
			attachScreenshot(driver, true, scName, "click4");
			screenshotCounter = Math.round(screenshotCounter);
		} catch (Exception e) {
			n = n + 1;
			test.log(Status.FAIL, " <b>Step No. " + n + "</b> " + " Failed to click " + actualResult);
			test.log(Status.FAIL, "Exception :" + e.getMessage());
			attachScreenshot(driver, true, scName, "click4");
		}
	}

	// ======================================================Attach
	// ScreenShot===========================================

	/**
	 * Method to Attach Screenshot
	 */
	public void attachScreenshot(WebDriver driver, boolean testCaseResult, String classname, String methodType) {
		List<String> listClassName = Arrays
				.asList(Thread.currentThread().getStackTrace()[2].getClassName().split("\\."));
		String className = listClassName.get(listClassName.size() - 1);
		screenshotCounter = screenshotCounter + 1.0;

		try {
			if (testCaseResult) {
				if (prop.getProperty("ScreenCapture").equalsIgnoreCase("YES")) {

					if ("sendKeys".equalsIgnoreCase(methodType)) {
						String screenshotDescription = String.format("%.1f - %s", screenshotCounter,
								"<span style=\"word-break: keep-all;\">" + classname + "</span>");
						// Attach screenshot for sendKeys
						test.pass(MediaEntityBuilder.createScreenCaptureFromBase64String(
								takeScreenshot(driver, className), screenshotDescription).build());
					} else if ("click2".equalsIgnoreCase(methodType)) {
						String screenshotDescription = String.format("%.1f - %s", screenshotCounter,
								"<span style=\"word-break: keep-all;\">" + classname + "</span>");
						// Attach screenshot for click2
						test.pass(MediaEntityBuilder.createScreenCaptureFromBase64String(
								takeScreenshot(driver, className), screenshotDescription).build());
						screenshotCounter += 0.1;
					} else if ("click4".equalsIgnoreCase(methodType)) {
						String screenshotDescription = String.format("%.1f - %s", screenshotCounter,
								"<span style=\"word-break: keep-all;\">" + classname + "</span>");
						// Attach screenshot for click2
						test.pass(MediaEntityBuilder.createScreenCaptureFromBase64String(
								takeScreenshot(driver, className), screenshotDescription).build());
						screenshotCounter += 0.1;
					}
				}
			} else {
				String screenshotDescription = String.format("%.1f - %s", screenshotCounter, classname);
				if ("sendKeys".equalsIgnoreCase(methodType)) {
					// Attach screenshot for sendKeys
					test.fail(MediaEntityBuilder.createScreenCaptureFromBase64String(takeScreenshot(driver, className),
							screenshotDescription).build());
				} else if ("click2".equalsIgnoreCase(methodType)) {
					// Attach screenshot for click2
					test.fail(MediaEntityBuilder.createScreenCaptureFromBase64String(takeScreenshot(driver, className),
							screenshotDescription).build());
				} else if ("click4".equalsIgnoreCase(methodType)) {
					// Attach screenshot for click2
					test.fail(MediaEntityBuilder.createScreenCaptureFromBase64String(takeScreenshot(driver, className),
							screenshotDescription).build());
				}
			}
		} catch (Exception e) {
			test.log(Status.FAIL, "Exception at Screen Capturing :" + e.getMessage());
		}
	}

	// =================================================SendKeys======================================================

	/**
	 * Method to use Sendkeys and for OQ Format
	 */

	public void sendKeys2(WebElement element, String stepDescription, String text, String acceptanceCriteria,

			String actualResult, String scName) {

		try {

			n = n + 1;

			element.clear();

			highlightElement2(element);

			String[][] data = {

					{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>",
							"<b>Actual Result</b>", },
					{ String.valueOf(n), stepDescription, acceptanceCriteria, actualResult } };

			Markup tableMarkup = MarkupHelper.createTable(data);

			modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());

			test.log(Status.PASS, modifiedMarkup);

			new WebDriverWait(driver, Duration.ofSeconds(30)).until(ExpectedConditions.visibilityOf(element));

			element.sendKeys(text);

			attachScreenshot(driver, true, scName, "sendKeys");

			jsExecutor.executeScript("arguments[0].style.border=''", element);

//			logger.info("Step No. {} completed successfully.", n);

		} catch (Exception e) {

			n = n + 1;

			attachScreenshot(driver, true, scName, "sendKeys");

			test.log(Status.FAIL,

					" <b>Step No. " + n + "</b> " + " Failed to enter data in " + "</br>" + actualResult + " textBox");

			test.log(Status.FAIL, "Exception :" + e.getMessage());

		}

	}

	// ================================================Capture Full Page
	// screenshot===================================

	/**
	 * Method to Capture Full pAge Screenshot
	 */
	public void captureFullPageScreenshot(String screenshotName, boolean scrollIfNecessary) {

		long scrollHeight = (Long) ((JavascriptExecutor) driver).executeScript("return document.body.scrollHeight;");

		long viewportHeight = (Long) ((JavascriptExecutor) driver).executeScript("return window.innerHeight;");

		if (scrollIfNecessary && scrollHeight > viewportHeight) {

			// Scroll and capture screenshots

			long totalHeight = (Long) ((JavascriptExecutor) driver).executeScript(
					"return Math.max( document.body.scrollHeight, document.body.offsetHeight, document.documentElement.clientHeight, document.documentElement.scrollHeight, document.documentElement.offsetHeight );");

			int scrollCounter = 0;

			while (scrollCounter < totalHeight) {

				@SuppressWarnings("unused")
				File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

				// Save or process the screenshot file as needed

				((JavascriptExecutor) driver).executeScript("window.scrollBy(0, " + viewportHeight + ");");

				scrollCounter += viewportHeight;

			}

		} else {

			// Capture a single screenshot (no scrolling required)

			@SuppressWarnings("unused")
			File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

			// Save or process the screenshot file as needed

		}

	}

	// ==============================================SendText Without
	// Highlighting==================================

	/**
	 * Method to sendText Without Highlighting
	 */

	public static void sendTextWithoutHighlight(WebElement element, String text, String elementName)
			throws NoSuchElementException {
		try {
			waitForElementVisibile(element);
//					highLightEle(driver, element, elementName, test);
			element.clear();
			element.sendKeys(text.trim());
//					test.log(Status.PASS, "Successfully entered \"" + text + "\" in the \"" + elementName + "\" textbox");
//					captureScreenbase64(driver, true, elementName);
		} catch (WebDriverException e) {
//					test.log(Status.FAIL, "Failed to enter data in \"" + elementName + "\" textbox");
//					test.log(Status.FAIL, "Exception: " + e.getCause().getMessage());
//					String errorMsg = "Failed to enter data in \"" + elementName + "\" textbox" + e.getMessage();
			Throwable cause = e.getCause();

			if (cause != null) {
				test.log(Status.FAIL, "Failed to enter data in \"" + elementName + "\" textbox");
				test.log(Status.FAIL, "Exception: " + cause.getMessage());
				String errorMsg = "Failed to enter data in \"" + elementName + "\" textbox" + e.getMessage();
				captureScreen(driver, true, elementName);
				soft.fail(errorMsg, e);
			}
		}
	}

	// ============================================Click OK
	// Popup========================================================

	/**
	 * Method to click ok Pop up
	 */

	public static void clickOkPopUpUsingRobot() {
		try {
			Robot robot = new Robot();

			// Press Enter key to accept the alert
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
		} catch (AWTException e) {
			e.printStackTrace();
		}

	}
	// =========================================HandleReportPopup======================================================

	/**
	 * Method to Handle Report Pop-up
	 *
	 * @throws AWTException
	 */
	public void handelingReportPopup() throws AWTException {
		Robot robot = new Robot();

		// Type username
		String username = "<username>";
		for (char c : username.toCharArray()) {
			int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
			robot.keyPress(keyCode);
			robot.keyRelease(keyCode);
		}

		// Tab to switch to password field
		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);

		// Type password
		String password = "<password>";
		for (char c : password.toCharArray()) {
			int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
			robot.keyPress(keyCode);
			robot.keyRelease(keyCode);
		}

		// Press Enter to submit
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);

		// Continue with your Selenium actions after authentication
		// For example:
		// driver.findElement(By.id("some_element_id")).click();

		// Remember to close the WebDriver instance when done
		driver.quit();

	}

	// =======================================Implicit Short
	// Wait======================================================

	/**
	 * Method to apply Implicit Waits
	 */
	public void implicitShortWait() {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	}

	// =======================================Implicit Medium
	// Wait======================================================

	/**
	 * Method to apply Implicit Medium Waits
	 */
	public void implicitMediumWait() {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}

	// =======================================Implicit Long
	// Wait======================================================

	/**
	 * Method to apply Implicit Medium Waits
	 */
	public void implicitLongWait() {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));

	}

	// =================================================Verify Total
	// Records==========================================

	/**
	 * Method to Verify Total Records Count
	 */
	public void verifyTotalRecordsCountWithApplyButton(WebElement buttonApplyApp, WebElement TotalRecordbutton,
			WebElement totalRecordCountMessage, WebElement buttonRecordsCountClose) {
		TimeUtil.shortWait();
		highLightEle(driver, buttonApplyApp, "Apply button", test);
		click2(buttonApplyApp, "Click on Apply button.", CommonStrings.ApplyButton_AC.getValue(),
				CommonStrings.ApplyButton_AR.getValue(), "Apply button");
		highLightEle(driver, TotalRecordbutton, "Total Records button ", test);
		click2(TotalRecordbutton, "Click on 'TotalRecords Count' icon.",
				CommonStrings.TotalRecordCountButton_AC.getValue(), CommonStrings.TotalRecordCountButton_AR.getValue(),
				"Total Records Count icon");
		highLightEle(driver, totalRecordCountMessage, "Total Rcords CountMessage", test);
		highLightEle(driver, buttonRecordsCountClose, "Records Count Close button", test);
		click2(buttonRecordsCountClose, "Click on Records Count Close icon.",
				CommonStrings.TotalRecordCountClsBtn_AC.getValue(), CommonStrings.TotalRecordCountClsBtn_AR.getValue(),
				"Records Count Close icon");

	}

	// ===========================================Initiated
	// By========================================================

	/**
	 * Method to pass Initiated By
	 *
	 * @param SignedBy
	 * @return
	 */

	public String initiatedBy(WebElement SignedBy) {
		String str = SignedBy.getAttribute("value");
		String[] initiatedBy = str.split("\\(");
		String username = initiatedBy[0];
		return username;
	}

	// ===========================================get Tomorrow
	// Date===============================================

	/**
	 * Method to get Tomorrow date
	 */
	public static String getTomorrowDate(String desiredFormat) {
		// Get current date

		desiredFormat = "dd MMM yyyy";
		LocalDate currentDate = LocalDate.now();

		// Add one day to the current date to get tomorrow's date
		LocalDate tomorrowDate = currentDate.plusDays(1);

		// Format the new date
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern(desiredFormat);
		return tomorrowDate.format(formatter);
	}
	// ==============================================Approve Object
	// Flow=============================================

	/**
	 * Method to Approve Object Flow
	 */
	public void approvalForObjectFlow2(HashMap<String, String> testData, Object pageObject, String pageClassName)
			throws ClassNotFoundException {
		if (testData.get("noOfApprovalReq").contains("1")
				|| testData.get("noOfApprovalReq").contains("2") && testData.get("noOfApprovalReq") != null &&

						testData.get("noOfApprovalComp").contains("0")) {

			String className = this.getClass().getName();
			System.out.println(className);
			findAndInvokeMethod("approval_no1", pageObject, pageClassName);

		}
		if (!testData.get("noOfApprovalReq").contains("1") && testData.get("noOfApprovalReq").contains("2")
				&& testData.get("noOfApprovalReq") != null)
//|| testData.get("noOfApprovalComp").contains("1"))
		{
			findAndInvokeMethod("approval_no2", pageObject, pageClassName);
		}
		if (testData.get("noOfApprovalReq").contains("0") && testData.get("noOfApprovalReq") != null) {

			System.out.println("No approvals required");
		}

	}
	// =======================================Find And Invoke
	// Method=================================================\

	/**
	 * Method to find and Invoke Method
	 */
	@SuppressWarnings("deprecation")
	public boolean findAndInvokeMethod(String methodNamePart, Object pageObject, String pageClassName) {
		try {
			Class<?> pageClass = Class.forName(pageClassName);
			Method[] methods = pageClass.getDeclaredMethods();
			for (Method method : methods) {
				if (method.getName().contains(methodNamePart)) {
					System.out.println("Method containing '" + methodNamePart + "' found in "
							+ pageClass.getSimpleName() + ": " + method.getName());
					if (!method.isAccessible()) {
						method.setAccessible(true);
					}
					method.invoke(pageObject); // Invoke method on pageObject instance
					return true;
				}
			}
			System.out.println("No method containing '" + methodNamePart + "' found in " + pageClass.getSimpleName());
		} catch (Exception e) {
			e.printStackTrace();
			System.out.println("Error invoking method containing '" + methodNamePart + "': " + e.getMessage());
		}
		return false;

	}

	// ===================================================Fluent
	// Wait====================================================

	/**
	 * Method to Apply Fluent Wait
	 *
	 * @param element
	 */
	public static void fluent_Wait(WebElement element) {

		FluentWait<WebDriver> wait = new FluentWait<>(driver).withTimeout(Duration.ofSeconds(20))
				.pollingEvery(Duration.ofMillis(500)).ignoring(org.openqa.selenium.NoSuchElementException.class);

		wait.until(ExpectedConditions.elementToBeClickable(element));

	}

	// =============================================getClassName==================================================

	/**
	 * Method to get ClassName
	 *
	 * @return
	 */
	public static String getTestClassName() {
		StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
		for (StackTraceElement element : stackTrace) {
			try {
				Class<?> clazz = Class.forName(element.getClassName());
				if (isTestClass(clazz)) {
					return clazz.getName();
				}
			} catch (ClassNotFoundException e) {
				// Handle the exception
			}
		}
		return null;
	}

	// =========================================Is Test
	// Class========================================================
	/**
	 * Method for IsTestClass Verification
	 */

	private static boolean isTestClass(Class<?> clazz) {
		// Here we assume that test classes are annotated with @Test annotation (from
		// JUnit or TestNG)
		return clazz.isAnnotationPresent(org.testng.annotations.Test.class);
	}

	// =================================================File Upload Using
	// SendKeys=========================================

	/**
	 * Method to upload the File Using SendKeys
	 *
	 * @param element
	 * @param Path
	 */
	public void FileUploadWithSendKeys(WebElement element, String Path) {

		File uploadFile = new File(System.getProperty("user.dir") + Path);

		element.sendKeys(uploadFile.getAbsolutePath());
	}
	// ==========================================Click and
	// Wait======================================================

	/**
	 * Method to Click and Wait for Next Element
	 */
	public void clickAndWaitforNextElement(WebElement element, WebElement nextWebElement, String stepDescription,
			String acceptanceCriteria, String actualResult, String scName) {

		try {

			n = n + 1;

			fluent_Wait(element);
			highlightElement2(element);

			String[][] data1 = {

					{ "<b>Step No</b>", "<b>Step Description</b>", "<b>Acceptance Criteria</b>",

							"<b>Actual Result</b>" },

					{ String.valueOf(n), stepDescription, acceptanceCriteria,

							"<div><b>*</b> Successfully clicked on " + actualResult } };

			Markup tableMarkup = MarkupHelper.createTable(data1);
			String modifiedMarkup = modifyColumnWidth(tableMarkup.getMarkup());
//	logger.info(modifiedMarkup);
			test.log(Status.PASS, modifiedMarkup);
			attachScreenshot(driver, true, scName, "click2");
			jsExecutor.executeScript("arguments[0].style.border=''", element);
//			jsExecutor.executeScript("arguments[0].scrollIntoView();",element );
			element.click();
			// TimeUtil.shortWait();
			waitForElementVisibile(nextWebElement);

			TimeUtil.shortWait();
			--screenshotCounter;

			attachScreenshot(driver, true, scName, "click2");

			screenshotCounter = Math.round(screenshotCounter);
		} catch (Exception e) {

			test.log(Status.FAIL, " <b>Step No. " + n + "</b> " + " Failed to click " + actualResult);
			test.log(Status.FAIL, "Exception :" + e.getMessage());
			attachScreenshot(driver, true, scName, "click2");

		}

	}

	public static void waitForElementClickable(WebElement ele) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
		boolean elementPresence = ele.isDisplayed();
		if (elementPresence == false) {
			TimeUtil.mediumWait();
		}
	}

	// =================Select Date Code=======================//
	public void selectDate(WebElement yearDropDown, WebElement monthDropDown, List<WebElement> dateElements,
			String year, String month, String day) {
		try {
			// Year Selection
			Select selectYear = new Select(yearDropDown);
			String selectedText = selectYear.getFirstSelectedOption().getText();

			System.out.println("Selected Year: " + selectedText);

			// Compare the text with your expected value
			String expectedText = year;

			if (!selectedText.equals(expectedText)) {
				// Year is different, select the expected year
				selectYear.selectByVisibleText(year);
				TimeUtil.shortWait();
			}

			// Month Selection
			Select selectMonth = new Select(monthDropDown);
			selectMonth.selectByVisibleText(month);

			TimeUtil.shortWait();

			// Date Selection
			for (WebElement date : dateElements) {
				String dateText = date.getText();
				if (dateText.equals(day)) {
					date.click();
					break;
				}
			}
		} catch (Exception e) {
			// Handle the exception appropriately, log, or report it
			e.printStackTrace();
		}
	}

	// ===================Save UniqueCode Method====================================

	public static void saveUniqueCode(WebDriver driver, WebElement element) {
		waitForElementVisibile(element);
		String message = element.getText().trim();
		System.out.println(message);
		String[] str = message.split(":");
		String saveuniqueCode = str[1].trim();
		uniqueCode = saveuniqueCode;

		if (saveuniqueCode.contains("-ER")) {
			extensionOfReviewDateUniqueCode = saveuniqueCode;
			uniqueCode = extensionOfReviewDateUniqueCode;
			System.out.println(extensionOfReviewDateUniqueCode);
		} else if (saveuniqueCode.contains("-RR")) {
			revisionUniqueCode = saveuniqueCode;
			uniqueCode = revisionUniqueCode;
			System.out.println(revisionUniqueCode);
		} else if (saveuniqueCode.contains("-DC")) {
			correctionUniqueCode = saveuniqueCode;
			uniqueCode = correctionUniqueCode;
			System.out.println(correctionUniqueCode);
		} else if (saveuniqueCode.contains("-S-1")) {
			documentStatusChangeUniqueCode = saveuniqueCode;
			uniqueCode = documentStatusChangeUniqueCode;
			System.out.println(documentStatusChangeUniqueCode);
		} else if (saveuniqueCode.contains("/PR")) {
			printRequestUniqeCode = saveuniqueCode;
			uniqueCode = printRequestUniqeCode;
			System.out.println(printRequestUniqeCode);
		} else if (saveuniqueCode.contains("/RP")) {
			rePrintRequestUniqeCode = saveuniqueCode;
			uniqueCode = rePrintRequestUniqeCode;
			System.out.println(printRequestUniqeCode);
		} else if (saveuniqueCode.contains("/SPPD")) {
			documentTransferUniqueCode = saveuniqueCode;
			TransferuniqueCode = documentTransferUniqueCode;
			System.out.println(documentTransferUniqueCode);
		} else if (saveuniqueCode.contains("-Rev")) {
			ADCR_UniqueCode = saveuniqueCode;
			uniqueCode = ADCR_UniqueCode.replaceAll("(?<=-000).*", "");

			System.out.println(printRequestUniqeCode);
		}

		else {
			System.out.println("Unknown unique code prefix: " + saveuniqueCode);
		}
		System.out.println();
	}

	/**
	 * This method saves the unique code from the given WebElement
	 *
	 */
	public static void saveUniqueCodeImport(WebDriver driver, WebElement element, String key) {
		waitForElementVisibile(element);
		String message = element.getText().trim();
		System.out.println(message);
		String[] str = message.split(":");
		String saveuniqueCode = str[1].trim();
		uniqueCode = saveuniqueCode;
		uniqueCodeMap.put(key, uniqueCode);

		// Store the unique code in the map if a key is provided
		if (key != null && !key.isEmpty()) {
			uniqueCodeMap.put(key, uniqueCode);
		}

		System.out.println();

	}

	public static void checkIsElemetPresent(WebElement element) {

		try {
			isElemetPresent = element.isDisplayed();
		} catch (NoSuchElementException e) {
			isElemetPresent = false;
		}
	}

	public static void saveDocument() throws Exception {

		// Create a Robot instance
		Robot robot = new Robot();

		// Wait for the dialog to open
		Thread.sleep(15000);

		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_TAB);
		robot.keyPress(KeyEvent.VK_SHIFT);
		robot.keyPress(KeyEvent.VK_TAB);
		robot.keyRelease(KeyEvent.VK_SHIFT);
		robot.keyRelease(KeyEvent.VK_TAB);
		Thread.sleep(500); // Wait for focus change

		// Simulate typing the filename
		String fileName = "exampleFileName.txt";
		for (char c : fileName.toCharArray()) {
			robot.keyPress(Character.toUpperCase(c));
			robot.keyRelease(Character.toUpperCase(c));
			Thread.sleep(100); // Small delay between key presses
		}

		// Simulate pressing Enter to save the file
		robot.keyPress(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

	public static void saveDocument(String documentPathWithExtension) {
		try {
			Robot robot = new Robot();

			// Set the file path to clipboard
			StringSelection stringSelection = new StringSelection(documentPathWithExtension);
			Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
			clipboard.setContents(stringSelection, null);

			// Wait for the save dialog to appear
			Thread.sleep(15000);
			String fileName = "exampleFileName.txt";
			for (char c : fileName.toCharArray()) {
				robot.keyPress(Character.toUpperCase(c));
				robot.keyRelease(Character.toUpperCase(c));
				Thread.sleep(100); // Small delay between key presses
			}
			// Wait for the paste action to complete
			Thread.sleep(1000);

			// Simulate pressing ENTER to save the file
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);

			// Optional: Log success or handle exceptions
			System.out.println("Document saved successfully.");

		} catch (Exception e) {
			e.printStackTrace();
			// Optional: Log failure
			System.err.println("Failed to save document.");
		}
	}

	public void myTasksOptionsRecordSelection(WebElement doscIQRecords, WebElement selectedOption) {

		switchToBodyFrame(driver);
		//
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(500));

		wait.until(ExpectedConditions.visibilityOf(doscIQRecords));

		if (doscIQRecords.getText() != null) {

			if (Integer.parseInt(doscIQRecords.getText().replace("(", "").replace(")", "").trim()) <= 0) {

				doscIQRecords.click();
			}
		}

		wait.until(ExpectedConditions.visibilityOf(selectedOption));

	}

	// .......Print fileSave Code.....................//

	public static void saveFileDialog(String fileName) {
		try {
			Robot robot = new Robot();

			// Type the file name character by character
			for (char c : fileName.toCharArray()) {
				int keyCode = KeyEvent.getExtendedKeyCodeForChar(c);
				if (KeyEvent.CHAR_UNDEFINED == keyCode) {
					throw new RuntimeException("Key code not found for character '" + c + "'");
				}
				robot.keyPress(keyCode);
				robot.keyRelease(keyCode);
			}

			// Press Tab to shift focus to the Save button
			TimeUtil.mediumWait();
			robot.keyPress(KeyEvent.VK_TAB);
			TimeUtil.mediumWait();
			robot.keyRelease(KeyEvent.VK_TAB);
			TimeUtil.mediumWait();
			// Press Enter to click the Save button
			robot.keyPress(KeyEvent.VK_ENTER);
			TimeUtil.mediumWait();
			robot.keyRelease(KeyEvent.VK_ENTER);
			TimeUtil.mediumWait();
		} catch (Exception e) {
			System.out.println("Error in saveFileDialog: " + e.getMessage());
		}
	}

	// Caliber CCC Window Handling
	public static void CaliberClientWindowHandle() {
		try {

			Thread.sleep(20000);
			Robot robot = new Robot();

			Thread.sleep(2000);

			// Move the mouse to the Close button coordinates (Update X and Y as required)
			robot.mouseMove(1294, 681);

			// Perform mouse click
			robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
			robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
			// Closing time

		} catch (Exception e) {
			e.printStackTrace();

		}

		finally {
			try {
				// Closing periodF
				Thread.sleep(20000);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	// Run Time Preview Handle
	public static void ScrollRunTimePreview() {

		try {
			// Switch to the parent frame, then to the target frame where the preview screen
			// is located
			Thread.sleep(2000);

			driver.switchTo().parentFrame();
			driver.switchTo().frame(1);

			// Create an instance of Actions class
			Actions actions = new Actions(driver);

			// Locate scroll buttons inside the frame
			WebElement scrollDownElement = driver.findElement(By.id("next")); // Locator for "Next" button
			WebElement scrollUpElement = driver.findElement(By.id("previous")); // Locator for "Previous" button

			// Scroll Down
			System.out.println("Scrolling down...");
			for (int i = 0; i < 20; i++) {
				Thread.sleep(50);
				if (scrollDownElement.isDisplayed() && scrollDownElement.isEnabled()) {
					actions.moveToElement(scrollDownElement).click().perform(); // Click using Actions class
					Thread.sleep(50); // Pause for smoother scrolling
				} else {
					System.out.println("Reached the end of scroll down.");
					break;
				}
			}

			// Wait between scroll down and scroll up
			System.out.println("Waiting before scrolling up...");
			Thread.sleep(2000); // Adjust wait time as needed

			// Scroll Up
			System.out.println("Scrolling up...");
			for (int i = 0; i < 20; i++) {
				Thread.sleep(50);
				if (scrollUpElement.isDisplayed() && scrollUpElement.isEnabled()) {
					actions.moveToElement(scrollUpElement).click().perform(); // Click using Actions class
					Thread.sleep(50); // Pause for smoother scrolling
				} else {
					System.out.println("Reached the top of scroll up.");
					break;
				}
			}
		}

		catch (Exception e) {
			System.out.println("Unexpected error occurred: " + e.getMessage());
		} finally {
			// Switch back to the default content to maintain a clean WebDriver state
			driver.switchTo().defaultContent();
		}

	}

	public static void editWordDocument() {
		try {
			Thread.sleep(15000);
			Robot robot = new Robot();

			// Delete page content
			robot.keyPress(KeyEvent.VK_CONTROL);
			robot.keyPress(KeyEvent.VK_SHIFT);
			for (int i = 0; i < 31; i++) {
				robot.keyPress(KeyEvent.VK_DOWN);
				robot.keyRelease(KeyEvent.VK_DOWN);
				Thread.sleep(100);
			}
			robot.keyRelease(KeyEvent.VK_SHIFT);
			robot.keyRelease(KeyEvent.VK_CONTROL);
			Thread.sleep(1000);
			robot.keyPress(KeyEvent.VK_BACK_SPACE);
			robot.keyRelease(KeyEvent.VK_BACK_SPACE);
			System.out.println("Page content deleted successfully!");
			Thread.sleep(3000);

			// Type modification text
			for (char c : DocumentText.MODOFICATION.getText().toCharArray()) {
				if (Character.isUpperCase(c)) {
					robot.keyPress(KeyEvent.VK_SHIFT);
					robot.keyPress(KeyEvent.getExtendedKeyCodeForChar(c));
					robot.keyRelease(KeyEvent.getExtendedKeyCodeForChar(c));
					robot.keyRelease(KeyEvent.VK_SHIFT);
				} else if (Character.isLetterOrDigit(c) || c == ' ') {
					robot.keyPress(KeyEvent.getExtendedKeyCodeForChar(c));
					robot.keyRelease(KeyEvent.getExtendedKeyCodeForChar(c));
				} else {
					switch (c) {
					case ',':
						robot.keyPress(KeyEvent.VK_COMMA);
						robot.keyRelease(KeyEvent.VK_COMMA);
						break;
					case '.':
						robot.keyPress(KeyEvent.VK_PERIOD);
						robot.keyRelease(KeyEvent.VK_PERIOD);
						break;
					case '!':
						robot.keyPress(KeyEvent.VK_SHIFT);
						robot.keyPress(KeyEvent.VK_1);
						robot.keyRelease(KeyEvent.VK_1);
						robot.keyRelease(KeyEvent.VK_SHIFT);
						break;
					case '@':
						robot.keyPress(KeyEvent.VK_SHIFT);
						robot.keyPress(KeyEvent.VK_2);
						robot.keyRelease(KeyEvent.VK_2);
						robot.keyRelease(KeyEvent.VK_SHIFT);
						break;
					default:
						System.out.println("Special character not handled: " + c);
					}
				}
			}
			robot.keyPress(KeyEvent.VK_ENTER);
			robot.keyRelease(KeyEvent.VK_ENTER);
			Thread.sleep(2000);

			// Type additional text
			for (char c : DocumentText.ADDITIONAL_TEXT.getText().toCharArray()) {
				if (Character.isUpperCase(c)) {
					robot.keyPress(KeyEvent.VK_SHIFT);
					robot.keyPress(KeyEvent.getExtendedKeyCodeForChar(c));
					robot.keyRelease(KeyEvent.getExtendedKeyCodeForChar(c));
					robot.keyRelease(KeyEvent.VK_SHIFT);
				} else if (Character.isLetterOrDigit(c) || c == ' ') {
					robot.keyPress(KeyEvent.getExtendedKeyCodeForChar(c));
					robot.keyRelease(KeyEvent.getExtendedKeyCodeForChar(c));
				} else {
					switch (c) {
					case ',':
						robot.keyPress(KeyEvent.VK_COMMA);
						robot.keyRelease(KeyEvent.VK_COMMA);
						break;
					case '.':
						robot.keyPress(KeyEvent.VK_PERIOD);
						robot.keyRelease(KeyEvent.VK_PERIOD);
						break;
					case '!':
						robot.keyPress(KeyEvent.VK_SHIFT);
						robot.keyPress(KeyEvent.VK_1);
						robot.keyRelease(KeyEvent.VK_1);
						robot.keyRelease(KeyEvent.VK_SHIFT);
						break;
					case '@':
						robot.keyPress(KeyEvent.VK_SHIFT);
						robot.keyPress(KeyEvent.VK_2);
						robot.keyRelease(KeyEvent.VK_2);
						robot.keyRelease(KeyEvent.VK_SHIFT);
						break;
					default:
						System.out.println("Special character not handled: " + c);
					}
				}
			}
			Thread.sleep(3000);

			// Close document (adjust coordinates as needed)
			robot.mouseMove(128, 680);
			robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
			robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
			Thread.sleep(30000);

			// Confirm track changes
			robot.mouseMove(739, 429);
			robot.mousePress(InputEvent.BUTTON1_DOWN_MASK);
			robot.mouseRelease(InputEvent.BUTTON1_DOWN_MASK);
			Thread.sleep(2000);

			// Switch to frame
			String frameAddress = "(//div[@class='body'])[1]/iframe[contains(@src,'/DocsIQ_310/DocumentPreviewHandler/PDFDocumentViewer')]";
			WebElement frame = driver.findElement(By.xpath(frameAddress));
			driver.switchTo().frame(frame);
			Thread.sleep(2000);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void ReviewCommentsHandle(WebElement documentHyperlink) {

		try {

			TimeUtil.shortWait();
			WebElement iframe = driver.findElement(By.xpath(
					"(//div[@class='body'])[1]/iframe[contains(@src,'/DocsIQ_310/DocumentPreviewHandler/PDFDocumentViewer')]"));
			driver.switchTo().frame(iframe);

			TimeUtil.shortWait();

			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			wait.until(ExpectedConditions.elementToBeClickable(documentHyperlink));
			documentHyperlink.click();
			// Scroll-----------
			// Locate scroll buttons inside the frame
			WebElement scrollDownElement = driver.findElement(By.id("next")); // Locator for "Next" button
			WebElement scrollUpElement = driver.findElement(By.id("previous")); // Locator for "Previous" button

			Actions actions = new Actions(driver);
			// Scroll Down
			System.out.println("Scrolling down...");
			for (int i = 0; i < 20; i++) {
				Thread.sleep(200);
				if (scrollDownElement.isDisplayed() && scrollDownElement.isEnabled()) {
					actions.moveToElement(scrollDownElement).click().perform(); // Click using Actions class
					Thread.sleep(50); // Pause for smoother scrolling
				} else {
					System.out.println("Reached the end of scroll down.");
					break;
				}
			}

			// Wait between scroll down and scroll up
			System.out.println("Waiting before scrolling up...");
			Thread.sleep(3000); // Adjust wait time as needed

			// Scroll Up
			System.out.println("Scrolling up...");
			for (int i = 0; i < 20; i++) {
				Thread.sleep(500);
				if (scrollUpElement.isDisplayed() && scrollUpElement.isEnabled()) {
					actions.moveToElement(scrollUpElement).click().perform(); // Click using Actions class
					Thread.sleep(100); // Pause for smoother scrolling
				} else {
					System.out.println("Reached the top of scroll up.");
					break;
				}
			}
			// --------------------
			
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			
			WebElement pinCommentArea = driver.findElement(By.xpath("//div[@id='textLayerID1']/span[1]"));
			//scrollToViewElement(pinCommentArea);
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			actions.doubleClick(pinCommentArea).perform();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			TimeUtil.mediumWait();
			WebElement savePinComment = driver.findElement(By.xpath("//*[contains(@id,'savebtn')]"));
			String comments = "Check the document thoroughly ans make necessary changes";
			TimeUtil.mediumWait();
			WebElement textArea =  driver.findElement(By.xpath("//textarea[contains(@id,'notetextarea')]"));
			TimeUtil.mediumWait();
			textArea.clear();
			textArea.sendKeys(comments);
			TimeUtil.mediumWait();
			savePinComment.click();
			

		} catch (Exception e) {
			// Log the exception to help with debugging
			System.err.println("Error occurred: " + e.getMessage());
			e.printStackTrace();

		} finally {
			driver.switchTo().defaultContent();
			switchToBodyFrame(driver);
		}

	}
}
