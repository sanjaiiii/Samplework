package pack1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class t1 {
	
	@Test
	public void test() throws InterruptedException 
	{
System.setProperty("webdriver.chrome.driver", "C:\\Users\\wwwsa\\Downloads\\chromedriver-v129\\chromedriver-win64\\chromedriver.exe");
		
        //Creating an object for ChromeDriver class
		//ChromeDriver driver=new ChromeDriver();
		
		//But we are using WebDriver reference, So that we can switch to other browsers easily without changing code.
		//This allows you to write more flexible and reusable code.
		  WebDriver driver=new ChromeDriver();	//An example of polymorphism
		/*remember? 
		 *Polymorphism allows objects of different classes to be treated as if they were of the same type
		 *WebDriver is an Superinterface that defines methods for interacting with web browsers.
		 *ChromeDriver class implements the WebDriver interface, providing specific functionality for interacting with the Chrome browser.
		 *When you create a new instance of ChromeDriver, you're creating an object that can be treated as a WebDriver object
		 */
		
		
		//Visiting the website using the get()method
        driver.get("http://www.google.com");
        
        
        //To maximize
        driver.manage().window().maximize();
        
        //To get full screen
        driver.manage().window().fullscreen();
        
        //To refresh
        driver.navigate().refresh();
       
        //To hold
        Thread.sleep(3000);
        
        System.out.println(driver.getPageSource());//retrieving the HTML source of a page
        //If the page content changes dynamically (e.g., through AJAX requests). we ca use the method to check which might not always be reflective of real-time changes
        
        
        
        //Closes the current window that Selenium is running on, but the WebDriver session remains active
        driver.close();
        //The close() method is useful when you want to continue the test with a new
        
        
		
	}
	

}
