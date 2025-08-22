package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Basecls;
import pagepkg.DashboardPage;

public class DashboardTest extends Basecls {

	@Test
	public void test1()
	{
		DashboardPage ob1 =new DashboardPage(driver);
		Assert.assertTrue(ob1.isprintbttnDisplayed(), "print button not find");
	}
}
