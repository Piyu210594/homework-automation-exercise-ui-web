package com.web.automation.steps;

import com.web.automation.pages.TestCasesPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;

public class TestCaseStepDef {
    @Then("I click on Testcases Link")
    public void iClickOnTestcasesLink() {
       new TestCasesPage().clickOnTestcaseLink();
    }

    @And("I validate {string} title")
    public void iValidateTitle(String expected) {
        new TestCasesPage().validateTestcaseTitle(expected);
    }
}
