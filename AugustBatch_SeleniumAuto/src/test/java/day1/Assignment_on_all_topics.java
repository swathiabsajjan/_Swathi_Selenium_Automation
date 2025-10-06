package day1;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Assignment_on_all_topics 
{

	public static void main(String[] args) throws InterruptedException 
	{
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("//a[@href='/login']")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@name='Email']")).sendKeys("swathi4568@gmail.com");
		driver.findElement(By.xpath("//input[@name='Password']")).sendKeys("123456");
		
		driver.findElement(By.xpath("//input[@value='Log in']")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//a[@href='/computers']")).click();
		Thread.sleep(5000);
		
		WebElement desktopsLink = driver.findElement(By.linkText("Desktops"));
		desktopsLink.click();
		
		/*driver.findElement(By.xpath("//div[@class='top-menu-triangle active']")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//ul[@class='sublist firstLevel']//li/a[text()='Option 2']")).click();
		Thread.sleep(5000);*/
		
		
		/*driver.findElement(By.xpath("//ul[@class='sublist firstLevel']")).click();
		Thread.sleep(5000); */
		
		/*driver.findElement(By.xpath("//a[@href='/desktops']")).click();
		Thread.sleep(5000);*/
		
		// By pixel
		JavascriptExecutor js = (JavascriptExecutor)driver;
		// js.executeScript("window.scrollBy(0,500)","");
		
		//till the bottom of the page
		// js.executeScript("window.scrollBy(0,document.body.scrollHeight)");
		
		// till the element
		
		WebElement ele = driver.findElement(By.xpath("//div[@class='product-grid']"));
		js.executeScript("arguments[0].scrollIntoView();", ele);
		Thread.sleep(5000);
				
		driver.findElement(By.xpath("//input[@onclick=\"AjaxCart.addproducttocart_catalog('/addproducttocart/catalog/72/1/1    ');return false;\"]")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@id='add-to-cart-button-72']")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.linkText("Shopping cart")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@id='termsofservice']")).click();
		Thread.sleep(5000);
		
		driver.findElement(By.id("checkout")).click();
		Thread.sleep(5000); 
		
		driver.findElement(By.id("BillingNewAddress_Company")).sendKeys("BT");
		
		WebElement country = driver.findElement(By.id("BillingNewAddress_CountryId"));
		Select country_option = new Select(country);
		country_option.selectByValue("41");
		
		driver.findElement(By.id("BillingNewAddress_City")).sendKeys("Bangalore"); 
		
		driver.findElement(By.id("BillingNewAddress_Address1")).sendKeys("Vijayanagar"); 
		
		driver.findElement(By.id("BillingNewAddress_Address2")).sendKeys("Attiguppe"); 
		
		driver.findElement(By.id("BillingNewAddress_ZipPostalCode")).sendKeys("560040"); 
		 
		driver.findElement(By.id("BillingNewAddress_PhoneNumber")).sendKeys("9739315660"); 
		
		driver.findElement(By.id("BillingNewAddress_FaxNumber")).sendKeys("56004032424");
		
		driver.findElement(By.xpath("//div[@id='billing-buttons-container']")).click(); 
		
		driver.findElement(By.id("PickUpInStore")).click();  
				
		driver.findElement(By.xpath("//input[@onclick='Shipping.save()']")).click();  
		
		driver.findElement(By.xpath("//input[@onclick='PaymentMethod.save()']")).click(); 
		
		driver.findElement(By.xpath("//input[@onclick='PaymentInfo.save()']")).click(); 
		
		driver.findElement(By.xpath("//input[@onclick='ConfirmOrder.save()']")).click();
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		File targetfile = new File("C:\\Users\\karth\\eclipse-workspace\\AugustBatch_SeleniumAuto\\Screenshot\\products.png");
		sourcefile.renameTo(targetfile);
		Thread.sleep(5000);
		//driver.quit();
	}

}
