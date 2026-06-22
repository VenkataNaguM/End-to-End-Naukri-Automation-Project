package PageObjectClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class homePage {
	
	public homePage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//a[contains(@class,'nI-gNb-header__logo')and contains(@class, 'nI-gNb-company-logo')]")
	private WebElement naukriLogo;
	
	@FindBy(xpath = "//span[@class ='nI-gNb-sb__placeholder']")
	private WebElement jobSearchButton;
	
	@FindBy(xpath = "//div[@class='dropdownMainContainer']")
	private WebElement dropDownArrow;
	
	@FindBy(xpath = "//input[@title ='Internship']")
	private WebElement internshipDropdown;
	
	@FindBy(xpath = "//Input[@title ='Job']")
	private WebElement jobDropdown;
	
	@FindBy(id ="jobType")
	private  WebElement jobTypeInput;
	
	@FindBy(xpath = "//input[@placeholder='Enter location']")
	private WebElement location;
	
	@FindBy(xpath = "//span[contains(@class , 'ni-gnb-icn-search')]")
	private WebElement searchButton;

	public WebElement getJobSearchButton() {
		return jobSearchButton;
	}

	public WebElement getNaukriLogo() {
		return naukriLogo;
	}

	public WebElement getDropDownArrow() {
		return dropDownArrow;
	}

	public WebElement getInternshipDropdown() {
		return internshipDropdown;
	}

	public WebElement getJobDropdown() {
		return jobDropdown;
	}

	public WebElement getJobTypeInput() {
		return jobTypeInput;
	}

	public WebElement getLocation() {
		return location;
	}

	public WebElement getSearchButton() {
		return searchButton;
	}
	
	public void jobDetails(String jobType,String job,String area) {
		jobSearchButton.click();
		dropDownArrow.click();
		if (jobType.equalsIgnoreCase("internship")) {
			internshipDropdown.click();
		}
		else {
			jobDropdown.click();
		}
		jobTypeInput.sendKeys(job);
		location.sendKeys(area);
		searchButton.click();
	}
	
	

}
