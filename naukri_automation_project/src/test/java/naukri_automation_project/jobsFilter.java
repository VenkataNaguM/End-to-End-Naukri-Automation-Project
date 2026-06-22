package naukri_automation_project;

import org.testng.Assert;
import org.testng.annotations.Test;
import PageObjectClasses.homePage;
import PageObjectClasses.jobDescriptionPage;
import PageObjectClasses.jobResultPage;
import generic_utility.BaseTest;
import generic_utility.File_Utility;
import generic_utility.WebDriver_Utility;

public class jobsFilter extends BaseTest{
	homePage hp =new homePage(driver);
	jobResultPage jp = new jobResultPage(driver);
	jobDescriptionPage jdp = new jobDescriptionPage(driver);
	@Test
	public void filterJobs() throws InterruptedException {
		 
		Thread.sleep(1000);
		hp.jobDetails(File_Utility.getExcelData("JobSearch", 1, 0), File_Utility.getExcelData("JobSearch", 1, 1), File_Utility.getExcelData("JobSearch", 1, 2));
		hp.getSearchButton().click();
		Thread.sleep(1000);
		Assert.assertEquals(driver.getCurrentUrl().contains("job"),true);
		jp.getWorkFromOfficeCheckbox().click();
		Thread.sleep(1000);
		jp.getLocationCheckbox().click();
		Thread.sleep(1000);
		jp.getJobCard().click();
		WebDriver_Utility.switchToWindow(driver);	
		Assert.assertEquals(driver.getCurrentUrl().contains("job-listings"),true);
		Assert.assertEquals(jdp.getNaukriLogo().isDisplayed(), true);
		jdp.getSaveButton().click();
		Assert.assertEquals(jdp.getSaveButton().getText().equalsIgnoreCase("Saved"), true);
		
		
		
	}
	
}
