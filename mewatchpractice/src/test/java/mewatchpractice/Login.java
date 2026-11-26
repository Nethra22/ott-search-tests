package mewatchpractice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
public class Login {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
           WebDriver driver=new ChromeDriver();
           driver.get("https://www.google.com");
         
           System.out.println(driver.getTitle());
           System.out.println(driver.getCurrentUrl());
           
           driver.navigate().back();//backward
           System.out.println("After back: " + driver.getTitle());      // example.com

           driver.navigate().forward();//forward
           System.out.println("After forward: " + driver.getTitle());   // wikipedia

           driver.navigate().refresh();//refresh
           System.out.println("After refresh: " + driver.getCurrentUrl());

           driver.quit();
	}

}
