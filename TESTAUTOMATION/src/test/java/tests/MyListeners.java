package tests;

import java.awt.Desktop;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import extentreports.ExtentReportGenerator;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class MyListeners implements ITestListener {

	ExtentReports report = ExtentReportGenerator.getExtentReport();
	ExtentTest eTest;
	String responsedetails;
	ArrayList<String> list;
	HashMap<Object , Object> map;
	 String testname = null;
	


	@Override
	public void onTestStart(ITestResult result) {

		 testname = result.getName();
		eTest = report.createTest(testname);
		eTest.log(Status.INFO, MarkupHelper.createLabel(testname + "Has been started its execution", ExtentColor.GREEN));
		

		
	}

	@Override
	public void onTestSuccess(ITestResult result) {
		
		RestFulwebServiceTestAutomation testclass = new RestFulwebServiceTestAutomation();
	
	   list = new ArrayList<String>();
		Response r1 = null;
		try {
			r1 = testclass.getResponseData1();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
	   Response r2 = null;
		try {
			r2 = testclass.getResponseData2();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		Response r3 = null;
		try {
			r3 = testclass.getResponseData3();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		Response r4 = null;
		try {
			r4 = testclass.getResponseData4();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		Response r5 = null;
		try {
			r5 = testclass.saveOffer();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		Response r6 = null;
		try {
			r6 = testclass.passingRequestUsingJsonFile();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		Response r7 = null;
		try {
			r7 = testclass.flatOfferFilter();
		} catch (IOException e) {
			
			e.printStackTrace();
		}
		
		Response r8 = null;
		r8 = testclass.flatOfferFilterDetails();

		
		Response r9 = null;
		try {
			r9 = testclass.categoryFetchDetails();
		} catch (IOException e) {
			
			e.printStackTrace();
		}

		 map = new HashMap<Object, Object>();
	     testname = result.getName();
		 if(testname.equals("test1")) {
			
			 map.put("The Success Status code is ", r1.getStatusCode());
			 Headers headers = r1.getHeaders();
			 for (Header header : headers) {
		            map.put("The key is : " + header.getName(),"The value is : " + header.getValue());
		        }
			
			 map.put("The Response Body is : " , r1.asPrettyString());
			 map.put("The Response Type is :"  , r1.getContentType());
			 eTest.log(Status.PASS,MarkupHelper.createOrderedList(map) );
			 
		 }
	
		 else if (testname.equals("test2")){
			 map.put("The Response Body is : " , r2.asPrettyString());
			 eTest.log(Status.PASS,MarkupHelper.createOrderedList(map) );
	
		
		 }
		 else if (testname.equals("test3")){
				map.put("The Response Body is : " , r3.asPrettyString());
				eTest.log(Status.PASS,MarkupHelper.createUnorderedList(map) );
				 }
		 else if (testname.equals("test4")){
				map.put("The Response Body is : " , r4.asPrettyString());
			
				eTest.log(Status.PASS,MarkupHelper.createUnorderedList(map) );
				 }
				 
		 else if (testname.equals("saveOff")){
				map.put("The Response Body is : " , r5.asPrettyString());
			
				eTest.log(Status.PASS,MarkupHelper.createUnorderedList(map) );
				 }
		 
		 else if (testname.equals("saveOff")){
				map.put("The Response Body is : " , r5.asPrettyString());
			
				eTest.log(Status.PASS,MarkupHelper.createUnorderedList(map) );
				 }
		 
		 else if (testname.equals("updateOffer")){
				map.put("The Response Body is : " , r6.asPrettyString());
			
				eTest.log(Status.PASS,MarkupHelper.createUnorderedList(map) );
				 }
		 
		 else if (testname.equals("updateOffer")){
				map.put("The Response Body is : " , r6.asPrettyString());
			
				eTest.log(Status.PASS,MarkupHelper.createUnorderedList(map) );
				 }
		 else if (testname.equals("updateOffer")){
				map.put("The Response Body is : " , r6.asPrettyString());
			
				eTest.log(Status.PASS,MarkupHelper.createUnorderedList(map) );
				 }
	
	 else if (testname.equals("flatOfferFilterDetailsLoad")){
			map.put("The Response Body is : " , r7.asPrettyString());
		
			eTest.log(Status.PASS,MarkupHelper.createUnorderedList(map) );
			 }
		 
	 else if (testname.equals("flatOfferFilterDetailsFetch")){
			map.put("The Response Body is : " , r8.asPrettyString());
		
			eTest.log(Status.PASS,MarkupHelper.createUnorderedList(map) );
	 }	 
	 else if (testname.equals("fetchCategoryListValues")){
			map.put("The Response Body is : " , r9.asPrettyString());
		
			eTest.log(Status.PASS,MarkupHelper.createUnorderedList(map) );
	 }	 
		
		 else {
			 eTest.log(Status.INFO , "No Tests Matches");
			 
		 }
		
		eTest.assignAuthor("AKILAN");
		eTest.assignCategory("SMOKE TESTING"); 
		
		
			
	} 

	@Override
	public void onTestFailure(ITestResult result) {
		Throwable t = result.getThrowable();

		String logdetails = t.getMessage();
		System.out.println(logdetails);
	
		//eTest.log(Status.FAIL, testname + "had been Failed and an Error is " +  t);
		eTest.log(Status.FAIL,  t);

	}

	@Override
	public void onTestSkipped(ITestResult result) {

		 testname = result.getName();
		eTest.log(Status.SKIP, testname + " Executed of the Test Has been Skipped");
	}

	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {

	}

	@Override
	public void onTestFailedWithTimeout(ITestResult result) {

	}

	@Override
	public void onStart(ITestContext context) {

	}

	@Override
	public void onFinish(ITestContext context) {

		report.flush();
		try {
			Desktop.getDesktop().browse(ExtentReportGenerator.getReportsFilePath().toURI());
		} catch (IOException e) {

			e.printStackTrace();
		}

	}

}
