package com.web.automation.pages;

import com.web.automation.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;
import java.util.List;

/**
 * Author: Priyanka
 * Description: This class represents the Product Page of the Automation Exercise website.
 *              It contains WebElements and actions for products listing, viewing product details,
 *              searching products, and verifying product information.
 */
public class ProductPage extends Utility {

    // -------------------- Locators -------------------- //

    @FindBy(xpath = "//a[@href='/products']")
    WebElement productsButton; // Button to navigate to Products page

    @FindBy(xpath = "//h2[normalize-space()='All Products']")
    WebElement allProductsText; // Header text on All Products page

    @FindBy(xpath = "//div[@class='features_items']")
    WebElement productsList; // Container for all product items

    @FindBy(xpath = "//a[contains(text(),'View Product')]")
    List<WebElement> viewProductButtons; // Buttons to view individual product details

    // Product details page elements
    @FindBy(xpath = "//div[@class='product-information']/h2")
    WebElement productName; // Product name on detail page

    @FindBy(xpath = "//div[@class='product-information']/p[1]")
    WebElement category; // Product category

    @FindBy(xpath = "//div[@class='product-information']//span/span")
    WebElement price; // Product price

    @FindBy(xpath = "//b[text()='Availability:']")
    WebElement availability; // Product availability

    @FindBy(xpath = "//b[text()='Condition:']")
    WebElement condition; // Product condition

    @FindBy(xpath = "//b[text()='Brand:']")
    WebElement brand; // Product brand

    @FindBy(id = "search_product")
    WebElement searchInput; // Input field to search products

    @FindBy(id = "submit_search")
    WebElement searchButton; // Search button

    @FindBy(xpath = "//h2[contains(text(),'Searched Products')]")
    WebElement searchedProductsHeading; // Header after performing search

    @FindBy(xpath = "//div[@class='productinfo text-center']/p")
    List<WebElement> productNames; // List of searched products

    // -------------------- Actions / Methods -------------------- //

    /**
     * Clicks the 'Products' button to navigate to the Products page
     */
    public void clickProductsButton() {
        clickOnElement(productsButton);
    }

    /**
     * Verifies that the 'All Products' page is visible
     */
    public void verifyAllProductsPage() {
        Assert.assertTrue(verifyThatElementIsDisplayed(allProductsText), "ALL PRODUCTS page not visible");
    }

    /**
     * Verifies that the products list is visible on the page
     */
    public void verifyProductsListVisible() {
        Assert.assertTrue(verifyThatElementIsDisplayed(productsList), "Products list is not visible");
    }

    /**
     * Clicks the 'View Product' button of the first product using JavaScript
     */
    public void clickFirstViewProduct() {
        clickUsingJS(viewProductButtons.get(0));
    }

    /**
     * Verifies that the product details page is visible
     */
    public void verifyProductDetailsPage() {
        Assert.assertTrue(verifyThatElementIsDisplayed(productName), "Product name not visible");
    }

    /**
     * Verifies all main product details: category, price, availability, condition, and brand
     */
    public void verifyProductDetails() {
        Assert.assertTrue(verifyThatElementIsDisplayed(category), "Category not visible");
        Assert.assertTrue(verifyThatElementIsDisplayed(price), "Price not visible");
        Assert.assertTrue(verifyThatElementIsDisplayed(availability), "Availability not visible");
        Assert.assertTrue(verifyThatElementIsDisplayed(condition), "Condition not visible");
        Assert.assertTrue(verifyThatElementIsDisplayed(brand), "Brand not visible");
    }

    /**
     * Searches for a product by name
     * @param productName Name of the product to search
     */
    public void searchProduct(String productName) {
        sendTextToElement(searchInput, productName);
        clickOnElement(searchButton);
    }

    /**
     * Verifies that 'Searched Products' heading is visible
     */
    public void verifySearchedProductsVisible() {
        waitUntilVisibilityOfElement(searchedProductsHeading, 10);
        Assert.assertTrue(searchedProductsHeading.isDisplayed(), "SEARCHED PRODUCTS heading not visible");
    }

    /**
     * Verifies that all displayed products after search contain the keyword
     * @param keyword Keyword to verify in product names
     */
    public void verifySearchedProductsRelatedTo(String keyword) {
        Assert.assertTrue(productNames.size() > 0, "No products displayed after search");

        for (WebElement product : productNames) {
            Assert.assertTrue(
                    product.getText().toLowerCase().contains(keyword.toLowerCase()),
                    "Unrelated product found: " + product.getText()
            );
        }
    }
}
