package practice;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

@Test
public class p1 {
	
	public static void Verify() throws Throwable {
		
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com/");
	WebElement element = driver.findElement(By.name("q"));
	element.sendKeys("mobiles");
	element.submit();
	
	
	WebElement element2 = driver.findElement(By.xpath("//div[text()= 'Nothing Phone (3a) (Black, 128 GB)']"));
	element2.click(); 
	
	
		
	

		

	
	}
	

}
