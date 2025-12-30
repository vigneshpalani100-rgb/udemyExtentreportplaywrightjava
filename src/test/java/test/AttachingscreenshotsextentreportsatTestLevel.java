package test;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AttachingscreenshotsextentreportsatTestLevel {

	public static void main(String[] args) throws IOException {
	ExtentReports extent = new ExtentReports();
	
	File file=new File(System.getProperty("user.dir")+"\\ExtentReports\\ereport.html");
	ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
	extent.attachReporter(sparkReporter);

	WebDriverManager.chromedriver().setup();
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://tutorialsninja.com/demo/");
	
	File sourcescreenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
	String destinationscreenpath=System.getProperty("user.dir")+"\\Screenshots\\Tutorialsninja.png";
	FileUtils.copyFile(sourcescreenshot, new File(destinationscreenpath));
	
	ExtentTest eTest1 = extent.createTest("TestOne");
	eTest1.log(Status.INFO, "Testone execution started");
	eTest1.log(Status.INFO, "Testone execution is inprogress");
	eTest1.addScreenCaptureFromPath(destinationscreenpath,"Tutorialsninja Homepage");
	eTest1.log(Status.INFO, "Testone execution completed");

	
	extent.flush();
	
	Desktop.getDesktop().browse(file.toURI());
	driver.quit();
}
}
