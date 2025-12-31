package com.web.automation.steps;

import com.web.automation.pages.LoginPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStepDef {

    @Then("I should see {string} after click on login")
    public void iShouldSeeAfterClickOnLogin(String expected) {
        new LoginPage().verifyTitleOfLogin(expected);

    }

    @When("I login with email {string} and password {string}")
    public void iLoginWithEmailAndPassword(String email, String password) {
        new LoginPage().enterEmailPassword(email,password);
        new LoginPage().clickOnLoginButton();
    }


    @And("Verify error {string} is visible")
    public void verifyErrorYourEmailOrPasswordIsIncorrectIsVisible(String expected) {
        new LoginPage().validateErrorMessage(expected);

    }

    @Then("I click on Logout button")
    public void iClickOnLogoutButton() {
        new LoginPage().clickOnLogoutButton();
    }

    @And("I enter registered email {string}")
    public void iEnterRegisteredEmail(String reg_email) {
        new LoginPage().enterRegisterEmail(reg_email);

    }

    @Then("Verify error message {string} is visible")
    public void verifyErrorMessageEmailAddressAlreadyExistIsVisible(String expected) {
       new LoginPage().validateErrorEmailMessage(expected);
    }
}
