package genericUtility;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ListenerUtility implements ITestListener,ISuiteListener{

	public static ExtentReports report;
	public static ExtentTest test;
    JavaUtility jUtil = new JavaUtility();

    @Override
    public void onTestStart(ITestResult result) {
    	System.out.println("========"+result.getName()+"=======");
		test = report.createTest(result.getMethod().getMethodName());
		test.log(Status.INFO,result.getName()+"=====STARTED=====");
    }
    
    @Override
    public void onTestFailure(ITestResult result) {
        TakesScreenshot ts = (TakesScreenshot) BaseClass.driver;
        String file = ts.getScreenshotAs(OutputType.BASE64);
        test.addScreenCaptureFromBase64String(file, result.getMethod().getMethodName() + "_" + jUtil.systemDateTime());
        test.log(Status.FAIL, result.getName()+"=====FAILED=====");
    }
    @Override
    public void onStart(ISuite suite) {
    	System.out.println("===Report configuration===");
    	String time = jUtil.systemDateTime();
    	ExtentSparkReporter spark = new ExtentSparkReporter("./HTMLReports/lacrm_" + time + ".html");
        spark.config().setDocumentTitle("LACRM Test Result");
        spark.config().setReportName("LACRM Report");
        spark.config().setTheme(Theme.DARK);

        report = new ExtentReports();
        report.attachReporter(spark);
        report.setSystemInfo("OS", "Windows-140");
        report.setSystemInfo("Browser", "Chrome");
    }
    
    @Override
    public void onTestSuccess(ITestResult result) {
        test.log(Status.PASS, result.getMethod().getMethodName() + " == Passed ==");
    }

    @Override
    public void onFinish(ISuite suite) {
        
            report.flush();
       
    }

	
	
}
