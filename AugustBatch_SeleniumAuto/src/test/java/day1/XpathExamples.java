package day1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathExamples 
{

	public static void main(String[] args) 
	{
		// absolute xpath (Full xpath)
		// Starts with / (Represents root) //Don't use attributes // traverse each node until the element
		
		// Relative xpath (Partial xpath)
		// Starts with // , work with attributes // jumps directly to the element
		// //tagname[attribute="value"]. here if we don't find the tagname we just put like //*[attribute="value"]
		
		
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://demowebshop.tricentis.com/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//input[@id='small-searchterms']")).sendKeys("Mobiles");
		driver.findElement(By.xpath("//input[@value='Search']")).click(); 
		
	}

}

// https://chromewebstore.google.com/detail/selectorshub/ndgimibanhlabgdgjcpbbndiehljcpfh
