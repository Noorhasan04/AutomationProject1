import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class PracticeForm1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/practice-form-1.php");
		driver.manage().window().maximize();
		driver.findElement(By.id("validationCustom01")).clear();
		driver.findElement(By.id("validationCustom01")).sendKeys("Noor");
		driver.findElement(By.id("validationCustom02")).clear();
		driver.findElement(By.id("validationCustom02")).sendKeys("Hasan");
		driver.findElement(By.id("validationCustomUsername")).sendKeys("md.noor1987@gmail.com");
		driver.findElement(By.id("validationCustom03")).sendKeys("Noida");
		Select select = new Select(driver.findElement(By.id("validationCustom04")));
		select.selectByVisibleText("Goa");
		driver.findElement(By.id("validationCustom05")).sendKeys("201301");
		driver.findElement(By.id("invalidCheck")).click();
		driver.findElement(By.id("kkapoor1")).click();
	}
	

}
