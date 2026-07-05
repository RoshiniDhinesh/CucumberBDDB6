package stepdefinitions;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.example.pageobjects.LoginPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LoginStepDefinitions {
    WebDriver driver = new ChromeDriver();
    LoginPage loginpage = new LoginPage(driver);

    @Given("user is on login page")
    public void user_is_on_login_page() {
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
        driver.get("https://www.saucedemo.com/");
    }
    @When("user enters valid {string} and {string}")
    public void user_enters_valid_username_and_password(String username, String password) {
        loginpage.enterUsername(username);
        loginpage.enterPassword(password);
    }

    @And("clicks on login button")
    public void clicks_on_login_button() {
        loginpage.clickLogin();
    }
    @Then("user should be navigated to the home page")
    public void user_should_be_navigated_to_the_home_page() {
        boolean ispresent = loginpage.isProductDisplayed();
        Assert.assertTrue(ispresent, "login unsuccessful");
    }
    @And("close the browser")
    public void close_the_browser() {
        driver.quit();
    }
}
