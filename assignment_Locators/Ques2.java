package assignment_Locators;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Ques2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://demoqa.com/automation-practice-form");

		driver.findElement(By.id("firstName")).sendKeys("nidhit");
		driver.findElement(By.id("lastName")).sendKeys("Ghalot");
		driver.findElement(By.id("userEmail")).sendKeys("nghalot5@gmail.com");
		driver.findElement(By.cssSelector("input[name='gender'][value='Male']")).click();
		driver.findElement(By.xpath("//input[@id='userNumber']")).sendKeys("9953637451");
		WebElement dob = driver.findElement(By.xpath("//input[@id='dateOfBirthInput']"));
		dob.clear();
		dob.sendKeys("15 Apr 1990", Keys.ENTER);
		WebElement subject = driver.findElement(By.id("subjectsContainer"));
		subject.sendKeys("English", Keys.DOWN, Keys.ENTER);
		Thread.sleep(5000);

		driver.quit();
	}

}
