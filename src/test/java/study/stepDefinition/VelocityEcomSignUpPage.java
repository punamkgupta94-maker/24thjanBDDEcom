package study.stepDefinition;

import io.cucumber.java.en.*;
import org.testng.Reporter;

import java.util.List;

public class VelocityEcomSignUpPage {

    @Given("user is on signup page")
    public void user_is_on_signup_page() {
        Reporter.log("user is on signup page", true);
    }

    @When("user enters resgistration details and clicks sign up button")
    public void user_enters_resgistration_details_and_clicks_sign_up_button(io.cucumber.datatable.DataTable dataTable) {
        Reporter.log("=================================================",true);
        List<List<String>> users = dataTable.asLists();
        System.out.println(users);

        String data = users.get(2).get(2);
        System.out.println("data is "+data);
        

    }

    @Then("user registration should successfully done")
    public void user_registration_should_successfully_done() {
    Reporter.log("user registration should successfully done", true);
    }

}
