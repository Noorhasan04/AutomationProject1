import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginRegister {

			// TODO Auto-generated method stub
		
		public static void main(String[] args) throws InterruptedException {
			WebDriverManager.chromedriver().setup();
			WebDriver driver = new ChromeDriver();
			driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/register&language=en-gb");
			driver.manage().window().maximize();
			driver.findElement(By.id("input-firstname")).sendKeys("Noor");
			driver.findElement(By.id("input-lastname")).sendKeys("Hasan");
			driver.findElement(By.id("input-email")).sendKeys("testing@yopmail.com");
			driver.findElement(By.id("input-telephone")).sendKeys("9971390186");
			driver.findElement(By.id("input-password")).sendKeys("Noor@123");
			Thread.sleep(5000);
			driver.findElement(By.id("newsletter-yes")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("k_kapoor_check_box")).click();
			Thread.sleep(5000);
			driver.findElement(By.id("k_kapoor_developer_button")).click();
			driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/login&language=en-gb");
			driver.manage().window().maximize();
			driver.findElement(By.id("input-email")).sendKeys("testing@yopmail.com");
			driver.findElement(By.id("input-password")).sendKeys("Noor@123");
			Thread.sleep(5000);
			driver.findElement(By.id("login_button_kapoor1")).click();
		}
		
		

	}


