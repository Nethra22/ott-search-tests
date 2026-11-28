package mewatchpractice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ifrrames {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/iframe");
		
		driver.switchTo().frame(driver.findElement(By.tagName("iframe")));
		
		WebElement editor = driver.findElement(By.id("tinymce"));
        System.out.println("Before: " + editor.getText());
        editor.clear();
        editor.sendKeys("Hello Selenium");
        System.out.println("After: " + editor.getText());
        
        driver.switchTo().defaultContent();

        // Now you can use the main page again
        System.out.println(driver.findElement(By.tagName("h3")).getText());

        driver.quit();

	}

}
