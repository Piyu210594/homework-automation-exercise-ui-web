package com.web.automation.steps;

import com.web.automation.pages.HomePage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class HomePageStepDef {
    @When("I scroll down to the footer")
    public void iScrollDownToTheFooter() {
        new HomePage().scrollToFooter();
    }

    @Then("I should see {string} text")
    public void iShouldSeeText(String expected) {
        new HomePage().verifySubscriptionText(expected);
    }

    @When("I subscribe with email {string}")
    public void iSubscribeWithEmail(String email) {
        new HomePage().enterEmailAndSubscribe(email);
    }

    @Then("I should see success message {string} after subscription")
    public void iShouldSeeSuccessMessageAfterSubscription(String expected) {
        new HomePage().verifySubscriptionSuccessMessage(expected);
    }

    @Then("I click on Cart")
    public void iClickOnCart() {
        new HomePage().clickOnCart();
    }
}
