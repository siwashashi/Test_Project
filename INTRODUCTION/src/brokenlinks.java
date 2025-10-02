import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

public class brokenlinks {

	public static void main(String[] args) throws MalformedURLException, IOException {
		// TODO Auto-generated method stub
		System.setProperty("webdriver.chrome.driver", "C:\\chromedriver_win32\\chromedriver.exe");//invoking not behavior
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		//broken url
		//step1- is to get all url tied to the links using selenium
		//java methods will call url and gets you the status code
		//	if status code >400 then that url is not working >link which tied to url is broken
		
		List<WebElement> links=driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		SoftAssert s=new SoftAssert();
		
		for(WebElement link:links)//ehance forloop 
		{
			String url=link.getAttribute("href");
			
		
		
		//String url=driver.findElement(By.cssSelector("a[href*='soapui']")).getAttribute("href");
		
		HttpURLConnection conn=(HttpURLConnection) new URL(url).openConnection();//casting openConnection method is present in URL class thats why we are creatig obj calling that method  when you this method the return type is HttpURLConnection 
	   conn.setRequestMethod("HEAD");
	   conn.connect();
	   int reps=conn.getResponseCode();
	   System.out.println(reps);
	  // if(reps>400) {
		  //System.out.println("the link with text"+link.getText()+"is broken with code "+reps);
		   
		  // Assert.assertTrue(false);
	   s.assertTrue(reps<400, "the link with text " + link.getText() + " is broken with code "+ reps);
	   }
	
	s.assertAll();
	
		}
	}


