package resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtenetManager {
	
	private static ExtentReports extent;

    public static ExtentReports getInstance() {
        if (extent == null) {
            // Define where to save the report
            ExtentSparkReporter spark = new ExtentSparkReporter("target/ExtentReport.html");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            
            // Add system info (Great for Consulting reports!)
            extent.setSystemInfo("Environment", "Staging");
            extent.setSystemInfo("Tester", "API QA Consultant");
        }
        return extent;
    }
	
	

}
