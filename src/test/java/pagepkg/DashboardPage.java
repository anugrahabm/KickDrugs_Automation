package pagepkg;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DashboardPage {
	
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"root\"]/div/aside/div[1]/nav/a[1]")
	WebElement printbttn;
	
	public DashboardPage(WebDriver driver)
	{
	this.driver =driver;
	PageFactory.initElements(driver, this);
	}
	
	

	public boolean isprintbttnDisplayed() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
	    wait.until(ExpectedConditions.visibilityOf(printbttn));
		return printbttn.isDisplayed();
	}
}
