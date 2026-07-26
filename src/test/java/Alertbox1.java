import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Alertbox1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		Thread.sleep(9000);
		driver.get("https://logicnextgen.com/projects/AutomationTestingPractice/alerts.php");
		driver.manage().window().maximize();
		driver.findElement(By.id("SimpleAlerts1")).click();
		Alert alert1 = driver.switchTo().alert();
		Thread.sleep(9000);
		alert1.accept();
		driver.findElement(By.id("ConfirmBox1")).click();
		Alert alert2 = driver.switchTo().alert();
		Thread.sleep(9000);
		alert2.accept();
		

	}

}
