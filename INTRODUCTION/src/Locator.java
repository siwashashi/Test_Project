import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get("https://stg-s-oss.rmb-lab.jp/auth/realms/RCP-SB/protocol/openid-connect/auth?client_id=rcp&redirect_uri=https%3A%2F%2Fstg-s-oss.rmb-lab.jp%2Frcp&state=e30aa2ae-8aee-4454-8c42-f6bcd0fa5912&response_mode=fragment&response_type=code&scope=openid&nonce=5956a241-9f29-43bc-83a3-2a0287f9bd4c");
		driver.findElement(By.id("username")).sendKeys("piyush.brijpuria@rakuten.com");
		driver.findElement(By.id("password")).sendKeys("PAss!@123");
		driver.findElement(By.className("no-shadow")).click();
		System.out.println(driver.findElement(By.cssSelector("span.kc-feedback-text")).getText());
		driver.findElement(By.linkText("Forgot Password")).click();
		driver.findElement(By.xpath("//input[@id='username']")).sendKeys("shashi");
	}

}
