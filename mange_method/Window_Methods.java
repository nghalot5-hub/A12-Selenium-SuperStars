package mange_method;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriver.Window;
import org.openqa.selenium.chrome.ChromeDriver;

public class Window_Methods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver(); // launch blank chrome browser
		driver.manage().window().maximize(); // maximize the window

		Window d1 = driver.manage().window();
		driver.get("https://www.instagram.com/");

		System.out.println(d1.getSize()); //getSize
		
		Dimension dim=new Dimension(1200, 500); //setSize
		d1.setSize(dim);
		System.out.println("Width is: "+dim.getWidth());
		System.out.println("Height is: "+dim.getHeight());
		System.out.println(d1.getSize());
		
		System.out.println(d1.getPosition()); //getPosition
		Point pt=new Point(6,7); //setPosition
		d1.setPosition(pt);
		System.out.println(d1.getPosition());
		
		Thread.sleep(2000);
		driver.quit();
		

		
	}

}
