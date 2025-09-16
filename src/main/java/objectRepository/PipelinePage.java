package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PipelinePage {

	@FindBy(xpath="//button[.='Create another pipeline']")
	private WebElement createNewPipelineBtn;
	
	@FindBy(xpath="//input[@id='Radio_3_OpportunityType_1']")
	private WebElement radiobtnSelection;
	
	@FindBy(xpath="//select[@class='BoldFormField GRAY_COLOR_4_BORDER_45_PERCENT InputFieldBorder GRAY_COLOR_6 App_Color_Blue_Border_Focus']")
	private WebElement selectPipelineOpt;
	
	@FindBy(xpath="//button[.='Create this pipeline']")
	private WebElement createThisPipelineBtn;
	
	public PipelinePage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	public WebElement getCreateNewPipelineBtn() {
		return createNewPipelineBtn;
	}

	public WebElement getRadiobtnSelection() {
		return radiobtnSelection;
	}

	public WebElement getSelectPipelineOpt() {
		return selectPipelineOpt;
	}

	public WebElement getCreateThisPipelineBtn() {
		return createThisPipelineBtn;
	}
	
}
