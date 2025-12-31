package com.web.automation.steps;

import com.web.automation.pages.RegisterPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class RegisterStepdef {
    @Given("I navigate to the homepage")
    public void iNavigateToTheHomepage() {
        new RegisterPage().clickConsentIfPresent();
    }
    @Given("I accept consent if visible")
    public void iAcceptConsentIfVisible() {
        new RegisterPage().clickConsentIfPresent();
    }

    @And("I validate homepage is visible or not")
    public void iValidateHomepageIsVisibleOrNot() {
        new RegisterPage().validateHomepageTitle();
    }

    @When("I click on Signup or Login button")
    public void iClickOnSignupOrLoginButton() {
        new RegisterPage().clickOnLoginButton();
    }

    @Then("I should see {string} message")
    public void iShouldSeeMessage(String expected) {
        new RegisterPage().verifyNewUserMessage(expected);

    }
    @When("I enter name {string}")
    public void iEnterName(String name) {
        new RegisterPage().enterNewName(name);
    }
    @And("I enter email {string}")
    public void iEnterEmail(String email) {
        new RegisterPage().enterNewEmail(email);
    }

    @And("I click on Signup button")
    public void iClickOnSignupButton() {
        new RegisterPage().clickOnSignUpButton();
    }

    @And("I click on Create Account button")
    public void iClickOnCreateAccountButton() {
        new RegisterPage().clickCreateAccount();
    }


    @Then("I should see {string}")
    public void iShouldSee(String name) {
        new RegisterPage().verifyLoggedInUserName(name);
    }

    @When("I click on Delete Account button")
    public void iClickOnDeleteAccountButton() {
        new RegisterPage().clickOnDeleteAccount();
    }


    @Then("I should see {string} message for new user")
    public void iShouldSeeMessageForNewUser(String expected) {
        new RegisterPage().verifyAccountMessage(expected);
    }

    @When("I fill account details with title {string}, password {string}, birth_date {string}, birth_month {string}, birth_year {string}")
    public void iFillAccountDetailsWithTitlePasswordBirth_dateBirth_monthBirth_year(String title, String password, String birth_date, String birth_month, String birth_year) {
        new RegisterPage().selectTitle(title);
        new RegisterPage().enterPassword(password);
        new RegisterPage().selectDate(birth_date);
        new RegisterPage().selectMonth(birth_month);
        new RegisterPage().selectYear(birth_year);
    }
    @And("I select newsletter and special offers checkboxes")
    public void iSelectNewsletterAndSpecialOffersCheckboxes() {
        new RegisterPage().enableNewsletter(true);
        new RegisterPage().enableOffers(true);
    }

    @And("I fill address details with first_name {string}, last_name {string}, company {string}, address_one {string}, address_two {string}, country {string}, state {string}, city {string}, zipcode {string}, mobile_number {string}")
    public void iFillAddressDetailsWithFirst_nameLast_nameCompanyAddressAddressCountryStateCityZipcodeMobile_number
            (String first_name, String last_name, String company, String address_one, String address_two, String country, String state, String city, String zipcode, String mobile) {
        new RegisterPage().enterFirstName(first_name);
        new RegisterPage().enterLastName(last_name);
        new RegisterPage().enterCompany(company);
        new RegisterPage().enterAddress1(address_one);
        new RegisterPage().enterAddress2(address_two);
        new RegisterPage().selectCountry(country);
        new RegisterPage().enterState(state);
        new RegisterPage().enterCity(city);
        new RegisterPage().enterZipcode(zipcode);
        new RegisterPage().enterMobileNumber(mobile);
    }

    @Then("I should see {string} message for once new account created")
    public void iShouldSeeMessageForOnceNewAccountCreated(String expected) {
        new RegisterPage().validateMessageNewAccountCreated(expected);
    }

    @When("I click on Continue button")
    public void iClickOnContinueButton() {
        new RegisterPage().clickOnContinueAccountCreated();
    }

    @Then("I should see {string} message after delete")
    public void iShouldSeeMessageAfterDelete(String expected) {
        new RegisterPage().validateMessageAfterDelete(expected);
    }
}
