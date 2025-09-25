package javaScriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;


public class Facebook_argument {

		public static void main(String[] args) throws InterruptedException {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
			
			JavascriptExecutor jse = (JavascriptExecutor) driver;
			jse.executeScript("window.location='https://www.facebook.com/';");
			WebElement cna=driver.findElement(By.linkText("Create new account"));
			Thread.sleep(2000);
			jse.executeScript("arguments[0].click();",cna);
			Thread.sleep(2000);
			
			Thread.sleep(2000);
			WebElement customField=driver.findElement(By.xpath("//input[@id='custom_gender' and @name='custom_gender']"));
			String custom="Female ji";
			
			jse.executeScript("arguments[0].value=arguments[1];",customField,custom);
			Thread.sleep(2000);
		}
}
