package study.stepDefinition;

import io.cucumber.java.en.*;
import org.testng.Reporter;

public class VelocityEcomLogin {
    @Given("user is on login page")
    public void user_is_on_login_page() {
        Reporter.log("user is on login page",true);
    }
    @When("user clicks on admin button")
    public void user_clicks_on_admin_button() {
        Reporter.log("user clicks on admin button",true);
    }
    @When("user enters username as {string}")
    public void user_enters_username_as(String username) {
        Reporter.log("user enters username as"+username,true);
    }
    @When("user enters password as {string}")
    public void user_enters_password_as(String password) {
        Reporter.log("user enters password as"+password,true);
    }
    @When("user clicks on access dashboard button")
    public void user_clicks_on_access_dashboard_button() {
        Reporter.log("user clicks on access dashboard button",true);
    }
    @Then("user should navigate to access dashboard page")
    public void user_should_navigate_to_access_dashboard_page() {
        Reporter.log("user should navigate to access dashboard page",true);
    }
}


