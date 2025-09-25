package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Yono_ClickAndHold_Release {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://yonobusiness.sbi/yonobusinesslogin");
		
		Actions act=new Actions(driver);
		WebElement pwd=driver.findElement(By.id("password"));
		pwd.sendKeys("2346ghyu");
		WebElement eyeIcon=driver.findElement(By.cssSelector("img[src=\"assets/img/Revamp/icon_eye_close.svg\"]"));
		act.clickAndHold(eyeIcon).build().perform();
		Thread.sleep(2000);
		act.release().build().perform();
		Thread.sleep(2000);
		driver.quit();
	}

}
