package mewatchpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class TheSelectclass {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		 WebDriver driver=new ChromeDriver();
		 driver.get("https://the-internet.herokuapp.com/dropdown");
		 
		 WebElement dropdown = driver.findElement(By.id("dropdown"));
	        Select select = new Select(dropdown);
	        
	        select.selectByVisibleText("Option 1");
	        System.out.println("Selected: " + select.getFirstSelectedOption().getText());
	        Thread.sleep(2000);   // wait 2 seconds so you can see it

	        // Switch to Option 2
	        select.selectByVisibleText("Option 2");
	        System.out.println("Selected: " + select.getFirstSelectedOption().getText());
	        Thread.sleep(2000);

	        // Switch back to Option 1
	        select.selectByValue("1");
	        System.out.println("Selected: " + select.getFirstSelectedOption().getText());
	        Thread.sleep(2000);

	        driver.quit();
	    }
	}

	     
	        
