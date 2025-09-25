package random;


import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class Exception {

	public static void main(String[] args) {
		WebDriver driver=new ChromeDriver();
		Window d1 = driver.manage().window();
		d1.maximize();
		driver.get("https://www.facebook.com/");
		WebElement un=driver.findElement(By.name("email"));
		un.clear();
		System.out.println(d1.getSize());
		Dimension dm=new Dimension(500, 200);
		d1.setSize(dm);
		System.out.println(d1.getSize());
		
		
	}

}
