package generic_utility;

import java.lang.reflect.Method;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Listeners;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

@Listeners(generic_utility.listenersImplementation.class)

public class BaseTest {
	public WebDriver driver;
	public static WebDriver sDriver;
	public static ExtentReports reports;
	public static ExtentTest test;
	
	
	@BeforeSuite
	public void startReport() {
		ExtentSparkReporter spark = new ExtentSparkReporter("./src/test/resources/reports/"+Java_Utility.getName()+".html");
		reports = new ExtentReports();
		reports.attachReporter(spark);
	}
	@BeforeClass
	public void openBrowser() {
		driver = new ChromeDriver();
		sDriver=driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(File_Utility.getPropertyData("url"));
	}
	
	@BeforeMethod
	public void loginToApplication(Method method) {
		test = reports.createTest(method.getName());
		driver.findElement(By.linkText("Login")).click();
		driver.findElement(By.xpath("//input[@placeholder ='Enter your active Email ID / Username']")).sendKeys(File_Utility.getPropertyData("email"));
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(File_Utility.getPropertyData("password"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		test.log(Status.INFO, "User Logged in successfully");

	}
	
	@AfterMethod
	public void logOutFromApplication() {
		driver.findElement(By.xpath("//div[@class='nI-gNb-drawer']")).click();
		driver.findElement(By.xpath("//a[@title='Logout']")).click();
		test.log(Status.INFO, "User Logged out successfully");

	}
	
	@AfterSuite
	public void closeBrowser() {
		reports.flush();
		driver.quit();
		test.log(Status.INFO, "Browser closed successfully");

	}

}
