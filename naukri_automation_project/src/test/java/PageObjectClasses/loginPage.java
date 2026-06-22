package PageObjectClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPage {
	
	public loginPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath ="//a[contains(@class,'nI-gNb-header__logo')and contains(@class, 'nI-gNb-company-logo')]")
	private WebElement naukriLogo;
	
	@FindBy(xpath = "//input[contains(@placeholder ,'Email')]")
	private WebElement emailTextFeild;
	
	@FindBy(xpath = "//input[contains(@placeholder ,'password')]")
	private WebElement passwordTextFeild;
	
	@FindBy(xpath = "//button[@type='submit']")
	private WebElement loginButton;

	public WebElement getNaukriLogo() {
		return naukriLogo;
	}

	public WebElement getEmailTextFeild() {
		return emailTextFeild;
	}

	public WebElement getPasswordTextFeild() {
		return passwordTextFeild;
	}

	public WebElement getLoginButton() {
		return loginButton;
	}
	
	

}
