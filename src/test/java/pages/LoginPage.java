package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	@FindBy(name="username")
	private WebElement txt_username;
	@FindBy(name="password")
	private WebElement txt_password;
	@FindBy(xpath="//input[@type='submit']")
	private WebElement btn_login;
	WebDriver driver;
	public LoginPage(WebDriver driver){
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public void enterCrdentials(String username, String password) {
		txt_username.sendKeys(username);
		txt_password.sendKeys(password);
	}
	public void clickLogin() {
		btn_login.click();
	}
}
