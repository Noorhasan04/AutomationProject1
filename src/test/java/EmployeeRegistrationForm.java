import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class EmployeeRegistrationForm {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/register.php");
		driver.manage().window().maximize();
		driver.findElement(By.id("firstName")).sendKeys("Noor");
		driver.findElement(By.id("lastName")).sendKeys("Hasan");
		driver.findElement(By.id("username")).sendKeys("Noor@123");
		driver.findElement(By.id("email")).sendKeys("md.noor1987@gmail.com");
		driver.findElement(By.id("address")).sendKeys("V-33,Secgtor-12,Noida");
		driver.findElement(By.id("address2")).sendKeys("U.P(Gautam Buddah Nagar)");
		Select select = new Select(driver.findElement(By.id("country")));
		Thread.sleep(5000);
		select.selectByVisibleText("INDIA");
		Thread.sleep(5000);
		select.selectByVisibleText("BELGIUM");
		Thread.sleep(5000);
		select.selectByVisibleText("BHUTAN");
		Thread.sleep(5000);
		select.selectByVisibleText("IRAN");
		Thread.sleep(5000);
		select.selectByVisibleText("JAPAN");		
		Select select1 = new Select(driver.findElement(By.id("state")));
		select1.selectByVisibleText("Assam");
		Thread.sleep(5000);
		select1.selectByVisibleText("Kerala");
		Thread.sleep(5000);
		select1.selectByVisibleText("Manipur");
		Thread.sleep(5000);
		select1.selectByVisibleText("Bihar");
		Thread.sleep(5000);
		select1.selectByVisibleText("Goa");
		Thread.sleep(5000);
		driver.findElement(By.id("zip")).sendKeys("201301");
		Thread.sleep(5000);
		driver.findElement(By.id("ShippingAddressKapoor1")).click();
		Thread.sleep(5000);
		driver.findElement(By.id("BillingAddressKapoor2")).click();
		driver.findElement(By.id("Creditcard1")).click();
		driver.findElement(By.id("Debitcard1")).click();
		driver.findElement(By.id("Paypal1")).click();
		driver.findElement(By.id("cc-name")).sendKeys("NOOR HASAN");
		driver.findElement(By.id("cc-number")).sendKeys("123456789898");
		driver.findElement(By.id("cc-expiration")).sendKeys("04/35");
		driver.findElement(By.id("cc-cvv")).sendKeys("123");
		Thread.sleep(5000);
		driver.findElement(By.id("Checkout1")).click();
		
		
		

	}

}
