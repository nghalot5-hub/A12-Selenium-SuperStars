package select_Class;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DD_Assignment {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("https://demowebshop.tricentis.com/");
		WebElement book = driver.findElement(By.partialLinkText("Books"));
		book.click();
		Thread.sleep(2000);

		WebElement sortDD = driver.findElement(By.id("products-orderby"));
		Select sort = new Select(sortDD);

		System.out.println("=========================================");
		List<WebElement> listDD = sort.getOptions();
		int i = 1;
		for (WebElement list : listDD) {

			System.out.println(i++ + " " + list.getText());
		}
		/* output is:
		 * 1 Position 2 Name: A to Z 3 Name: Z to A 4 Price: Low to High 5 Price: High
		 * to Low 6 Created on
		 */

		System.out.println("=========================================");
		System.out.println("Size of list is: " + listDD.size()); // Size of list is: 6

		sort.selectByContainsVisibleText("Name: A to Z");
		// sort.deselectByVisibleText("Name: A to Z");
		// //java.lang.UnsupportedOperationException
		// sort.selectByValue("https://demowebshop.tricentis.com/books?orderby=0");
		// org.openqa.selenium.StaleElementReferenceException
		System.out.println(sort.isMultiple()); // output: false
		Thread.sleep(2000);

		driver.quit();
	}

}
