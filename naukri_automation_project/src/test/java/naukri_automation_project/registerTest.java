package naukri_automation_project;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import PageObjectClasses.registerPage;
import PageObjectClasses.welcomePage;
import generic_utility.BaseTest;
import generic_utility.File_Utility;
import generic_utility.WebDriver_Utility;

public class registerTest extends BaseTest {
	@Test
	public void registerTestcase() throws Throwable {

		SoftAssert soft = new SoftAssert();
		driver.get(File_Utility.getPropertyData("url"));
		Assert.assertEquals(driver.getTitle().contains("Register"), true);
		 welcomePage wp=new welcomePage(driver);
		 soft.assertEquals(wp.getNaukriLogo().isDisplayed(), true,"Naukri Logo is Not Displayed");
		for(int i =1;i<=3;i++) {
			Assert.assertEquals(wp.getRegisterButton().isDisplayed(), true,"Register Button is Displayed");
			wp.getRegisterButton().click();
			Assert.assertEquals(false, null);
			try {
				Thread.sleep(2000);
			} catch (InterruptedException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			registerPage rp =new registerPage(driver);
			rp.getFullName().sendKeys(File_Utility.getExcelData("RegisterData", i, 0));
			rp.getEmail().sendKeys(File_Utility.getExcelData("RegisterData", i, 1));
			rp.getPassword().sendKeys(File_Utility.getExcelData("RegisterData", i, 2));
			rp.getMobile().sendKeys(File_Utility.getExcelData("RegisterData", i, 3));
			if (File_Utility.getExcelData("RegisterData", i, 4).equalsIgnoreCase("Experienced")) {
				rp.getExperience().click();
				rp.getResumeUpload().click();
				WebDriver_Utility.uploadFile(driver, File_Utility.getExcelData("RegisterData", i, 6));
			}
			else {
				rp.getFresher().click();
				try {
					Thread.sleep(2000);
				} catch (InterruptedException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

			}
			rp.getCheckbox().click();
			rp.getRegisterNowButton().click();
			Thread.sleep(2000);
		}
		
	}

}
