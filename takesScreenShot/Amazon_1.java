package takesScreenShot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Amazon_1 {

	public static void main(String[] args) throws InterruptedException, IOException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.amazon.com/");
		TakesScreenshot tks=(TakesScreenshot)driver;//downcast Webdriver to takesscreenshot
		
		File src=tks.getScreenshotAs(OutputType.FILE);
		File destination=new File("D:\\Java\\Eclipse Java Program\\A12-selenium-superstar\\src\\test\\java\\html\\ss7.png");
		FileHandler.copy(src, destination);
		System.out.println("Source copied to destination");
		
		Thread.sleep(5000);
		driver.quit();
	}

}
