package com.Automation.Base;

import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.SkipException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.Automation.Utils.ConfigsReader;
import com.Automation.Utils.MyScreenRecorder;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class TestEngine {
	public static WebDriver driver;
	public static ExtentReports extent;
	public static ExtentTest test;
	public static ExtentSparkReporter spark;

	private boolean isTestFailed;

	String URL = "";
	public static String testClassName;

	@BeforeTest(alwaysRun = true, enabled = true)
	public void setUp() throws IOException {

		ConfigsReader.readProperties(System.getProperty("user.dir") + "\\configs\\configuration.properties");
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MMMM-yyyy HH.mm.ss");
		testClassName = getClass().getSimpleName();
		System.out.println("TestEngine testCase Name-" + testClassName);
		File file = new File(System.getProperty("user.dir") + "\\TestReports\\" + " docs-iq" + testClassName
				+ ConfigsReader.getPropValue("ScenarioType") + "_Test_Automation" + "_" + dateFormat.format(new Date())
				+ ".html");
		extent = new ExtentReports();
		spark = new ExtentSparkReporter(file);
		spark.loadXMLConfig(System.getProperty("user.dir") + "\\configs\\extent-config.xml");
		extent.attachReporter(spark);
		spark.config().setTheme(Theme.STANDARD);

		if (this.getClass().getSimpleName().contains("Document_Preparation_Request_Approval_AuditTrails_Newflow")) {
			spark.config().setReportName("End To End Scenario Execution - " + "Document Preparation Request(New)");
		} else if (this.getClass().getSimpleName().contains("ReprintRequest_EToE_NewFlow")) {
			spark.config().setReportName("End To End Scenario Execution - " + "Reprint Request");
		} else if (this.getClass().getSimpleName().contains("Document_Repository")) {
			spark.config().setReportName("End To End Scenario Execution - " + "Document_Repository");
		} else if (this.getClass().getSimpleName().contains("Extension_Of_Review_Date_Test")) {
			spark.config().setReportName("End To End Scenario Execution - " + "Extension_Of_Review_Date");
		} else if (this.getClass().getSimpleName().contains("DocumentPreparation_Approval_AuditTrails_Test")) {
			spark.config()
					.setReportName("End To End Scenario Execution - " + "Document_Preparation_Approval_AuditTrails");
		} else if (this.getClass().getSimpleName().contains("Document_New_EndToEnd_Flow")) {
			spark.config().setReportName("End To End Scenario Execution - " + "Document_New_End_To_End_Flow");
		} else if (this.getClass().getSimpleName().contains("documentReturn_test")) {
			spark.config().setReportName("End To End Scenario Execution - " + "Document_Return_End_To_End_Flow");
		} else if (this.getClass().getSimpleName().contains("DocumentPreparation_Approval_AuditTrails_Test")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("DocPreparation_ScenarioName"));
		} else if (this.getClass().getSimpleName().contains("ImportRegistration_Approvaland_AuditTrails_Testcase")) {
			spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("Import_ScenarioName"));
		} else if (this.getClass().getSimpleName().contains("Import_Throubleshoot_Approval_AudiTrails_TestCase")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("ImportTroubleshoot_ScenarioName"));
		} else if (this.getClass().getSimpleName().contains("Import_Document_Termination_Approval_AuditTrails")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("ImportTermination_ScenarioName"));
		} else if (this.getClass().getSimpleName().contains("AssociateDocumentChangeRequestflow_Testcase")) {
			spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("ADCR_ScenarioName"));
		} else if (this.getClass().getSimpleName()
				.contains("DocumentCorrection_PreparationRequest_Preparation_Publish_AauditTrails_Print_Testcase")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("DocumentCorrection_ScenarioName"));
		} else if (this.getClass().getSimpleName().contains("ImportRegistration_Approvaland_AuditTrails_Testcase")) {
			spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("Import_ScenarioName"));

		} else if (this.getClass().getSimpleName().contains("Upload320_100MBDocumentatPrintFlow_TestCase")) {
			spark.config()
					.setReportName("End To End Execution -" + ConfigsReader.getPropValue("PrintFlow_100MBUpload"));
		} else if (this.getClass().getSimpleName()
				.contains("Upload100MB_DocPreparationRegApprvalAuditTrails_TestCase")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("upload100MB_docuemntPrep_ReInitiationFlow"));
		} else if (this.getClass().getSimpleName().contains("Doc100MBUpload_Completeaudittrails")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("100MBdoc_ComplateAuditTrails"));
		} else if (this.getClass().getSimpleName()
				.contains("DocumentPreparationRequest_Preparation_Publish_WithApproval_TestCase320V")) {
			spark.config().setReportName("End To End Execution -"
					+ ConfigsReader.getPropValue("50MBpdfdocument_100MBworddocument_sourcedocument"));
		} else if (this.getClass().getSimpleName()
				.contains("MassUpload_50mbpdf_100mb_word_sourcedocument_Revise_320V")) {
			spark.config().setReportName("End To End Execution -"
					+ ConfigsReader.getPropValue("MassUpload_50MBpdfdocument_100MBworddocument_sourcedocument"));
		} else if (this.getClass().getSimpleName()
				.contains("DocumentTransfer_Registration_Approval_AuditTrails_TestCase_320Ver")) {
			spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("Document_Transfer"));
		} else if (this.getClass().getSimpleName()
				.contains("MassUpload_100mbpdf_100mb_word_sourcedocument_Revise_320V")) {
			spark.config().setReportName("End To End Execution -"
					+ ConfigsReader.getPropValue("MassUpload_100MBpdfdocument_100MBworddocument_sourcedocument"));
		} else if (this.getClass().getSimpleName().contains("MassUpload_Document_Revision_320V")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("MassUpload_Document_revision_Flow"));
		} else if (this.getClass().getSimpleName().contains("Document_Preparation_Request_Approval_AuditTrails_320")) {
			spark.config()
					.setReportName("End To End Execution -" + ConfigsReader.getPropValue("DocumentPreparationRequest"));
		} else if (this.getClass().getSimpleName().contains(
				"Verifying310_DocumentPreparationRequestNew_PreparationPublishAlongWithAuditTrailsandPrint_TC")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("NewFlowPreparationRequestToPrint"));
		} else if (this.getClass().getSimpleName()
				.contains("Preview_100MB_Uploaded_Parent_Reference_Documents_Different_Stages_320V")) {
			spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("Parent_Reference_doc"));
		} else if (this.getClass().getSimpleName().contains("Document_Preparation_Request_Approval_AuditTrails_320")) {
			spark.config()
					.setReportName("End To End Execution -" + ConfigsReader.getPropValue("DocumentPreparationRequest"));
		} else if (this.getClass().getSimpleName().contains("Uploading_Word_Or_Pdf_Document_At_GenericTemplate_Test")) {
			spark.config().setReportName("End To End Execution -"
					+ "Upload Word/PDF Document to Generic Template and Assess Impacts in Registration, Modification, Audit Trails, and Preparation Stage");
		} else if (this.getClass().getSimpleName()
				.contains("MassUpload_50MBpdfdocument_100MBworddocument_sourcedocument_TestCase_320Ver")) {
			spark.config().setReportName("End To End Execution -"
					+ ConfigsReader.getPropValue("MassUpload_50MBpdfdocument_100MBworddocument_sourcedocument"));
		} else if (this.getClass().getSimpleName()
				.contains("DocumentTransfer_Registration_Approval_AuditTrails_TestCase_320Ver")) {
			spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("Document_Transfer"));
		} else if (this.getClass().getSimpleName()
				.contains("MassUpload_100mbpdf_100mb_word_sourcedocument_Revise_320V")) {
			spark.config().setReportName("End To End Execution -"
					+ ConfigsReader.getPropValue("MassUpload_100MBpdfdocument_100MBworddocument_sourcedocument"));
		} else if (this.getClass().getSimpleName().contains("MassUpload_Document_Revision_320V")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("MassUpload_Document_revision_Flow"));
		} else if (this.getClass().getSimpleName()
				.contains("Reimportation_Terminated_Documents_withUniqueCodes_Audit_Trails_320V")) {
			spark.config().setReportName("End To End Execution -"
					+ ConfigsReader.getPropValue("ReImportation_Terminated_Documents_withUniqueCodes_320V"));
		} else if (this.getClass().getSimpleName().contains("User_Grop_Mapping_Testcase_320V")) {
			spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("UserGroupMapping"));
		} else if (this.getClass().getSimpleName().contains("Download_50MB_Document_document_download_list_310V")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("Download_50MB_Document_document"));
		} else if (this.getClass().getSimpleName()
				.contains("Upload50MB_DocPreparationRegAndRe_initApprvalAuditTrails_TestCase310")) {
			spark.config().setReportName("End To End Execution -"
					+ ConfigsReader.getPropValue("Upload50MB_DocPreparationRegAndRe_initApprval"));
		} else if (this.getClass().getSimpleName().contains("WorkTransferalongwithauditTrails_Testcase_310V")) {
			spark.config().setReportName("End To End Execution -" + ConfigsReader.getPropValue("WorkTransfer"));
		} else if (this.getClass().getSimpleName().contains("Download_50MB_Document_document_download_list_310V")) {
			spark.config().setReportName(
					"End To End Execution -" + ConfigsReader.getPropValue("Download_50MB_Document_document"));
		}

		spark.config().setTimeStampFormat("dd-MM-yyyy hh:mm:ss");
		InetAddress address = InetAddress.getLocalHost();

		if (URL.contains(ConfigsReader.getPropValue("epiq310ApplicationURL"))) {// for 310 version
			extent.setSystemInfo("Product Name", ConfigsReader.getPropValue("ProductName"));
			extent.setSystemInfo("Product Version", ConfigsReader.getPropValue("Version_310"));
			extent.setSystemInfo("Product Code", ConfigsReader.getPropValue("ProductCode_310"));
			extent.setSystemInfo("Application URL", ConfigsReader.getPropValue("epiq310ApplicationURL"));

			extent.setSystemInfo("Automation Tester", System.getProperty("user.name"));
			extent.setSystemInfo("Operating System", System.getProperty("os.name"));
			extent.setSystemInfo("Host Name", address.getHostName());
			extent.setSystemInfo("IP Address", address.getHostAddress());

		} else if (URL.contains(ConfigsReader.getPropValue("epiq320ApplicationURL"))) {// //for 320 version
			extent.setSystemInfo("Product Name", ConfigsReader.getPropValue("ProductName"));
			extent.setSystemInfo("Product Version", ConfigsReader.getPropValue("Version_320"));
			extent.setSystemInfo("Product Code", ConfigsReader.getPropValue("ProductCode_320"));
			extent.setSystemInfo("Application URL", ConfigsReader.getPropValue("epiq320ApplicationURL"));

			extent.setSystemInfo("Automation Tester", System.getProperty("user.name"));
			extent.setSystemInfo("Operating System", System.getProperty("os.name"));
			extent.setSystemInfo("Host Name", address.getHostName());
			extent.setSystemInfo("IP Address", address.getHostAddress());
		}

		// test = extent.createTest(getClass().getSimpleName(), "Executed Test Steps");
		switch (ConfigsReader.getPropValue("browser").toLowerCase()) {

		case "chrome":
			extent.setSystemInfo("Browser", "Chrome");
			ChromeOptions co = new ChromeOptions();
			co.setAcceptInsecureCerts(true);
			co.addArguments("--remote-allow-origins=*");
//			co.addArguments("--headless", "--disable-gpu", "--window-size=1920,1080");
			HashMap<String, Object> hmap=new HashMap<String, Object>();
			hmap.put("download.default_directory", "D:\\MyDownload");
			hmap.put("download.prompt_for_download", false); 
			hmap.put("plugins.plugins disabled", new String[] { "Chrome PDF Viewer"});
			hmap.put("plugins.always_open_pdf_externally", true);
			co.setExperimentalOption("prefs", hmap);
			driver = new ChromeDriver(co);
			if (ConfigsReader.getPropValue("ScreenRecording").equalsIgnoreCase("YES")) {
				MyScreenRecorder.startRecording(this.getClass().getSimpleName());
			}
//			test.log(Status.PASS, "Chrome Browser Launched Successfully");
			break;

	

//		case "chrome":
//		    extent.setSystemInfo("Browser", "Chrome");
//		    ChromeOptions co = new ChromeOptions();
//		    co.setAcceptInsecureCerts(true);
//		    co.addArguments("--remote-allow-origins=*");
//		    
//		    // Enable headless mode (check for compatibility)
//		    co.addArguments("--headless");
//		    // Set window size if needed
//		    co.addArguments("--window-size=1920,1080");
//		    
//		    // Add experimental flags if needed
//		    co.addArguments("--enable-automation");
//		    co.addArguments("--disable-gpu");
//		    
//		    driver = new ChromeDriver(co);
//		    
//		    if (ConfigsReader.getPropValue("ScreenRecording").equalsIgnoreCase("YES")) {
//		        MyScreenRecorder.startRecording(this.getClass().getSimpleName());
//		    }
//		    
//		    break;
		case "firefox":
			extent.setSystemInfo("Browser", "FireFox");
			FirefoxOptions fo = new FirefoxOptions();
			fo.addArguments("--remote-allow-origins=*");
			fo.setAcceptInsecureCerts(true);
			driver = new FirefoxDriver(fo);
			break;

		case "edge":
			extent.setSystemInfo("Browser", "Edge");
			EdgeOptions eo = new EdgeOptions();
			eo.addArguments("--remote-allow-origins=*");
			eo.setAcceptInsecureCerts(true);
			driver = new EdgeDriver(eo);
			if (ConfigsReader.getPropValue("ScreenRecording").equalsIgnoreCase("YES")) {
//				MyScreenRecorder.startRecording(this.getClass().getSimpleName());
			}
			break;

		case "internetExplorer":
			extent.setSystemInfo("Browser", "InternetExplorer");
			driver = new InternetExplorerDriver();
			break;
		default:
			throw new RuntimeException("Browser is not supported");
		}
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get(URL);
		System.out.println("TestEngine" + driver);
