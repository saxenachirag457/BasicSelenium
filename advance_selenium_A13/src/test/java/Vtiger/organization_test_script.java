package Vtiger;


import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class organization_test_script {
	
	
	public static void main(String[] args) throws IOException, InterruptedException {
		
		
		
		//-----------------------------------------------------------
		
		//to open URL and login
		
		/*driver.get("http://localhost:8888/");
		
		driver.findElement(By.name("user_name")).sendKeys("admin");
		Thread.sleep(2000);
		driver.findElement(By.name("user_password")).sendKeys("manager");
		Thread.sleep(2000);
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(8000);
		*/
		
	//basic-selenium-a13/src/test/resources/commondata.properties
	FileInputStream fis=new FileInputStream("./src/test/resources/commondata.properties");
	Properties pobj=new Properties();
	pobj.load(fis);
	String url=pobj.getProperty("url");
	String USERNAME=pobj.getProperty("uname");
	String PASSWORD=pobj.getProperty("pwd");
	String BROWSER=pobj.getProperty("browser");
	WebDriver driver = null;
	
	if (BROWSER.equals("chrome")) {
		
		driver=new ChromeDriver();
		
	}
	else if (BROWSER.equals("edge")) {
		driver=new ChromeDriver();
		
	}
	
	else
		System.out.println("please select valid browser");
	
			
	
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get(url);
	
	driver.findElement(By.name("user_name")).sendKeys(USERNAME);
	Thread.sleep(2000);
	driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
	Thread.sleep(2000);
	driver.findElement(By.id("submitButton")).click();
	Thread.sleep(8000);
	
	
	//----------------------------------------------------------------
		
		// to create organizations
		driver.findElement(By.partialLinkText("Organizations")).click();
		Thread.sleep(3000);
		driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		
		//to enter details of organizations
		Thread.sleep(2000);
		
		
		
		driver.findElement(By.name("accountname")).sendKeys("Altrek infotech");
		Thread.sleep(2000);
		driver.findElement(By.id("email1")).sendKeys("saxenachirag457@gmail.com");
		Thread.sleep(2000);
		driver.findElement(By.id("phone")).sendKeys("7417618743");
		Thread.sleep(2000);
		
	    //webElement industryDD= driver.findElement(By.name("industry"));  //  error
		WebElement industryDD=  driver.findElement(By.name("industry"));
		
		
		
		Select sel=new Select((WebElement) industryDD);
		
		sel.selectByIndex(5);
		
		
		WebElement typeDD= driver.findElement(By.name("accounttype"));
		
		Select tysel =new Select(typeDD);
		
		tysel.selectByValue("Customer");
		
		
		
		//entering billing address
		
		
		driver.findElement(By.cssSelector("textarea[name='bill_street']")).sendKeys("C-262 avas vikas");
		driver.findElement(By.id("bill_city")).sendKeys("rampur");
		Thread.sleep(1000);
		driver.findElement(By.id("bill_state")).sendKeys("Uttar Pradesh");
		Thread.sleep(1000);
		driver.findElement(By.id("bill_code")).sendKeys("244901");
		Thread.sleep(1000);
		driver.findElement(By.id("bill_country")).sendKeys("INDIA");
		Thread.sleep(1000);
		
		
		
		driver.findElement(By.cssSelector("input[onclick=\'return copyAddressRight(EditView)\']")).click();
		
		
		
		
	Thread.sleep(5000);
		
		
		
		
		
		
		//to save details of organizations 
		
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		Thread.sleep(5000);
		
		

driver.quit();


		
		
	}

}
