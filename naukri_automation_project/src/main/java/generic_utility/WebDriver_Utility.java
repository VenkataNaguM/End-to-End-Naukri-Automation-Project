package generic_utility;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriver_Utility {
	
	public static void takesScreenshotAs(WebDriver driver,String application) {
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src= ts.getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/test/resources/TestNgScripts_Screenshots/"+application+"_"+Java_Utility.getName()+".png");
		try {
			FileHandler.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void takesScreenshotAS(WebElement element,String application)
	{
		File src = element.getScreenshotAs(OutputType.FILE);
		File dest = new File("./src/test/resources/TestNgScripts_Screenshots/"+application+"_WE_"+Java_Utility.getName()+".png");
		try {
			FileHandler.copy(src, dest);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	public static void selectDropdown(WebElement element,String data) {
		Select sel = new Select(element);
		sel.selectByVisibleText(data);
	}
	public static void deselectDropDown(WebElement element,String data)
	{
		Select sel = new Select(element);
		sel.deselectByVisibleText(data);
	}
	public static List<WebElement> getDropDownOption(WebElement element) {
		Select sel = new Select(element);
		List<WebElement> options = sel.getOptions();
		return options;
	}
	
	public static void click(WebDriver driver,WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].click();", element);
		
	}
	public static void enterData(WebDriver driver,WebElement element,String data) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].value='"+data+"';", element);
		
	}
	public static void scrollToView(WebDriver driver,WebElement element) {
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(false)", element);
	}
	public static void switchToWindow(WebDriver driver) {
		String parent = driver.getWindowHandle();
		Set<String> all = driver.getWindowHandles();
		all.remove(parent);
		for(String single:all) {
			driver.switchTo().window(single);
			
		}
	
	}
	
	public static void uploadFile(WebDriver driver,String filePath) {
		Robot robot = null;
		String file = new String(filePath);
		
		try {
			 robot = new Robot();
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_V);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		robot.keyRelease(KeyEvent.VK_ENTER);
		robot.keyRelease(KeyEvent.VK_ENTER);
	}

}
