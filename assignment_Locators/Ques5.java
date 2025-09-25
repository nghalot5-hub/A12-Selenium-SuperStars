package assignment_Locators;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ques5 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.selenium.dev");
		List<WebElement> link=driver.findElements(By.tagName("a"));
		System.out.println(link.size());
		
		Thread.sleep(1000);
		driver.quit();
		
			
	}

}
