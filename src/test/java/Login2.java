import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Login2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/login&language=en-gb");
		driver.manage().window().maximize();
		driver.findElement(By.id("input-email")).sendKeys("md.noor1987@gmail.com");
		driver.findElement(By.id("input-password")).sendKeys("Noor@123");
		Thread.sleep(5000);
		driver.findElement(By.id("login_button_kapoor1")).click();
		
		

	}

}
