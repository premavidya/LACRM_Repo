package tasks;

import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;

import objectRepository.HomePage;
import objectRepository.TaskPage;

@Listeners(ListenerUtility.class)
public class LACRM_SYS_03_TaskManagementFlow_Test extends BaseClass{
@Test(groups="sys")
public void taskManagementFlow_Test() throws EncryptedDocumentException, IOException, InterruptedException
{
	HomePage hp = new HomePage(driver);
	
	wUtil.mouseHover(driver, hp.getAddBtn());
	hp.getTaskLink().click();
	TaskPage tp = new TaskPage(driver);
	String tskName = excelUtil.readExcelData("Task", 2, 0);
	tp.getTaskNameTF().sendKeys(tskName);
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	WebElement createTaskBtn = wait.until(ExpectedConditions.elementToBeClickable(tp.getCreateTaskBtn()));
	try {
		tp.getCreateTaskBtn().click();
	} catch (ElementClickInterceptedException e) {
	    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", createTaskBtn);
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", createTaskBtn);
	}
	//button[.//div[contains(@class,'TaskTodo_TaskName') and normalize-space(text())='${tskName}']]
	//Thread.sleep(5000);
	WebElement taskBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//div[@class='NoUnderline TaskTodo_TaskName GRAY_COLOR_6' and text()='"+tskName+"'])[2]")));
	System.out.println("Displayed? " + taskBtn.isDisplayed());
	System.out.println("Enabled? " + taskBtn.isEnabled());
	
	
	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", taskBtn);
	((JavascriptExecutor) driver).executeScript("arguments[0].click();", taskBtn);
	
	driver.findElement(By.xpath("//textarea[@placeholder='Enter a description or any notes about this task.']")).sendKeys("Updated");
	WebElement saveTaskbtn = driver.findElement(By.xpath("(//button[text()='Save task'])[2]"));
	wait.until(ExpectedConditions.elementToBeClickable(saveTaskbtn));
	try {
		saveTaskbtn.click();
	}catch(ElementClickInterceptedException e) {
		((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", saveTaskbtn);
	    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", saveTaskbtn);
	}
	
	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", taskBtn);
	((JavascriptExecutor) driver).executeScript("arguments[0].click();", taskBtn);
	driver.findElement(By.xpath("//button[.='Actions']")).click();
	driver.findElement(By.xpath("//span[@class='PageMenuActionLink_Text' and text()='Delete']")).click();
}
}
