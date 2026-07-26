import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class MetasysPayroll {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://stage-hirereq.metasysinc.com/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.xpath("//input[@placeholder='Email']")).sendKeys("test.client@yopmail.com");
		driver.findElement(By.xpath("//input[@placeholder='Password']")).sendKeys("rel@12345!");
		driver.findElement(By.xpath("//button[normalize-space()='Login']")).click();

	}

}
