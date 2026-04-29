import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Col_Row_values {

	public static void main(String[] args) {
		
		System.setProperty("webdriver.chrome.driver","D:\\selenium_jars\\chromedriver_win32\\chromedriver.exe");
		  WebDriver driver= new ChromeDriver();
		  
		  driver.get("https://www.w3schools.com/html/html_tables.asp");
		  
		  int Totalrows;
		  int Totalcolumns;
		  
		List<WebElement> rc= driver.findElements(By.xpath("//tbody[@id='customers']/tbody/tr["));
		
		  
		//*[@id="customers"]/tbody/tr[2]/td[1]
		  
		  
		  
	}

}
