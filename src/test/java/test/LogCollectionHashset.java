package test;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class LogCollectionHashset {

	public static void main(String[] args) throws IOException {
	ExtentReports extent = new ExtentReports();
	
	File file=new File(System.getProperty("user.dir")+"\\ExtentReports\\ereport.html");
	ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
	extent.attachReporter(sparkReporter);
	
	
//	------------------------------------
	
HashSet<String> alist1=new HashSet<String>();
	
	alist1.add("Sunday");
	alist1.add("Monday");
	alist1.add("Tuesday");
	alist1.add("Wednesday");
	alist1.add("Thursday");
	alist1.add("Friday");
	alist1.add("Saturday");
	
	ExtentTest eTest2 = extent.createTest("Testtwo");
	eTest2.log(Status.INFO, MarkupHelper.createUnorderedList(alist1));
	
//	-------------------------------------------
	
	HashSet<String> alist2=new HashSet<String>();
	
	alist2.add("Red");
	alist2.add("Black");
	alist2.add("Green");
	alist2.add("White");
	alist2.add("Yellow");
	alist2.add("Purple");
	alist2.add("Orange");
	
	ExtentTest eTest1 = extent.createTest("TestOne");
	eTest1.log(Status.INFO, MarkupHelper.createOrderedList(alist2));
	extent.flush();
	
	Desktop.getDesktop().browse(file.toURI());
}
}
