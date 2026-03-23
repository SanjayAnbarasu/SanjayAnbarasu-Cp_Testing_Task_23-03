package BaseTask;

import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;

public class launchWebsiteTask {
	protected WebDriver dr;

  @BeforeMethod
  public void Setup() {
	  dr=new ChromeDriver();
	  dr.get("https://sauce-demo.myshopify.com/account/register");
	  dr.manage().window().maximize();
  }

  @AfterMethod
  public void teardown() throws InterruptedException {
	  Thread.sleep(3000);
	  dr.quit();
  }

}
