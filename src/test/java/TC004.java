import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC004 {
	
	WebDriver driver;
	
	@BeforeMethod
	public void BrowserLaunch()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		System.out.println("Browser Launch");
		
	}
	

	@Test
	public void Login()
	{
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/login&language=en-gb");
		System.out.println("Login");
		
	}
	
	@Test
	public void Register()
	{
		driver.get("https://logicnextgen.com/projects/logiccart/upload/index.php?route=account/register&language=en-gb");
		System.out.println("Register");
		
	}
	

}



