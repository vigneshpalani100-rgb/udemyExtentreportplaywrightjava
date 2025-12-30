package test;

import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.HashSet;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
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

public class AttachingscreenshotsextentreportsatTestLevel2 {

	static WebDriver driver;
	public static void main(String[] args) throws IOException {
	ExtentReports extent = new ExtentReports();
	
	File file=new File(System.getProperty("user.dir")+"\\ExtentReports\\ereport.html");
	ExtentSparkReporter sparkReporter = new ExtentSparkReporter(file);
	extent.attachReporter(sparkReporter);

	WebDriverManager.chromedriver().setup();
	driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://tutorialsninja.com/demo/");
	
	String destinationscreenshotFilepath1 = takescreenshot("Tutorialsninja Homepage");
	
	ExtentTest eTest1 = extent.createTest("TestOne");
	eTest1.log(Status.INFO, "Testone execution started");
	eTest1.addScreenCaptureFromPath(destinationscreenshotFilepath1,"tutorialsninja home");
	driver.findElement(By.name("search")).sendKeys("HP");
	
	eTest1.log(Status.INFO, "HP is entered in field box");
	String destinationscreenshotFilepath2 = takescreenshot("HP Search");
	eTest1.addScreenCaptureFromPath(destinationscreenshotFilepath2);

	eTest1.log(Status.INFO, "Testone execution completed");

	
	extent.flush();
	
	Desktop.getDesktop().browse(file.toURI());
	driver.quit();
}
	
	public static String takescreenshot(String fileName) throws IOException {
		
		String base64screenshot = ((TakesScreenshot)driver).getScreenshotAs(OutputType.BASE64);
		String destinationscreenshotFilepath=System.getProperty("user.dir")+"\\Screenshot\\"+fileName+".png";
		File destinationscreenshotFile=new File("destinationscreenshotFilepath");
		FileOutputStream fos=new FileOutputStream(destinationscreenshotFile);
		fos.write(Base64.getDecoder().decode(base64screenshot));
		
		return destinationscreenshotFilepath;
	}
}
