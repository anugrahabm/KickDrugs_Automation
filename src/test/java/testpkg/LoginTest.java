package testpkg;

import org.testng.annotations.Test;

import basepkg.Basecls;
import pagepkg.LoginPage;

public class LoginTest extends Basecls{

	@Test
	public void test()
	{
		LoginPage ob=new LoginPage(driver);
		ob.setvalues("anugrahabm267@gmail.com", "anugraha@123");
		ob.login();
				
	}
	
	
	
	
	
	
	
	
	
	
}
