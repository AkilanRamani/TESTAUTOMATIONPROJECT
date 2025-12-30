package jsondataparser;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumDemo {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","D:\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
		 
		  // Instantiate the chrome driver
		WebDriver  driver = new ChromeDriver();
		  
		  // set the browser URL in get() to load the webpage
		         driver.get("https://google.com/");
		          
		        //WebDriver used to set window position x coordinate = 100 and y coordinate = 200.
		        driver.manage().window().setPosition(new Point(100,200));
		     
		        //WebDriver used to get window position x,y coordinates.
		        System.out.println("Window position X coordinates Is -> "+driver.manage().window().getPosition().getX());
		        System.out.println("Window position Y coordinates Is -> "+driver.manage().window().getPosition().getY());
		     
	}

}
