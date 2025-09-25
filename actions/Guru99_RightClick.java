package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Guru99_RightClick {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://demo.guru99.com/test/simple_context_menu.html");

		WebElement rightClick = driver.findElement(By.cssSelector(".context-menu-one"));
		Actions act=new Actions(driver);
		act.contextClick(rightClick).build().perform();
		Thread.sleep(2000);
		driver.quit();
	}

}
