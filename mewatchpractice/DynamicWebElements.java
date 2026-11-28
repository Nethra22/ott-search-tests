package mewatchpractice;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByCssSelector;
import org.openqa.selenium.By.ByTagName;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicWebElements {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		WebDriver driver = new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/dynamic_loading");

		// ---- Example 1 ----
		driver.findElement(By.linkText("Example 1: Element on page that is hidden")).click();
		driver.findElement(By.tagName("button")).click();

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		String text1 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish"))).getText();
		System.out.println("Example 1: " + text1);

		// ---- go back to the index page ----
		driver.navigate().back();

		// ---- Example 2 ----
		driver.findElement(By.linkText("Example 2: Element rendered after the fact")).click();
		driver.findElement(By.tagName("button")).click();

		String text2 = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("finish"))).getText();
		System.out.println("Example 2: " + text2);

		driver.quit();
	}
}
