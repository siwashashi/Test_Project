import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowhandle {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver();
	
	driver.get("https://www.rahulshettyacademy.com/loginpagePractise/");
     driver.findElement(By.xpath("//a[@class='blinkingText']")).click();
     Set<String> windows =driver.getWindowHandles();
     Iterator<String> it=windows.iterator();
     String parentsid=it.next();
     String childid=it.next();
     
     
     driver.switchTo().window(childid);
     
     System.out.println(driver.findElement(By.cssSelector(".im-para.red")).getText());
     driver.findElement(By.cssSelector(".im-para.red")).getText();
     String gmailid=driver.findElement(By.cssSelector(".im-para.red")).getText().split("at")[1].trim().split(" ")[0];
     driver.switchTo().window(parentsid);   
     driver.findElement(By.id("username")).sendKeys(gmailid);
     
     
	}

}
