package jsondataparser;

import java.time.Duration;
import java.time.Month;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ValueTextFetch {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.path2usa.com/travel-companion/");

		WebElement dateField = driver.findElement(By.id("form-field-travel_comp_date"));
		WebElement element = driver.findElement(By.xpath("//h2[text()=\"Find A Travel Companion\"]"));
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		jse.executeScript("arguments[0].scrollIntoView()", element);
		Thread.sleep(10000);
		dateField.click();
		WebElement currentYearElement = driver.findElement(By.xpath("//input[@class='numInput cur-year']"));
		String tex = (String) jse.executeScript("return arguments[0].value", currentYearElement);
		System.out.println(tex);
		
		WebElement currentMonthElement = driver.findElement(By.className("cur-month"));
		String currentMonthTextOrig =currentMonthElement.getText();
		String currentMonthText = currentMonthTextOrig.trim();  //"May"
		System.out.println(currentMonthText);
		Month currentMonthX = Month.valueOf(currentMonthText.toUpperCase());
		int currentMonth = currentMonthX.getValue();
		System.out.println(currentMonth);
	}

}
