package edu.andryxx.BDD.steps;

import edu.andryxx.BDD.SharedTestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

import java.io.IOException;

public class InputStepDefs {

    private final SharedTestContext context = new SharedTestContext();

    public InputStepDefs() throws IOException {
    }


    @Given("I select data input option")
    public void iSelectDataInputOption() throws IOException, InterruptedException {
        waitForOutputContains("Enter a number:");
        context.pipedOutputStream.write("2\n".getBytes());
        context.pipedOutputStream.flush();
    }

    @Given("I select console input option")
    public void iSelectConsoleInputOption() throws InterruptedException, IOException {
        waitForOutputContains("Enter a number:");
        context.pipedOutputStream.write("1\n".getBytes());
        context.pipedOutputStream.flush();
    }

    @Given("I enter data in console {int} {int} {string} {int} {int}")
    public void iEnterDataInConsole(int width, int height, String weights, int startX, int startY)
            throws InterruptedException, IOException {
        waitForOutputContains("Enter a number:");
        context.pipedOutputStream.write((width + "\n").getBytes());
        waitForOutputContains("Enter a number:");
        context.pipedOutputStream.write((height + "\n").getBytes());
        String w = weights.replaceAll("[,\\[\\]]", "").trim();
        waitForOutputContains("weights");
        context.pipedOutputStream.write((w + "\n").getBytes());
        waitForOutputContains("Enter a number:");
        context.pipedOutputStream.write((startX + "\n").getBytes());
        waitForOutputContains("Enter a number:");
        context.pipedOutputStream.write((String.valueOf(startY)).getBytes());
    }

    @When("I am finishing entering data")
    public void iAmFinishingEnteringData() throws IOException {
        context.pipedOutputStream.write("\n".getBytes());
        context.pipedOutputStream.flush();
    }

    @Then("I should see no error messages")
    public void iShouldSeeNoErrorMessages() {
        Assertions.assertThrows(AssertionError.class, () -> waitForOutputContains("Error!"));
    }

    @Then("I should see error messages")
    public void iShouldSeeErrorMessages() {
        Assertions.assertDoesNotThrow(() -> {
            waitForOutputContains("Error!");
        });
    }

    @Given("I entered json {string}")
    public void iEnteredJsonData(String data) throws InterruptedException, IOException {
        waitForOutputContains("Enter JSON");
        System.out.println("JSON data: " + data);
        context.pipedOutputStream.write(data.getBytes());
        context.pipedOutputStream.flush();
    }

    @Given("I select json input option")
    public void iSelectJsonInputOption() throws InterruptedException, IOException {
        waitForOutputContains("Enter a number:");
        context.pipedOutputStream.write("3\n".getBytes());
        context.pipedOutputStream.flush();
    }

    private void waitForOutputContains(String expected) throws InterruptedException {
        int maxTries = 50;
        while (maxTries-- > 0) {
            String outputStreamString = context.outputStream.toString();
            if (outputStreamString.contains(expected)) {
                context.outputStream.reset();
                return;
            }
            Thread.sleep(100);
        }
        throw new AssertionError("Timed out waiting for output to contain: " + expected);
    }

    @Given("I select {string} in menu")
    public void iSelectInMenu(String opt) throws InterruptedException, IOException {
        waitForOutputContains("Enter a number:");
        context.pipedOutputStream.write((opt+"\n").getBytes());
        context.pipedOutputStream.flush();
    }
}
