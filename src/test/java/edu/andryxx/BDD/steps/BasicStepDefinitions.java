package edu.andryxx.BDD.steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;

public class BasicStepDefinitions {
    private boolean condition;
    @Given("the condition is true")
    public void theConditionIsTrue() {
        condition = true;
    }

    @Then("print 1")
    public void print1() {
        if (condition) {
            System.out.println("1");
        } else {
            throw new AssertionError("Condition was not true");
        }
    }
}
