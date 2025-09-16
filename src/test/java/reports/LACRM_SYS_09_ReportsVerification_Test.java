package reports;

import java.io.IOException;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.Assert;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import genericUtility.BaseClass;
import genericUtility.ListenerUtility;
import objectRepository.HomePage;
import objectRepository.PipelinePage;

@Listeners(ListenerUtility.class)
public class LACRM_SYS_09_ReportsVerification_Test extends BaseClass {
	@Test(groups="sys")
	public void reportsVerification_test() throws InterruptedException, EncryptedDocumentException, IOException
	{
		HomePage hp = new HomePage(driver);
		wUtil.mouseHover(driver, hp.getSettingLink());
		hp.getPipelineLink().click();
		PipelinePage pp = new PipelinePage(driver);
		pp.getCreateNewPipelineBtn().click();
		pp.getRadiobtnSelection().click();
		
		WebElement selPipe = pp.getSelectPipelineOpt();
		
		Select s = new Select(selPipe);
		String pipelneName = excelUtil.readExcelData("Pipeline", 2, 0);
		s.selectByValue(pipelneName);
		pp.getCreateThisPipelineBtn().click();
		Thread.sleep(2000);
		String pipename = driver.findElement(By.xpath("//h1")).getText();
		System.out.println(pipename);
		System.out.println(pipelneName);
		Assert.assertEquals(pipename.contains(pipelneName),true, "Pipeline not created");
		ListenerUtility.test.log(Status.PASS,"Pipeline created successfully");
		Thread.sleep(5000);
		hp.getReportLink().click();
		Thread.sleep(2000);
		List<WebElement> allPipelines = driver.findElements(By.xpath("//div[@class='PipelineSummaryName GRAY_COLOR_5']"));
		for(WebElement pipeline : allPipelines)
		{
			String pipelineName = pipeline.getText();
			System.out.println(pipelineName);
			if(pipelineName.equalsIgnoreCase(pipename))
				break;
		}
		ListenerUtility.test.log(Status.PASS,"Pipeline refleced in Reports");
	}
}
