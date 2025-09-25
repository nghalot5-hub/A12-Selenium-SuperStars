package selenium_WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DirectLocator {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		WebElement UserName=driver.findElement(By.id("email"));
		UserName.sendKeys("NidhiGhalot");
		
		WebElement password=driver.findElement(By.name("pass"));
		password.sendKeys("100%gooD:)");
		
		WebElement submit=driver.findElement(By.name("login"));
		submit.click();
		
		Thread.sleep(5000);
		driver.quit();
		
	}

}
