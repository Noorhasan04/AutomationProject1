import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AutomationTestingPracticeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		driver.findElement(By.id("name")).sendKeys("Noor Hasan");
		driver.findElement(By.id("email")).sendKeys("md.noor1987@gmail.com");
		driver.findElement(By.id("phone")).sendKeys("9971390186");
		driver.findElement(By.id("textarea")).sendKeys("V-33, Sector-12 Noida");
		driver.findElement(By.id("male")).click();
		driver.findElement(By.id("sunday")).click();
		driver.findElement(By.id("monday")).click();
		driver.findElement(By.id("tuesday")).click();
		driver.findElement(By.id("wednesday")).click();
		driver.findElement(By.id("thursday")).click();
		driver.findElement(By.id("friday")).click();
		driver.findElement(By.id("saturday")).click();
	}

}
