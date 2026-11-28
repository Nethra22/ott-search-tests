package mewatchpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
             WebDriver driver=new ChromeDriver();
             driver.get("https://the-internet.herokuapp.com/login");
             
            WebElement ele=driver.findElement(By.id("username"));
            System.out.println(ele);
            
            WebElement ele2=driver.findElement(By.id("password"));
            System.out.println(ele2);
           
            WebElement  ele3=driver.findElement(By.className("radius"));
            System.out.println(ele3);
            
             WebElement ele4=driver.findElement(By.cssSelector("button"));
             System.out.println(ele4);
 
             ele.sendKeys("nethra");
            ele.clear();    
             ele.sendKeys("tomsmith");
             ele2.sendKeys("SuperSecretPassword!");
             
             ele4.click();
             
             String msg = driver.findElement(By.id("flash")).getText();
             System.out.println(msg);
             
	}

}
