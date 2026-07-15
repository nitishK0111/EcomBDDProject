package study.stepDefinitions1;

import io.cucumber.java.en.*;
import org.testng.Reporter;

import java.util.List;
import java.util.Map;

public class VelocityEcomSignUp {
    @Given("user is on signup page")
    public void user_is_on_signup_page() {
        Reporter.log("user is on signup page", true);
    }

    @When("user enters registration details and clicks sign up button")
    public void user_enters_registration_details_and_clicks_sign_up_button(io.cucumber.datatable.DataTable dataTable) {
        Reporter.log("=============as Lists=================",true);
        List<List<String>> users = dataTable.asLists();
        System.out.println(users);

       String data = users.get(2).get(2);
        System.out.println("data is "+data);

        List<String> emails = users.get(2);
        String user2Email = emails.get(2);
        Reporter.log("user2 email is "+user2Email, true);
        Reporter.log("=====================",true);

        List<String> lastNames = users.get(1);
        String user1LastName = lastNames.get(1);
        Reporter.log("last name for user 1 "+user1LastName, true);
        Reporter.log("=====================",true);
        String user1FirstName = users.get(1).get(0);
        Reporter.log("first name name for user 1 "+user1FirstName, true);
        Reporter.log("====================================",true);
        Reporter.log("=============as Maps=================",true);
        List<Map<String, String>> userDetails = dataTable.asMaps();

        String user1FirstNameMap = userDetails.get(0).get("FirstName");
        Reporter.log("user1FirstName "+user1FirstNameMap,true );
        Reporter.log("====================================",true);

        String user3FirstNameMap = userDetails.get(2).get("FirstName");
        Reporter.log("user3FirstNameMap "+user3FirstNameMap,true );




    }

    @Then("user registration should successful done")
    public void user_registration_should_successful_done() {
        Reporter.log("user registration successful done", true);
    }

}
