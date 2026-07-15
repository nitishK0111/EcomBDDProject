package study.stepDefinitions1;

import io.cucumber.java.en.*;
import org.testng.Reporter;

public class VelocityEcomLogin {
    @Given("user is on ecom login page")
    public void user_is_on_ecom_login_page() {
        Reporter.log("user is landed on login page", true);
    }

    @When("user clicks on admin button")
    public void user_clicks_on_admin_button() {
        Reporter.log("user clicks on admin button", true);
    }

    @When("user enters userName as {string}")
    public void user_enters_user_name_as(String username) {
        Reporter.log("user enters userName as " + username, true);
    }

    @When("user enters password as {string}")
    public void user_enters_password_as(String password) {
        Reporter.log("user enters password as " + password, true);
    }

    @When("user clicks on access dashboard")
    public void user_clicks_on_access_dashboard() {
        Reporter.log("user clicks on access dashboard", true);
    }

    @Then("user navigates to dashboard page")
    public void user_navigates_to_dashboard_page() {
        Reporter.log("user navigates to dashboard page", true);
    }

    @When("user clicks on customer button")
    public void userClicksOnCustomerButton() {
        Reporter.log("user clicks on customer button", true);
    }

    @And("user clicks on access products")
    public void userClicksOnAccessProducts() {
        // Write code here that turns the phrase above into concrete actions
        Reporter.log("user clicks on access products", true);
    }

    @Then("user navigates to product list")
    public void userNavigatesToProductList() {
        Reporter.log("user navigates to product list", true);
    }


}
