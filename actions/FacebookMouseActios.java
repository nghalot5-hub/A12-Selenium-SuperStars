package actions;

import java.time.Duration;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FacebookMouseActios {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		
		Actions act=new Actions(driver);
		//Keyboard functions: sendKeys(), KeyUp(), keyDown()
		//write in email text box
		act.sendKeys("adminji" +Keys.TAB+ "admin@ji1").build().perform();
		Thread.sleep(2000);
		
		driver.quit();

	}

}
