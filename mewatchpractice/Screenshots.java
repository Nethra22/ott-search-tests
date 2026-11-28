package mewatchpractice;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.apache.commons.io.FileUtils;   // see note below
import java.io.File;
import java.io.IOException;

public class Screenshots {
	

	    public static void main(String[] args) throws IOException
	    {
	        WebDriver driver = new ChromeDriver();
	        driver.get("https://the-internet.herokuapp.com/hovers");

	        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
	        FileUtils.copyFile(src, new File("screenshots/hovers.png"));

	        driver.quit();
	    }
	}