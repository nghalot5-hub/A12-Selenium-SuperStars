package assignment_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ques4 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.wikipedia.org");
		driver.findElement(By.partialLinkText("English")).click();
		driver.navigate().back();
		Thread.sleep(1000);
		driver.findElement(By.partialLinkText("Français")).click();
		Thread.sleep(1000);
		driver.navigate().back();
		driver.findElement(By.partialLinkText("Italiano")).click();
		Thread.sleep(1000);
		driver.quit();

	}

}
