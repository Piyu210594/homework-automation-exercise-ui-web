package com.web.automation.steps;

import com.web.automation.pages.ContactUsPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ContactUsStepDef {

    ContactUsPage contactUsPage = new ContactUsPage();

    @When("I click on Contact Us button")
    public void iClickOnContactUsButton() {
        contactUsPage.clickContactUs();
    }

    @Then("I should see message {string}")
    public void iShouldSeeText(String text) {
        contactUsPage.verifyGetInTouchVisible(text);
    }

    @When("I enter contact name {string}, email {string}, subject {string} and message {string}")
    public void iEnterContactDetails(String name, String email, String subject, String message) {
        contactUsPage.fillContactForm(name, email, subject, message);
    }

    @And("I upload file {string}")
    public void iUploadFile(String filePath) {
        contactUsPage.uploadFile(filePath);
    }

    @And("I click on Submit button")
    public void iClickOnSubmitButton() {
        contactUsPage.submitForm();
    }

    @And("I accept the alert")
    public void iAcceptTheAlert() {
        contactUsPage.acceptAlert();
    }

    @Then("I should see success message {string}")
    public void iShouldSeeSuccessMessage(String message) {
        contactUsPage.verifySuccessMessage(message);
    }

    @When("I click on Home button")
    public void iClickOnHomeButton() {
        contactUsPage.clickHomeButton();
    }
}


