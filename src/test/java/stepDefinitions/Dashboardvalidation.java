package stepDefinitions;

import com.velocityEcom.driverfactory.DriverFactory;
import com.velocityEcom.pages.EcomLoginPage;
import io.cucumber.java.en.*;
import org.testng.Assert;

public class Dashboardvalidation {
    EcomLoginPage ecomLoginPage = new EcomLoginPage(DriverFactory.getDriver());

    @Given("user clicks on admin button of VelocityEcom application")
    public void user_clicks_on_admin_button_of_velocity_ecom_application() {
        ecomLoginPage.clickOnAdminButton();
    }

    @When("user enters userName as {string} on VelocityEcom application")
    public void user_enters_user_name_as_on_velocity_ecom_application(String username) {
        ecomLoginPage.enterUserName(username);
    }

    @When("user enters password as {string} on VelocityEcom application")
    public void user_enters_password_as_on_velocity_ecom_application(String password) throws InterruptedException {
        ecomLoginPage.enterPassword(password);
    }

    @When("user clicks on access dashboard button on VelocityEcom application")
    public void user_clicks_on_access_dashboard_button_on_velocity_ecom_application() throws InterruptedException {
        ecomLoginPage.clickOnAccessDashBoardButton();
        Assert.fail();
    }

    @Then("user navigates to dashboard and validate details")
    public void user_navigates_to_dashboard_and_validate_details() {


    }
}
