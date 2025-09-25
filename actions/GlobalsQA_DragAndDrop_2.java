package actions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class GlobalsQA_DragAndDrop_2 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.globalsqa.com/demo-site/draganddrop/");

		driver.switchTo().frame(3);

		WebElement src1 = driver.findElement(By.cssSelector("img[alt='The peaks of High Tatras']"));
		WebElement src2 = driver.findElement(By.cssSelector("img[src='images/high_tatras2_min.jpg']"));
		WebElement src3 = driver.findElement(By.cssSelector("img[alt='Planning the ascent']"));
		WebElement src4 = driver.findElement(By.cssSelector("img[src='images/high_tatras4_min.jpg']"));
		WebElement destination = driver.findElement(By.id("trash"));

		int src1X = src1.getLocation().getX();
		int src1Y = src1.getLocation().getY();

		int destinationX = destination.getLocation().getX();
		int destinationY = destination.getLocation().getY();

		System.out.println("Destination is: " + destination.getLocation());
		System.out.println("Image 1 is: " + src1.getLocation());
		System.out.println("Image 2 is: " + src2.getLocation());
		System.out.println("image 3 is: " + src3.getLocation());
		System.out.println("Image 4 is: " + src4.getLocation());

		System.out.println("X is: " + (destinationX - src1X));
		System.out.println("Y is: " + (destinationY - src1Y));

		Actions act = new Actions(driver);
		// dragAndDropBy(WebElement source, int xOffset, int yOffset )
		act.dragAndDropBy(src1, 443, 30).build().perform();
		Thread.sleep(1000);
		act.dragAndDropBy(src2, 440, 20).build().perform();
		Thread.sleep(2000);
		act.dragAndDropBy(src3, 440, -30).build().perform();
		Thread.sleep(2000);
		act.dragAndDropBy(src4, 440, 40).build().perform();

		Thread.sleep(2000);
		driver.quit();
	}

}
