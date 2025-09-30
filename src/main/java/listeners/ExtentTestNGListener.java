package listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.testng.*;
import utils.ScreenshotUtils;

import java.io.File;
import java.util.concurrent.ConcurrentHashMap;

public class ExtentTestNGListener implements ITestListener, ISuiteListener {

    private static ExtentReports extent;
    private static final ConcurrentHashMap<Long, ExtentTest> tests = new ConcurrentHashMap<>();

    @Override
    public void onStart(ISuite suite) {
        String reportDir = System.getProperty("extent.report.dir", "reports");
        new File(reportDir).mkdirs();
        ExtentSparkReporter spark = new ExtentSparkReporter(reportDir + "/ExtentReport.html");
        spark.config().setReportName("Adactin Hybrid Automation");
        extent = new ExtentReports();
        extent.attachReporter(spark);
        extent.setSystemInfo("Suite", suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {
        if (extent != null) extent.flush();
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentTest test = extent.createTest(result.getMethod().getMethodName())
                .assignCategory(result.getMethod().getRealClass().getSimpleName());
        tests.put(Thread.currentThread().getId(), test);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        tests.get(Thread.currentThread().getId()).pass("Passed");
    }

    @Override
    public void onTestFailure(ITestResult result) {
        ExtentTest t = tests.get(Thread.currentThread().getId());
        t.fail(result.getThrowable());
        String path = ScreenshotUtils.takeScreenshot(result.getMethod().getMethodName());
        if (path != null) { try { t.addScreenCaptureFromPath(path); } catch (Exception ignored) {} }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentTest t = tests.get(Thread.currentThread().getId());
        t.skip("Skipped");
        String path = ScreenshotUtils.takeScreenshot(result.getMethod().getMethodName());
        if (path != null) { try { t.addScreenCaptureFromPath(path); } catch (Exception ignored) {} }
    }
}
