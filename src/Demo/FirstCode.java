package Demo;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FirstCode {
	
	public String BaseURL="http://demo.guru99.com/test/newtours/";
	
	@Test
	public void VerifyHomePageTitle() throws InterruptedException {
		
		System.out.println("Launching the Browser");
		WebDriver driver=new ChromeDriver();
		driver.get(BaseURL);
		Thread.sleep(2000);
		String ExpectedTitle="Welcome: Mercury Tours";
		String ActualTitle=driver.getTitle();
		System.out.println(ActualTitle);
		Assert.assertEquals(ActualTitle, ExpectedTitle);
		driver.close();
		
	}
	

}
