package assignment_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ques1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://practicetestautomation.com/practice-test-login/ ");
		
		// by.id()
		driver.findElement(By.id("username")).sendKeys("nidhighalot");
		driver.findElement(By.id("password")).sendKeys("127650:)");

		driver.navigate().refresh();

		//By.name() 
		driver.findElement(By.name("username")).sendKeys("mohan nidhi");
		driver.findElement(By.name("password")).sendKeys("8765:)");
		
		driver.navigate().refresh();

		//By.className(): Not available
		//By.tagName(): Not available
		
		driver.navigate().refresh();
		
		//By.CssSelector()
		driver.findElement(By.cssSelector("#username")).sendKeys("mohan sahil");
		driver.findElement(By.cssSelector("#password")).sendKeys("09770745434576");

		driver.navigate().refresh();
		
		//By.CssSelector()
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("mohan sahil");
		driver.findElement(By.xpath("//input[@id='password']")).sendKeys("09770745434576");
		
		Thread.sleep(5000);

		driver.quit();

	}

}
