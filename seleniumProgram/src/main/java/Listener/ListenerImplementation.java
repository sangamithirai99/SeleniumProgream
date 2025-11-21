package Listener;

import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import config.BaseClass;

public class ListenerImplementation implements ITestListener, ISuiteListener {
	public ExtentReports report;
	public ExtentTest test;

	// to override--rightCLick--source--override/implementMethods--select methods

	@Override
	public void onStart(ITestContext context) {
		Date d = new Date();
		String newDate = d.toString().replace(" ", "_").replace(":", "_");
		ExtentSparkReporter spark = new ExtentSparkReporter("./AdvanceReport/report" + newDate + ".html");
		spark.config().setDocumentTitle("ninzaCRMreports");
		spark.config().setReportName("CRM Report");
		spark.config().setTheme(Theme.DARK);

		report = new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "window11");
		report.setSystemInfo("Browser", "chrome");

	}

	@Override
	public void onFinish(ITestContext context) {
		report.flush();
	}

	@Override
	public void onTestStart(ITestResult result) {
		test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO, "===" + result.getMethod().getMethodName() + "Execution started");
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.PASS, "===" + result.getMethod().getMethodName() + "Execution successfully done");
	
	}

	@Override
	public void onTestFailure(ITestResult result) {
		String testname = result.getMethod().getMethodName();
		Date d = new Date();
		String newDate = d.toString().replace(" ", "_").replace(":", "_");
		System.out.println(newDate);
		TakesScreenshot ts = (TakesScreenshot) BaseClass.sdriver;
		String temp = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(temp, testname + newDate);
		test.log(Status.FAIL, "===" + result.getMethod().getMethodName() + "Execution failed");

	}


	@Override
	public void onTestSkipped(ITestResult result) {
		test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.SKIP, "===" + result.getMethod().getMethodName() + "Execution skipped");
	
	}

}
