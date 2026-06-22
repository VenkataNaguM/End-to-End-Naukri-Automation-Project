package PageObjectClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class jobDescriptionPage {
	public jobDescriptionPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//a[contains(@class,'nI-gNb-header__logo')and contains(@class, 'nI-gNb-company-logo')]")
	private WebElement naukriLogo;
	
	@FindBy(xpath = "//button[contains(@class,'save')]")
	private WebElement saveButton;

	public WebElement getNaukriLogo() {
		return naukriLogo;
	}

	public WebElement getSaveButton() {
		return saveButton;
	}

}
