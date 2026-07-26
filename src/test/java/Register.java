import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Register {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/newtours/register.php");
		driver.manage().window().maximize();
		driver.findElement(By.name("firstName")).sendKeys("Noor");
		driver.findElement(By.name("lastName")).sendKeys("Hasan");
		driver.findElement(By.name("phone")).sendKeys("9971390186");
		driver.findElement(By.id("userName")).sendKeys("md.noor1987@gmail.com");
		driver.findElement(By.name("address1")).sendKeys("V-33, Sector -12 Noida");
		driver.findElement(By.name("city")).sendKeys("Noida");
		driver.findElement(By.name("state")).sendKeys("U.P");
		driver.findElement(By.name("postalCode")).sendKeys("201301");
		Select select = new Select(driver.findElement(By.name("country")));
		select.selectByVisibleText("INDIA");
		select.selectByVisibleText("GUAM");
		driver.findElement(By.id("email")).sendKeys("md.noor1987@gmail.com");
		driver.findElement(By.name("password")).sendKeys("Noor@123");
		driver.findElement(By.name("confirmPassword")).sendKeys("Noor@123");
		driver.findElement(By.name("submit")).click();

	}

}
