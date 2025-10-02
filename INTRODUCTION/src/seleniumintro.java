import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class seleniumintro {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//ChromeDriver driver=new ChromeDriver();
		//WebDriver methods + class methods
		//illegalstateexcpetion error that you have not set correct path
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver_win32\\chromedriver.exe");
		//System.setProperty("webdriver.chrome.driver","C:\\Users\\shashi.kumar\\Downloads\\chromedriver_win32");
		WebDriver driver=new ChromeDriver();
			driver.get("https://stg-s-oss.rmb-lab.jp/auth/realms/RCP-SB/protocol/openid-connect/auth?client_id=rcp&redirect_uri=https%3A%2F%2Fstg-s-oss.rmb-lab.jp%2Frcp%2F&state=8ec4a4f9-b415-473d-b440-c1d8b3d78102&response_mode=fragment&response_type=code&scope=openid&nonce=bad93e4f-b447-4626-8516-a8167f873600");
           System.out.println(driver.getTitle());
           System.out.println(driver.getCurrentUrl());
           driver.close();//close the current windowand oniginal window will close
           driver.quit();//close multiple url  close() closes only the current window on which Selenium is running automated tests. The WebDriver session, however, remains active. On the other hand, the driver. 
           //quit() method closes all browser windows and ends the WebDriver session  and close all assosiated windows
	}

}
