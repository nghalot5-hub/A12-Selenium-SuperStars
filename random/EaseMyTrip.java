package random;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class EaseMyTrip {

	public static void main(String[] args) throws InterruptedException {
		ChromeOptions settings=new ChromeOptions();
		settings.addArguments("--disable-notifications");
		WebDriver driver=new ChromeDriver(settings);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.easemytrip.com/");
		driver.findElement(By.id("ddate")).click();
		driver.findElement(By.xpath("(//div[text()='Sep 2025']/../..)//li[text()='30']")).click();
		
		driver.findElement(By.id("rdate")).click();
		driver.findElement(By.xpath("(//div[text()='Oct 2025']/../..)//li[text()='30']")).click();
		Thread.sleep(2000);
		//driver.quit();
	}

}
