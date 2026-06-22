package naukri_automation_project;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import generic_utility.BaseTest;
import generic_utility.File_Utility;
@Listeners(generic_utility.listenersImplementation.class)
public class loginTest  {
	@Test
	public void login() throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get(File_Utility.getPropertyData("url"));
		Assert.assertEquals(driver.getCurrentUrl().contains("naukri"), true);
		driver.findElement(By.linkText("Login")).click();
		driver.findElement(By.xpath("//input[@placeholder ='Enter your active Email ID / Username']")).sendKeys(File_Utility.getPropertyData("email"));
		driver.findElement(By.xpath("//input[@type='password']")).sendKeys(File_Utility.getPropertyData("password"));
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(2000);
		Assert.assertEquals(driver.getCurrentUrl().contains("homepage"), true);
	}

}
