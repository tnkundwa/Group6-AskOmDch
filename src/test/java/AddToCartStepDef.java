import io.cucumber.java.PendingException;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddToCartStepDef {


    @When("I add a {string} to the cart")
    public void iAddAToTheCart(String arg0) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }

    @Then("I should see {int} {string} in the cart")
    public void iShouldSeeInTheCart(int arg0, String arg1) {
        // Write code here that turns the phrase above into concrete actions
        throw new PendingException();
    }
}
