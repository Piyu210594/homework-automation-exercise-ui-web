package com.web.automation.steps;

import com.web.automation.pages.ProductPage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class ProductStepDef {
    @When("I click on Products button")
    public void iClickOnProductsButton() {
        new ProductPage().clickProductsButton();
    }

    @Then("I should be navigated to ALL PRODUCTS page")
    public void iShouldBeNavigatedToALLPRODUCTSPage() {
        new ProductPage().verifyAllProductsPage();
    }

    @And("I should see products list")
    public void iShouldSeeProductsList() {
        new ProductPage().verifyProductsListVisible();
    }

    @When("I click on View Product of first product")
    public void iClickOnViewProductOfFirstProduct() {
        new ProductPage().clickFirstViewProduct();
    }

    @Then("I should be landed on product detail page")
    public void iShouldBeLandedOnProductDetailPage() {
        new ProductPage().verifyProductDetails();
    }

    @And("I should see product details")
    public void iShouldSeeProductDetails() {
        new ProductPage().verifyProductDetailsPage();
    }

    @When("I search for product {string}")
    public void iSearchForProduct(String product) {
        new ProductPage().searchProduct(product);

    }

    @And("I should see only searched products related to {string}")
    public void iShouldSeeOnlySearchedProductsRelatedTo(String product) {
       new ProductPage().verifySearchedProductsRelatedTo(product);
    }

    @Then("I should see searched product for search Result")
    public void iShouldSeeForSearchResult() {
        new ProductPage().verifySearchedProductsVisible();
    }
}
