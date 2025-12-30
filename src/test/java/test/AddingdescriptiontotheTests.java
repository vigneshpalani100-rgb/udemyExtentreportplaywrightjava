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
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class AddingdescriptiontotheTests {

	public static void main(String[] args) throws IOException {
	ExtentReports extent = new ExtentReports();
	
	File file=new File(System.getProperty("user.dir")+"\\ExtentReports\\ereport.html");
	ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
	extent.attachReporter(sparkReporter);

		
	ExtentTest eTest1 = extent.createTest("TestOne","This text is describing testone");
	
	eTest1.log(Status.INFO, "Test one execution started");
	
	extent.flush();
	
	Desktop.getDesktop().browse(file.toURI());
}
}
