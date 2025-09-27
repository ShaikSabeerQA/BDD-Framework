package practice;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class laun {
	
	public static void main(String[] args) throws Throwable {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.gmail.com");
		WebElement element = driver.findElement(By.xpath("//a[text() = 'Help']"));
		element.click();
		Thread.sleep(5000);
//		WebElement element2 = driver.findElement(By.xpath("//span[text() = 'Google Account']"));
//		element2.click();
		String parentwindowHandle = driver.getWindowHandle();
		System.out.println(parentwindowHandle );
		Set<String> allwindowHandles = driver.getWindowHandles();
//		List<String> windowList = new ArrayList<>(allwindowHandles);
//		
//		System.out.println(windowList.size());
//		
//		if(windowList.size()>=2)
//		{
//			driver.switchTo().window(windowList.get(1));
//			@Nullable
//			String title = driver.getTitle();
//			System.out.println(title);
//			
//		}
		
		
		for(String window : allwindowHandles)
		{
			if(parentwindowHandle.equals(window))
			{
			driver.switchTo().window(window);
			driver.close();
			}
			
	}
	}
	

}
