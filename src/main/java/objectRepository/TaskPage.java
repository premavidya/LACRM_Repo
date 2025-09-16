package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TaskPage {

	@FindBy(xpath="//input[@name='Name']")
	private WebElement taskNameTF;
	
	@FindBy(xpath="(//button[.='Create task'])[2]")
	private WebElement createTaskBtn;
	
	public TaskPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getTaskNameTF() {
		return taskNameTF;
	}

	public WebElement getCreateTaskBtn() {
		return createTaskBtn;
	}
	
	
}
