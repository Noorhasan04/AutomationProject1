import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioButton {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
		driver.findElement(By.id("vfb-7-1")).click();
		driver.findElement(By.id("vfb-7-2")).click();
		driver.findElement(By.id("vfb-7-3")).click();

	}

}
