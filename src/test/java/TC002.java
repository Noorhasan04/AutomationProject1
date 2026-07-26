import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class TC002 {
	
	@BeforeMethod
	public void BrowserLaunch()
	{
		System.out.println("Browser Launch");
		
	}
	

	@Test
	public void Login()
	{
		System.out.println("Login");
		
	}
	
	@Test
	public void Register()
	{
		System.out.println("Register");
		
	}
	

}
