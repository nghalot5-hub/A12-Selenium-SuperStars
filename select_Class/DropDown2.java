package select_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown2 {

	/*
	 * 1. selectByIndex
	 * 2. selectByValue
	 * 3. selectByVisibleText
	 * 4. getOtion
	 * 5. isMultiple
	 * 6. deselectByIndex
	 * 7. deselectByValue
	 * 8. deselectByVisibleText
	 * 9. getFirstSelectedOption
	 * 10. getAllSelectedOtion
	 */
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("file:///D:/Java/Eclipse%20Java%20Program/A12-selenium-superstar/src/test/java/html/DropDown.html");
		
		WebElement dd=driver.findElement(By.id("student"));
		Select sel=new Select(dd);
		sel.selectByVisibleText("Ravi");
		sel.selectByIndex(2);
			
		boolean m=sel.isMultiple();
		
		System.out.println("Is Multiple selected: "+m);
		
		List<WebElement> list=sel.getOptions();
		for (WebElement i : list) {
			System.out.println(i.getText());			
		}
		for(int i=0;i<list.size();i++) {
			System.out.println(i);
		}
		

		Thread.sleep(2000);
		driver.quit();
	
		

	}

}
