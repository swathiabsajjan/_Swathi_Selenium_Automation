package day1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertExamples {

	public static void main(String[] args) throws InterruptedException
	{
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		driver.manage().window().maximize();
		
		//1. Simple Alert Displays a message with an OK button.
		driver.findElement(By.xpath("//button[@onclick='jsAlert()']")).click();
		Alert myalert = driver.switchTo().alert(); // Alert is a predefined class
		myalert.accept();
		Thread.sleep(10000);
		
		//2. Confirm Alert by click Yes or No. Asks the user to confirm or cancel an action.
		driver.findElement(By.xpath("//button[@onclick='jsConfirm()']")).click();
		myalert.dismiss();
		Thread.sleep(10000);
		
		//3.Prompt Alert by passing the value. Asks the user to enter input before proceeding.
		driver.findElement(By.xpath("//button[@onclick='jsPrompt()']")).click();
		myalert.sendKeys("Rishaan");
		myalert.accept();
		Thread.sleep(10000);
		
		
	}

}
