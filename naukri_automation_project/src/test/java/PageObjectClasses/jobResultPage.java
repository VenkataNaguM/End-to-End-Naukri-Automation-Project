package PageObjectClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class jobResultPage {
	
	public jobResultPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath ="//a[contains(@class,'nI-gNb-header__logo')and contains(@class, 'nI-gNb-company-logo')]")
	private WebElement naukriLogo;
	
	@FindBy(xpath = "//div[@class ='srp-jobtuple-wrapper']")
	private WebElement jobCard;
	
	@FindBy(xpath = "//div[@data-filter-id='wfhType']/descendant::label[contains(@for,'Work from office')]")
	private WebElement workFromOfficeCheckbox;
	
	@FindBy(xpath = "//div[@data-filter-id=\"citiesGid\"]/descendant::label[contains(@for,'Chennai')]")
	private WebElement locationCheckbox;

	public WebElement getNaukriLogo() {
		return naukriLogo;
	}

	public WebElement getJobCard() {
		return jobCard;
	}

	public WebElement getWorkFromOfficeCheckbox() {
		return workFromOfficeCheckbox;
	}

	public WebElement getLocationCheckbox() {
		return locationCheckbox;
	}
	

}
