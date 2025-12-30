package extentreports;

import java.io.File;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReportGenerator {
     static File extentReportFile;
	
	public static ExtentReports getExtentReport() {
		
		
		ExtentReports extentReport = new ExtentReports();
		String extentReportFilePath = System.getProperty("user.dir")+"\\ExtentReport\\ExtentHTMLReport.html";
	 extentReportFile = new File(extentReportFilePath);
		ExtentSparkReporter sparkReporter = new ExtentSparkReporter(extentReportFile);
		extentReport.attachReporter(sparkReporter);
		
		return extentReport;
		
	}

	public static File getReportsFilePath() {
		// TODO Auto-generated method stub
		return extentReportFile;
	}

}


