package takesScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Facebook_WebElement_ScreenShot {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.facebook.com/");
		WebElement login=driver.findElement(By.name("login"));
		File src=login.getScreenshotAs(OutputType.FILE);
		File dest=new File("D:\\Java\\Eclipse Java Program\\A12-selenium-superstar\\src\\test\\java\\takesScreenShot\\ss1.png");
		FileHandler.copy(src, dest);
		//File dest=new File(".\src\\test\\java\\takesScreenShot\\ss1.png");
		//File dest=new File(".ErrorShorts/ss1.png");		
		Thread.sleep(2000);
		driver.quit();
	}

}
