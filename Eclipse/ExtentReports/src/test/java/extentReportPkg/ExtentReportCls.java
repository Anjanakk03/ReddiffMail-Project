package extentReportPkg;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

public class ExtentReportCls 
{
  WebDriver driver;
  ExtentSparkReporter reporter;
  ExtentTest test;
  ExtentReports extent;
  String BaseUrl=" https://www.facebook.com/";
 
  @BeforeTest
  public void extentreport()
  {
	  reporter=new ExtentSparkReporter("./Reports/myTestReport.html");
	  reporter.config().setDocumentTitle("Automation report");
	  reporter.config().setReportName("Functional Test");
	  reporter.config().setTheme(Theme.DARK);
	  extent=new ExtentReports();
	  extent.attachReporter(reporter);
	  extent.setSystemInfo("Host name", "local host");
	  extent.setSystemInfo("os", "windows 11");
	  extent.setSystemInfo("Tester name", "Abcd");
	  extent.setSystemInfo("browser name", "chrome");
	  driver=new ChromeDriver();
  }
  @BeforeMethod
  public void methodUrl()
  {
	  driver.get(BaseUrl);
  }
  @Test
  public void titleverify()
  {
	 test=extent.createTest("Title verify");
	 String exp="Facebook – log in or sign up";
	 String act=driver.getTitle();
	 System.out.println(act);
	 Assert.assertEquals( act,exp);
  }
  @Test
  public void lgVErify()
  {
	  test=extent.createTest("logo verify");
	boolean lg =driver.findElement(By.xpath("//*[@id=\"content\"]/div/div/div/div[1]/div/img")).isDisplayed();
	  Assert.assertTrue(lg);
  }
  @AfterTest
  public void Mustmethod()
  {
	  extent.flush();
	  driver.close();
  }
  @AfterMethod
  public void browserclose(ITestResult result) throws IOException
  {
	  if(result.getStatus()==ITestResult.FAILURE)
	  {
		  test.log(Status.FAIL, "test failed is" +result.getName());
		  test.log(Status.FAIL, "test failed is" +result.getThrowable());
	  }
	  else if(result.getStatus()==ITestResult.SKIP)
	  {
		  test.log(Status.SKIP, "test failed is" +result.getName());
	  }
	  else if(result.getStatus()==ITestResult.SUCCESS)
	  {
		  test.log(Status.PASS, "test passed is" +result.getName());
	  }
	  
  }
}
