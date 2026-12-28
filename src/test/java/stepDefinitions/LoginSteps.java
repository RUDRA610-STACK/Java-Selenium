package stepDefinitions;

import org.openqa.selenium.WebDriver;
import hooks.BrowserManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.LoginPage;

public class LoginSteps {
	WebDriver driver=BrowserManager.driver;
	LoginPage loginpage;
	@Given("user navigate to loginpage")
	public void user_navigate_to_loginpage() {
		// Write code here that turns the phrase above into concrete actions
		driver.manage().window().maximize();
		driver.get("https://parabank.parasoft.com/parabank/index.htm");
	}

	@When("user enter credentials")
	public void user_enter_credentials() {
	    // Write code here that turns the phrase above into concrete actions
		loginpage=new LoginPage(driver);
		loginpage.enterCrdentials("mukesh2@gmail.com", "admin@123");
	}

	@And("press login button")
	public void press_login_button() {
	    // Write code here that turns the phrase above into concrete actions
		loginpage.clickLogin();
	}

	@Then("user is on homepage")
	public void user_is_on_homepage() {
	    // Write code here that turns the phrase above into concrete actions
		System.out.println("Logged in ");
		driver.quit();	}

}
