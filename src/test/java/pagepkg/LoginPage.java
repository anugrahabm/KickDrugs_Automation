package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"root\"]/div/div[1]/div[2]/div/form/div[1]/input")
	WebElement mailid;
	
	@FindBy(xpath="//*[@id=\"root\"]/div/div[1]/div[2]/div/form/div[2]/input")
	WebElement pswd;
	
	@FindBy(xpath="//*[@id=\"root\"]/div/div[1]/div[2]/div/form/button")
	WebElement loginbutton;
	
	
	public LoginPage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setvalues(String id,String pass)
	{
		mailid.sendKeys(id);
		pswd.sendKeys(pass);
	}
	
	public void login()
	{
		loginbutton.click();
	}
	
	
	
	
	
	
	
	

}
