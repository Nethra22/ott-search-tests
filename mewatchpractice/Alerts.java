package mewatchpractice;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alerts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/javascript_alerts");
		
		 driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();
	        Alert alert = driver.switchTo().alert();
	        System.out.println(alert.getText());   // the message in the popup
	        alert.accept();                        // click OK

	        driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();
	        Alert alert2 = driver.switchTo().alert();
	        System.out.println(alert.getText());  
	        alert.accept();
	}
}


