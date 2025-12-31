package Vtiger;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.Select;

public class Contacts_test_script2 {
	
	
	public static void main(String[] args) throws InterruptedException, IOException {
		
		FileInputStream fis=new FileInputStream("./src/test/resources/commondata.properties");
		
		Properties pobj=new Properties();
		pobj.load(fis);
		String BROWSER=pobj.getProperty("browser");
		String URL=pobj.getProperty("url");
		String USERNAME=pobj.getProperty("uname");
		String PASSWORD=pobj.getProperty("pwd");
		
		WebDriver driver=null;
		
		if (BROWSER.equals("chrome")) {
			driver=new ChromeDriver();
			
		}
		else if (BROWSER.equals("edge")) {
			driver=new EdgeDriver();
		}
		else
			driver=new FirefoxDriver();		
		
		
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		
		
		//to open URL and login
		
		driver.get(URL);
		
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		Thread.sleep(2000);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		Thread.sleep(2000);
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(8000);
		
		
		// to create Contacts
		
		//===================================================================================================
		FileInputStream f1=new FileInputStream("./src/test/resources/TEST_DATA.xlsx");
		
		
		
		
		//=====================================================================================================
		driver.findElement(By.partialLinkText("Contacts")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
		
		//to enter details of Contacts
		Thread.sleep(2000);
		
        WebElement titleDD=  driver.findElement(By.name("salutationtype"));
		
		
		
		Select sel=new Select(titleDD);
		
		
		sel.selectByIndex(1);
		driver.findElement(By.name("firstname")).sendKeys("chota");
		
		driver.findElement(By.name("lastname")).sendKeys("rajan");
		
		
		
		Thread.sleep(2000);
		driver.findElement(By.id("email")).sendKeys("saxenachirag457@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("mobile")).sendKeys("7417618743");
		Thread.sleep(2000);
		
	    //webElement industryDD= driver.findElement(By.name("industry"));  //  error
		
		
		
		WebElement typeDD= driver.findElement(By.name("leadsource"));
		
		Select tysel =new Select(typeDD);
		
		tysel.selectByValue("Employee");
		
		
		
		//entering billing address
		
		
		driver.findElement(By.name("mailingstreet")).sendKeys("C-262 avas vikas");
		driver.findElement(By.id("mailingcity")).sendKeys("rampur");
		Thread.sleep(1000);
		driver.findElement(By.id("mailingstate")).sendKeys("Uttar Pradesh");
		Thread.sleep(1000);
		driver.findElement(By.id("mailingzip")).sendKeys("244901");
		Thread.sleep(1000);
		driver.findElement(By.id("mailingcountry")).sendKeys("INDIA");
		Thread.sleep(1000);
		
		
		
		//driver.findElement(By.cssSelector("input[onclick=\'return copyAddressRight(EditView)\']")).click();
		
		
		
		
	Thread.sleep(5000);
		
		
		
		
		
		
		//to save details of organizations 
		
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		Thread.sleep(5000);
		
		

driver.quit();


		
		
	}

}
