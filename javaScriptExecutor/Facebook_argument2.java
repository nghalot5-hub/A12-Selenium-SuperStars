package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Facebook_argument2 {

		public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			JavascriptExecutor jse=(JavascriptExecutor) driver;
			jse.executeScript("window.location='https://www.oracle.com/java/technologies/javase-jdk24-doc-downloads.html';");
			
			WebElement first=driver.findElement(By.partialLinkText("jdk-24.0.2"));
			jse.executeScript("arguments[0].click();", first);
			Thread.sleep(2000);
			
			WebElement second=driver.findElement(By.partialLinkText("Download"));
			jse.executeScript("arguments[0].click();", second);
			
			Thread.sleep(5000);
			driver.quit();
		}
}
