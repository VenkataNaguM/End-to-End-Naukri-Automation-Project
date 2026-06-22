package PageObjectClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class welcomePage {
		public welcomePage(WebDriver driver)
		{
			PageFactory.initElements(driver, this);
		}
		
		@FindBy(xpath = "//a[@title='Jobseeker Register']")
		private WebElement registerButton;
		
		@FindBy(xpath = "//a[@title='Jobseeker Login']")
		private WebElement loginButton;
		
		@FindBy(xpath ="//a[contains(@class,'nI-gNb-header__logo')and contains(@class, 'nI-gNb-company-logo')]")
		private WebElement naukriLogo;
		
		public WebElement getRegisterButton() {
			return registerButton;
		}
		public WebElement getLoginButton() {
			return loginButton;
		}
		public WebElement getNaukriLogo() {
			return naukriLogo;
		}
}