//		test.log(Status.PASS, "Navigated to URL : " + ConfigsReader.getPropValue("applicationUrl"));
		PageInitializer.initializePageObjects();
	}

	public TestEngine(String url) {
		URL = url;
		PageFactory.initElements(driver, this);
	}

	public TestEngine() {

		PageFactory.initElements(driver, this);
	}

	@AfterMethod(alwaysRun = true)
	public void getResult(ITestResult result) {
		if (result.getStatus() == ITestResult.FAILURE) {
			test.log(Status.FAIL, MarkupHelper.createLabel(result.getName() + " FAILED ", ExtentColor.RED));
			test.fail(result.getThrowable());
			TakesScreenshot ts = (TakesScreenshot) driver;
			String scrBase64 = ts.getScreenshotAs(OutputType.BASE64);
			test.addScreenCaptureFromBase64String(scrBase64, result.getName());
			isTestFailed = true;
			driver.quit();
			if (isTestFailed) {
				throw new SkipException("Skipping remaining tests due to test failure");
			}
		} else if (result.getStatus() == ITestResult.SUCCESS) {
			test.log(Status.PASS, MarkupHelper.createLabel(result.getName() + " PASSED ", ExtentColor.GREEN));
		} else {
			test.log(Status.SKIP, MarkupHelper.createLabel(result.getName() + " SKIPPED ", ExtentColor.ORANGE));
			test.skip(result.getThrowable());
		}
	}

	// ================Return and Approve method==============//
	public static String getTestMethodName() {

		ITestResult result = Reporter.getCurrentTestResult();
		System.out.println(result);
		if (result != null) {
			return result.getMethod().getMethodName();
		} else {
			return "UnknownTestMethod"; // Or handle as needed when result is null
		}
	}

	@AfterTest
	public void afterTest() {

		extent.flush();
		MyScreenRecorder.stopRecording();
		driver.quit();
	}
}
