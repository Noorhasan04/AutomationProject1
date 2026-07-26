import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class P2TextBox {

	public static void main(String[] args) {
		//System.out.println("Noor");
				WebDriverManager.chromedriver().setup();
				WebDriver driver = new ChromeDriver();
				driver.get("https://tutorialsninja.com/demo/index.php?route=account/register");
				driver.manage().window().maximize();
				driver.findElement(By.id("input-firstname")).sendKeys("noor");
				driver.findElement(By.id("input-lastname")).sendKeys("hasan");
				driver.findElement(By.id("input-email")).sendKeys("md.noor1987@gmail.com");
				driver.findElement(By.id("input-telephone")).sendKeys("9971390186");
				driver.findElement(By.id("input-password")).sendKeys("Noor@123");
				driver.findElement(By.id("input-confirm")).sendKeys("Noor@123");
			}

}
