package practice_from_scratch;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Day_1 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://webdriveruniversity.com/index.html");
		
		// maximize window and found parentWindow
		String parentWindow = driver.getWindowHandle();
		driver.manage().window().maximize();
		
		// click on element and back to parent window
		WebElement element = driver.findElements(By.cssSelector(".course-btn")).get(0);
		element.click();
		driver.switchTo().window(parentWindow);
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.cssSelector(".course-btn"))).get(3).click();
		
		//driver.switchTo().window(parentWindow);
		
//		wait.until(ExpectedConditions.elementToBeClickable(
//			   By.xpath("//span[text()='Gianni Bruno'")
//			)).click();
		
/*		wait.until(ExpectedConditions.elementToBeClickable(
			    By.cssSelector("span.ud-btn-label")
			)).click();*/
		
//		WebElement element = wait.until(
//			    ExpectedConditions.elementToBeClickable(
//			        By.cssSelector(".ud-text-lg")
//			    )
//			);

			Actions actions = new Actions(driver);
			actions.contextClick(element).perform();
			actions.doubleClick(element).perform();
			
			TakesScreenshot ts = (TakesScreenshot) driver;
			
			File SS = ts.getScreenshotAs(OutputType.FILE);
			
			File destination = new File("/target/test1.png");
			
			try {
			FileUtils.copyFile(SS, destination);
			}catch(IOException e)
			{
				System.out.println(e);
			}
			
	}	

}
