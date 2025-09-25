package assignment_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ques6 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		Thread.sleep(2000);

		WebElement un = driver.findElement(By.xpath("//input[@name='username']"));
		un.click();
		un.sendKeys("Admin");
		Thread.sleep(2000);

		WebElement pwd = driver.findElement(By.xpath("//input[@name='password']"));
		pwd.click();
		pwd.sendKeys("admin123");
		Thread.sleep(2000);

		driver.findElement(By.xpath("//button[@type='submit']")).click();
		Thread.sleep(5000);

		driver.findElement(By.xpath("//a[text()='OrangeHRM, Inc']")).click();
		Thread.sleep(10000);

		driver.quit();

	}

}
