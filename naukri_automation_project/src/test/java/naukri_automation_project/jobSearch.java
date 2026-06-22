package naukri_automation_project;


import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import PageObjectClasses.homePage;
import generic_utility.BaseTest;
import generic_utility.File_Utility;

public class jobSearch  extends BaseTest{
	
	homePage hp = new homePage(driver);
	SoftAssert sa = new SoftAssert();
	@Test
	public void validDetails() throws InterruptedException {
		
		Thread.sleep(1000);
		sa.assertEquals(hp.getNaukriLogo().isDisplayed(), true);
		hp.jobDetails(File_Utility.getExcelData("JobSearch", 1, 0), File_Utility.getExcelData("JobSearch", 1, 1), File_Utility.getExcelData("JobSearch", 1, 2));
		Assert.assertEquals(false, null);
		
		
		
	}

}
