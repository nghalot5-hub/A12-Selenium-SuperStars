package working_with_windows;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ShopperStack {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://shoppersstack.com/products_page/101");
		Thread.sleep(3000);
		// step 1: get home/parent session id
		String pId = driver.getWindowHandle();
		// step 2: perform the task
		driver.findElement(By.id("compare")).click();
		Thread.sleep(2000);
		// step 3: get all the session ids
		Set<String> Ids = driver.getWindowHandles();
		// step 4: Switch to particular window
		for (String i : Ids) {
			System.out.println("id: " + i);
			// perform the task
			if (driver.getTitle().contains("eBay")) {
				System.out.println(driver.getTitle());
				driver.close();
				break;
			}
		}
		// Step 6> come back to home/Parent page
		driver.switchTo().window(pId);
		Thread.sleep(2000);
		driver.quit();
	}

}
