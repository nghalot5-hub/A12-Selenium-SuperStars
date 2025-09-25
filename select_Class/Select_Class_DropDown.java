package select_Class;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Select_Class_DropDown {

	public static void main(String[] args) throws InterruptedException {
		System.out.println("=======Main Started===========");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement day = driver.findElement(By.id("day"));
		Select dayDD = new Select(day);
		dayDD.selectByIndex(26);
		System.out.println("Day is selected");

		WebElement month = driver.findElement(By.id("month"));
		Select monthDD = new Select(month);
		monthDD.selectByVisibleText("Aug");
		System.out.println("Month is selected");

		WebElement year = driver.findElement(By.id("year"));
		Select yearDD = new Select(year);
		yearDD.selectByValue("1999");
		System.out.println("Year is selected");

		System.out.println("=======Main Completed===========");
		Thread.sleep(5000);
		driver.quit();

	}

}
