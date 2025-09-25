package assignment_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ques3 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.com");
		WebElement search = driver.findElement(By.id("twotabsearchtextbox"));
		search.click();
		search.sendKeys("watchs");
		driver.findElement(By.id("nav-search-submit-button")).click();
		driver.findElement(By.tagName("Rolex Submariner \"Hulk\" Green Dial Men's Luxury Watch M116610LV-0002")).click();

		Thread.sleep(5000);

		// driver.quit();
	}

}
