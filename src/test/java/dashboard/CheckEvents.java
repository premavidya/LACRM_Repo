package dashboard;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

public class CheckEvents {
@Test
public void clickonEvents()
{
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("https://lessannoyingcrm.com/");
	driver.findElement(By.xpath("//a[@id='loginbutton']")).click();
	driver.findElement(By.id("Email")).sendKeys("mpremavidya28@gmail.com");
	driver.findElement(By.id("Password")).sendKeys("Letmein_1111");
	driver.findElement(By.id("Login")).click();
	Actions act = new Actions(driver);
	act.moveToElement(driver.findElement(By.xpath("//button[@aria-label='Add']")));
	driver.findElement(By.xpath("//span[.='Task']")).click();
	driver.findElement(By.xpath("//input[@name='Name']")).sendKeys("task112");
	driver.findElement(By.xpath("(//button[.='Create task'])[2]")).click();
	
	
}
}
