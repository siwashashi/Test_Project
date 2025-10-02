import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

//import dev.failsafe.internal.util.Assert;

public class locators2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver = new ChromeDriver(new ChromeOptions().addArguments("--remote-allow-origins=*"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://opensource-demo.orangehrmlive.com");
		
		
		  driver.findElement(By.id("Username")).sendKeys("Admin");
		  driver.findElement(By.id("Password")).sendKeys("admin123");
		  driver.findElement(By.className("button")).click();
		  //System.out.println(driver.findElement(By.tagName("p")).getText());
		  //Thread.sleep(2000); driver.findElement(By.id("welcome")).click();
		  driver.findElement(By.xpath("//*[text()='Logout']")).click();
		 

	}

}
