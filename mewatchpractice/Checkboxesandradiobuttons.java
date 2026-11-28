package mewatchpractice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Checkboxesandradiobuttons {

	public static void main(String[] args) {
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/checkboxes");
		
		List<WebElement> boxes = driver.findElements(By.cssSelector("input[type='checkbox']"));
		WebElement first = driver.findElement(By.xpath("(//input[@type='checkbox'])[1]"));		
		WebElement second = driver.findElement(By.xpath("(//input[@type='checkbox'])[2]"));
		
		
		first.click();
		second.click();
		
		System.out.println("First: " + first.isSelected());
		System.out.println("Second: " + second.isSelected());
		
		
		
	}
}
