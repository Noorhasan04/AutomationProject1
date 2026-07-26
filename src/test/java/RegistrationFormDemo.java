import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class RegistrationFormDemo {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demoqa.com/automation-practice-form");
		driver.manage().window().maximize();
		driver.findElement(By.id("firstName")).sendKeys("Noor");
		driver.findElement(By.id("lastName")).sendKeys("Hasan");
		driver.findElement(By.id("userEmail")).sendKeys("md.noor1987@gmail.com");
		driver.findElement(By.id("gender-radio-1")).click();
		driver.findElement(By.id("userNumber")).sendKeys("9971390186");
		Thread.sleep(5000);
		driver.findElement(By.id("hobbies-checkbox-1")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("hobbies-checkbox-2")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("hobbies-checkbox-3")).click();
		

	}

}
