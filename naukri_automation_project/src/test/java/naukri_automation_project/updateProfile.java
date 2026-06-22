package naukri_automation_project;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Test;
import generic_utility.BaseTest;


public class updateProfile extends BaseTest {
	@Test
	public void updateTest() throws InterruptedException {

		Thread.sleep(1000);
		driver.findElement(By.xpath("//div[@class='nI-gNb-drawer']")).click();
		WebElement update = driver.findElement(By.linkText("View & Update Profile"));
		Assert.assertEquals(update.isDisplayed(), true);
		update.click();
		Assert.assertEquals(driver.getCurrentUrl().contains("profile"), true);
		Thread.sleep(1000);
		JavascriptExecutor js = (JavascriptExecutor)driver;
		WebElement ITSkills = driver.findElement(By.xpath("//span[text()='IT skills']/ancestor::li/a"));
		js.executeScript("arguments[0].scrollIntoView(true)", ITSkills);
		ITSkills.click();
		driver.findElement(By.id("itSkillSugg")).sendKeys("SQL");
		driver.findElement(By.id("saveITSkills")).click();
	
	}
}
