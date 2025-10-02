import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class miscelleanious {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver_win32\\chromedriver.exe");//invoking not behavior
		WebDriver driver = new ChromeDriver(new ChromeOptions().addArguments("--remote-allow-origins=*"));
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().deleteCookie(null);
		//driver.manage().deleteCookieNamed(null);
		
		//click on any link
		//loginpage verify login url
		
		driver.get("google.com");

	}

}
