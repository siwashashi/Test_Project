import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class dynamicdropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver_win32\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/dropdownsPractise/");
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXTaction")).click();
		//driver.findElement(By.xpath("//a[@value='BLR']")).click();//ERROR ELEMENT NOT VISSIBLE
		//Thread.sleep(1000);
      //  driver.findElement(By.xpath("(//a[@value='BHO'])[2]")).click();//IF YOU PUT WRONG XPATH THEN YOU WILL GET ERROR NO SUCH ELEMENT :UNABLE TO LOCATE
		
		driver.findElement(By.id("autosuggest")).sendKeys("ind");//options come from user input
		Thread.sleep(3000);
		List<WebElement> options=driver.findElements(By.cssSelector("li[class='ui-menu-item'] a"));
		for(WebElement select :options) {
			if(select.getText().equalsIgnoreCase("India")){
				select.click();
				break;
			}
		}
        
        
	}

}
