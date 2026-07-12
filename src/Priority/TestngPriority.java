package Priority;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestngPriority {
	WebDriver driver;
	
	@Test(priority=0)
	public void OpenBrowser() {
		driver=new ChromeDriver();
	}
	
	@Test(priority=1)
	public void LauchBrowser() {
		driver.get("http://www.google.co.in");
	}
	
	@Test(priority=2)
	public void peformSeachAndClick1stLink() throws InterruptedException {
		driver.findElement(By.xpath("//*[@title='Search']")).sendKeys("Facebook");
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='submit'][2]")).click();
	}
	
	@Test(priority=3)
	public void FaceBookPageTitleVerification() {
		String ActualTitle= driver.getTitle();
		Assert.assertEquals(ActualTitle.contains("Facebook"), true);
		driver.close();
		
	}

}
