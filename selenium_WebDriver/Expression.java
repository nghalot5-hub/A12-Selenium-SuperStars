package selenium_WebDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Expression {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement create=driver.findElement(By.xpath("//a[text()='Create new account']"));
		create.click();
		WebElement gender=driver.findElement(By.xpath("//label[text()='Male']/input"));
		gender.click();
		Thread.sleep(1000);
		driver.navigate().refresh();
		WebElement gender1=driver.findElement(By.xpath("//label[text()='Female']/input"));
		gender1.click();
		
		WebElement birthday=driver.findElement(By.xpath("//select[@name='birthday_day' and @value='27']")); 
		
		}

}
