package TestNgTestRunner;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class BeforeAndAfterTest {
	
/*@BeforeTest
	public void launchBrowser() {
	System.out.println("launching Chrome browser");
	
	} */
	@Test(timeOut = 10)
	public void verifyHomepageTitle() {
	System.out.println("Most Reliable App & Cross Browser Testing Platform | BrowserStack");
	
	}
	
	
	/* @AfterTest
	public void terminateBrowser(){
		System.out.println("Finishing Chrome browser");
	} */

}
