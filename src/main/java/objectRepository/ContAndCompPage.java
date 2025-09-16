package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ContAndCompPage {

	@FindBy(id="BrowseSearchField")
	private WebElement contactSearchTF;
	
	@FindBy(xpath="//button[.='Search' and @class='UnstyledButton PrimaryButton']")
	private WebElement contSearchBtn;
	
	@FindBy(xpath="//button[.='Attach an item' and @class='UnstyledButton GRAY_COLOR_5 AttachItemButton GRAY_COLOR_3_BORDER GRAY_COLOR_1_BACKGROUND NoPrint']")
	private WebElement attachAnItemDD;
	
	@FindBy(xpath="//button[.='Project' and @class='UnstyledButton ItemRow BLUE_COLOR_2_BACKGROUND_HOVER']")
	private WebElement projectPipeline;
	
	@FindBy(xpath="//button[.='Create Project' and @class='UnstyledButton PrimaryButton']")
	private WebElement createProjectBtn;
	
	public ContAndCompPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getContactSearchTF() {
		return contactSearchTF;
	}

	public WebElement getContSearchBtn() {
		return contSearchBtn;
	}

	public WebElement getAttachAnItemDD() {
		return attachAnItemDD;
	}

	public WebElement getProjectPipeline() {
		return projectPipeline;
	}

	public WebElement getCreateProjectBtn() {
		return createProjectBtn;
	}
	
	
}
