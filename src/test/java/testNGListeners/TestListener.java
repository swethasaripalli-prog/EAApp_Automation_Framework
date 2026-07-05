package testNGListeners;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.eaapp.base.BaseTest;
import com.eaapp.utilities.ExtentManager;
import com.eaapp.utilities.ScreenshotUtil;
import org.testng.ITestContext;
import org.testng.ITestResult;
public class TestListener {
	private static ExtentReports extent = ExtentManager.getInstance();
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

    public void onTestStart(ITestResult result) {
        ExtentTest extentTest = extent.createTest(result.getMethod().getMethodName());
        test.set(extentTest);
    }

    public void onTestSuccess(ITestResult result) {
        test.get().log(Status.PASS, "Test passed");
    }

    public void onTestFailure(ITestResult result) {
        test.get().log(Status.FAIL, "Test failed: " + result.getThrowable());

        Object currentClass = result.getInstance();
        try {   
        	BaseTest base = (BaseTest) currentClass;
        ScreenshotUtil.capture(base.driver, result.getMethod().getMethodName());
    } catch (Exception e) {
        e.printStackTrace();
    }
}

public void onTestSkipped(ITestResult result) {
    test.get().log(Status.SKIP, "Test skipped");
}

public void onFinish(ITestContext context) {
    extent.flush();
}

}
