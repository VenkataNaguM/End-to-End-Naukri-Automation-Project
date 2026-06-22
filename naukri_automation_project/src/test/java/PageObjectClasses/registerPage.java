package PageObjectClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class registerPage {
	
	public registerPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(id="name")
	private WebElement fullName;
	
	@FindBy(id="email")
	private WebElement email;
	
	@FindBy(id="password")
	private WebElement password;
	
	@FindBy(id="mobile")
	private WebElement mobile;
	
	@FindBy(xpath = "//div[@data-val='exp']")
	private WebElement experience;
	
	@FindBy(xpath ="//div[@data-val='fresher']")
	private WebElement fresher;
	
	@FindBy(xpath = "//button[contains(@class ,'uploadResume')]")
	private WebElement resumeUpload;
	
	@FindBy(xpath = "//i[contains(@class,'ico resman-icon resman-icon-check-box')]")
	private WebElement checkbox;
	
	@FindBy(xpath = "//button[text()='Register now']")
	private WebElement registerNowButton;
	
	public WebElement getFullName() {
		return fullName;
	}

	public WebElement getEmail() {
		return email;
	}

	public WebElement getPassword() {
		return password;
	}

	public WebElement getMobile() {
		return mobile;
	}

	public WebElement getExperience() {
		return experience;
	}

	public WebElement getFresher() {
		return fresher;
	}

	public WebElement getResumeUpload() {
		return resumeUpload;
	}

	public WebElement getCheckbox() {
		return checkbox;
	}

	public WebElement getRegisterNowButton() {
		return registerNowButton;
	}

}
