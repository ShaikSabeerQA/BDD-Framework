package practices;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class p1 {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fmail.google.com%2Fmail%2F&ifkv=ASKV5MjkEC60SXMkl8coYwPEPRcxyqAsIUvbhMGCD0zaA1sGsRE9bS7EEgNzop3GEy7uzhnj1RnZ6w&rip=1&sacu=1&service=mail&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S102232863%3A1747400455875127");
        driver.findElement(By.xpath("//a[text() = \"Help\"]")).click();
        String parentwindowHandle = driver.getWindowHandle();
        Set<String> allwindowHandles = driver.getWindowHandles();
        System.out.println(allwindowHandles.size());
        
        List<String> totalnumberwindow = new ArrayList<>(allwindowHandles);
        
        //int thirdwindow = 2;
        
        if(totalnumberwindow.size()> 3)
        {
        	driver.switchTo().window(totalnumberwindow.get(3));
        }
        
        
	}
        
        
      
	
}
