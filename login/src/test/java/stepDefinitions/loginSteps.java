package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;


import java.io.Console;

public class loginSteps {

    Logger logger = LogManager.getLogger(Console.class);

    public loginSteps(){

    }
    @Given("user launch myntra site")
    public void user_launch_myntra_site() {
        // Write code here that turns the phrase above into concrete actions
        logger.info("constructor");
        System.out.println("launch");

    }
    @When("clicked on login")
    public void clicked_on_login() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("login");
    }
    @Then("Login screen displays")
    public void login_screen_displays() {
        // Write code here that turns the phrase above into concrete actions
        System.out.println("screen");
    }

}
