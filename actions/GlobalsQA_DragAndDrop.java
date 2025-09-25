package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class GlobalsQA_DragAndDrop {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
		driver.switchTo().frame(3);
		WebElement src1=driver.findElement(By.cssSelector("img[alt='The peaks of High Tatras']"));
		WebElement src2=driver.findElement(By.cssSelector("img[src='images/high_tatras2_min.jpg']"));
		WebElement src3=driver.findElement(By.cssSelector("img[alt='Planning the ascent']"));
		WebElement src4=driver.findElement(By.cssSelector("img[src='images/high_tatras4_min.jpg']"));
		WebElement destination=driver.findElement(By.id("trash"));
		
		Actions act=new Actions(driver);
		//dragAndDrop(WebElement Source, WebElement Target)
		act.dragAndDrop(src1, destination).build().perform();
		Thread.sleep(1000);
		act.dragAndDrop(src2, destination).build().perform();
		Thread.sleep(2000);
		act.dragAndDrop(src3, destination).build().perform();
		Thread.sleep(2000);
		act.dragAndDrop(src4, destination).build().perform();
		
		Thread.sleep(2000);
		driver.quit();
	}

}
