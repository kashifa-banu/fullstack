package utilSteps;

import io.cucumber.java.en.Given;

public class FileUtilsK {

    public void uploadFile(){
        System.out.println("uploaded your file");
    }

    @Given("user launch myntra site in login module")
    public void user_launch_myntra_site() {
        // Write code here that turns the phrase above into concrete actions
        // logger.info("constructor");
        System.out.println("launch");

    }
}
