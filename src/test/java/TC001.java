import org.testng.annotations.Test;

public class TC001 {
	
	
	@Test(priority = 2)
	public void Login()
	{
		System.out.println("Login");
		
	}
	
	@Test(priority = 1)
	public void Register()
	{
		System.out.println("Register");
		
	}
	
	@Test(priority = 3)
	public void Dashboard()
	{
		System.out.println("Dashboard");
		
	}
}
