import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Form1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		

		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.tutorialspoint.com/selenium/practice/text-box.php");
		driver.manage().window().maximize();
		driver.findElement(By.id("fullname")).sendKeys("Noor Hasan");
		driver.findElement(By.id("email")).sendKeys("md.noor1987@gmail.com");
		driver.findElement(By.id("address")).sendKeys("V-33, Sector-12, Noida");
		driver.findElement(By.id("password")).sendKeys("Noor@123");


	}

}
