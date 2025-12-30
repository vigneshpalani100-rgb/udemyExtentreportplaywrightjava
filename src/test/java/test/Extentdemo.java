package test;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Extentdemo {

	public static void main(String[] args) throws IOException {
	ExtentReports extent = new ExtentReports();
	
	File file=new File(System.getProperty("user.dir")+"\\ExtentReports\\ereport.html");
	ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
	extent.attachReporter(sparkReporter);
	
	ExtentTest eTest1=extent.createTest("Test one");
//	eTest1.pass("Test one got passed");
	eTest1.log(Status.PASS, "Test one got passed");
	eTest1.log(Status.INFO, "Chrome browser launched");
	eTest1.log(Status.INFO, "Chrome browser got maximized");
	eTest1.log(Status.INFO, "valid product got searched");
	eTest1.log(Status.INFO, "browser is closed");
	eTest1.log(Status.WARNING, "Alignment of the button can be better");
	
	ExtentTest eTest2=extent.createTest("Test two");
//	eTest2.fail("Test two got failed");
	eTest2.log(Status.FAIL, "Test two got failed");
	
	ExtentTest eTest3=extent.createTest("Test three");
//	eTest3.skip("Test three got skipped");
	eTest3.log(Status.SKIP, "Test three got skipped");

	extent.flush();
	
	Desktop.getDesktop().browse(file.toURI());
}
}
