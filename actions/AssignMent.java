package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AssignMent {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		
		Actions act=new Actions(driver);
		
		act.sendKeys("adminJi").build().perform();
		act.keyDown(Keys.CONTROL).perform();
		act.sendKeys("A").build().perform();
		act.keyUp(Keys.CONTROL).perform();
		
		Thread.sleep(5000);

		act.keyDown(Keys.DELETE).build().perform();
		act.keyUp(Keys.DELETE).build().perform();

		act.keyDown(Keys.TAB).build().perform();
		act.keyUp(Keys.TAB).build().perform();
		
		act.sendKeys("admin@ji1").build().perform();
		WebElement eyeIcon=driver.findElement(By.className("_9lsb _9ls8"));
		
		Thread.sleep(6000);
		driver.quit();

	}

}
