package genericUtility;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility  {

	public void takeScreenshot(WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File src = ts.getScreenshotAs(OutputType.FILE);
		JavaUtility j= new JavaUtility();
		File dest = new File("./Screenshot/"+j.systemDateTime()+".png");
		FileHandler.copy(src, dest);
	}
	public void mouseHover(WebDriver driver,WebElement ele)
	{
		Actions act = new Actions(driver);
		act.moveToElement(ele).perform();
	}
	public void selectByVisibleText(WebElement ele,String text)
	{
		Select s = new Select(ele);
		 s.selectByVisibleText(text);
	}
	
	public void selectByValue(WebElement ele,String text)
	{
		Select s = new Select(ele);
		 s.selectByValue(text);
	}
	
	public void waitForPageLoad(WebDriver driver)
	{
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	}
}
