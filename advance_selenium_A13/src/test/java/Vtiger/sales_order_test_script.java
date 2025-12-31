package Vtiger;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class sales_order_test_script {
	
	public static void main(String[] args) throws InterruptedException, IOException {
	
		
		FileInputStream fis=new FileInputStream("./src/test/resources/commondata.properties");
		Properties pobj=new Properties();
		pobj.load(fis);
		String USERNAME=pobj.getProperty("uname");
		String PASSWORD=pobj.getProperty("pwd");
		String BROWSER=pobj.getProperty("browser");
		String URL=pobj.getProperty("url");
		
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
	
		driver.get(URL);
		
		
		//to login into VTIGER
		driver.findElement(By.name("user_name")).sendKeys(USERNAME);
		Thread.sleep(2000);
		driver.findElement(By.name("user_password")).sendKeys(PASSWORD);
		Thread.sleep(2000);
		driver.findElement(By.id("submitButton")).click();
		Thread.sleep(8000);
		
		
		//to move to more and select sales order 
		WebElement more =driver.findElement(By.partialLinkText("More"));
		Actions act=new Actions(driver);
		act.moveToElement(more).build().perform();
		
		
		driver.findElement(By.name("Sales Order")).click();
		
		
		//To create new sales order
		
		
		driver.findElement(By.cssSelector("img[title='Create Sales Order...']")).click();
		driver.findElement(By.name("subject")).sendKeys("Website Development Services");
		driver.findElement(By.id("customerno")).sendKeys("CUST-2025-014");
		driver.findElement(By.id("vtiger_purchaseorder")).sendKeys("PO-2025-5558");
		driver.findElement(By.id("jscal_field_duedate")).sendKeys("2026-01-24");
		WebElement carrierDD=driver.findElement(By.name("carrier"));
		Select sel=new Select(carrierDD);
		sel.selectByVisibleText("DHL");
		WebElement statusDD=driver.findElement(By.name("sostatus"));
		
		Select selsts=new Select(statusDD);
		selsts.selectByValue("Approved");
		driver.findElement(By.id("exciseduty")).sendKeys("5");
		
		//to fill organization details
		
		String PID=driver.getWindowHandle();
		
		System.out.println("parent window"+PID);
		driver.findElement(By.xpath("//img[contains(@onclick,'Accounts')]")).click();
		
		
		
		Set<String> IDs=driver.getWindowHandles();
		
		String g = null;
		for (String i : IDs) {
			
			System.out.println("child"+i);
			
			if (!i.equals(PID)) {
				g=i;
				break;
			} 
				
			
			
		}
		
		
		Thread.sleep(3000);
		driver.switchTo().window(g);
		
		
		Thread.sleep(10000);
		
		
		
		driver.findElement(By.xpath("//a[contains(@onclick,'Altrek infotech')]")).click();
		Thread.sleep(4000);
		
		Alert ale=driver.switchTo().alert();
		ale.accept();
		//driver.findElement(By.id("1")).click();
		//driver.close();
		
		Thread.sleep(3000);
		
		driver.switchTo().window(PID);
		
		
		Thread.sleep(2000);
		
		
		
		
		
		
		
		
		
		
		
		//Enter Billing Address
	/*	

		driver.findElement(By.name("bill_street")).sendKeys("C-262 avas vikas");
		driver.findElement(By.id("bill_city")).sendKeys("rampur");
		Thread.sleep(1000);
		driver.findElement(By.id("bill_state")).sendKeys("Uttar Pradesh");
		Thread.sleep(1000);
		driver.findElement(By.id("bill_code")).sendKeys("244901");
		Thread.sleep(1000);
		driver.findElement(By.id("bill_country")).sendKeys("INDIA");
		Thread.sleep(1000);
		
	*/	
		
		//driver.findElement(By.cssSelector("input[onclick=return copyAddressRight(EditView)']")).click();
	
		
		//ENTER PRODUCT DETAILS FROM DIFFERENT WINDOW  
		
		
		String parentID =driver.getWindowHandle();
	
		
		
		
		driver.findElement(By.id("searchIcon1")).click();
		Set<String> CIDs=driver.getWindowHandles();
		
		
		
		for (String i : CIDs) {
			
			if (!i.equals(parentID)) {
				
				g=i;
				break;
				
				
			}
		}
		
		driver.switchTo().window(g);
		driver.findElement(By.id("popup_product_8")).click();
		
		Thread.sleep(2000);
		//driver.close();
		driver.switchTo().window(parentID);
		//----------------------------------------------------
		
		driver.findElement(By.id("qty1")).sendKeys("2");
		driver.findElement(By.xpath("//input[@class='crmbutton small save']")).click();
		Thread.sleep(5000);
		
		
		driver.quit();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
