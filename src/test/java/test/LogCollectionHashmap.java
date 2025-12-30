package test;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class LogCollectionHashmap {

	public static void main(String[] args) throws IOException {
	ExtentReports extent = new ExtentReports();
	
	File file=new File(System.getProperty("user.dir")+"\\ExtentReports\\ereport.html");
	ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
	extent.attachReporter(sparkReporter);
	
	
//	------------------------------------
	
	HashMap<String,Object> hmap1=new HashMap<String,Object>();
	
	hmap1.put("First name", "Arun");
	hmap1.put("Last name", "vinay");
	hmap1.put("Experience", "11");
	hmap1.put("Location", "Chennai");
	ExtentTest eTest2 = extent.createTest("Testtwo");
	eTest2.log(Status.INFO, MarkupHelper.createUnorderedList(hmap1));
	
//	-------------------------------------------
	
		
	ExtentTest eTest1 = extent.createTest("TestOne");
	eTest1.log(Status.INFO, MarkupHelper.createOrderedList(hmap1));
	extent.flush();
	
	Desktop.getDesktop().browse(file.toURI());
}
}
