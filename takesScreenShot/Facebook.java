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

public class Facebook {

	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.facebook.com/");
		
		//webElement Screenshots
		WebElement tks=driver.findElement(By.className("_9vtf"));	
		File src=tks.getScreenshotAs(OutputType.FILE);
		File destination=new File(".\\ErrorShorts\\ss1.png");
		FileHandler.copy(src, destination);
		System.out.println("Source copied to destination");	
		Thread.sleep(2000);
		driver.quit();
	}

}
