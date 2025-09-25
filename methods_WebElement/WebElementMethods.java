package methods_WebElement;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElementMethods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		WebElement un=driver.findElement(By.name("email"));
		Thread.sleep(1000);
		un.sendKeys("Nidhi");
		Thread.sleep(1000);
		un.clear();
		un.sendKeys("NidhiGhalot");
		Thread.sleep(1000);
		WebElement Login=driver.findElement(By.xpath("//button[text()='Log in']"));
		if(Login.isDisplayed() && Login.isEnabled()) {
			Login.submit(); //submit is child of <form> and type is submit
		}
		Thread.sleep(2000);
		driver.navigate().back();
		Thread.sleep(5000);
		WebElement create=driver.findElement(By.xpath("//a[text()='Create new account']"));
		create.click();
		WebElement gender=driver.findElement(By.xpath("//label[text()='Female']/input"));
		if(gender.isDisplayed() && gender.isEnabled()) {
					System.out.println(gender.isSelected());
					gender.click();
					System.out.println(gender.isSelected());	
				}
		System.out.println(gender.getSize());
		System.out.println(gender.getText());
		System.out.println(gender.getLocation());
		System.out.println(gender.getTagName());
		System.out.println(gender.getAttribute("type"));
		System.out.println(gender.getCssValue("position"));
		
		Thread.sleep(2000);
		driver.quit();
		
		
	}

}
