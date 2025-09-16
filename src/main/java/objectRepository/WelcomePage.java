package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class WelcomePage {

	
	@FindBy(xpath="//a[@id='loginbutton']")
	private WebElement loginBtn;
	
	public WelcomePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}
	
}
