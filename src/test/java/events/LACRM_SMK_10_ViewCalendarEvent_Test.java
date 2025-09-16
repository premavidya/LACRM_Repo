package events;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;
import objectRepository.HomePage;

@Listeners(ListenerUtility.class)
public class LACRM_SMK_10_ViewCalendarEvent_Test extends BaseClass{

	@Test(groups="smk")
	public void viewCalendarEvent_Test() throws InterruptedException
	{
		HomePage hp = new HomePage(driver);
		hp.getCalendatLink().click();
		
		driver.findElement(By.xpath("//button[@aria-label='Close this dialog']")).click();
		driver.findElement(By.xpath("//button[@class='UnstyledButton NoUnderline TaskTodo_TaskName GRAY_COLOR_6']")).click();
		String text = driver.findElement(By.xpath("//span[@class='Title PageDialogHeader']")).getText();
		Assert.assertEquals(text.contains("Edit task"),true,"Event details not displayed");
		ListenerUtility.test.log(Status.PASS,"Event details Displayed");
		WebElement cancelbtn = driver.findElement(By.xpath("//button[.='Cancel' and @class='UnstyledButton CancelLink BLUE_COLOR_4 LinkStyle']"));
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", cancelbtn);
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", cancelbtn);
		
	}
}
