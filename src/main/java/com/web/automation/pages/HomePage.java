package com.web.automation.pages;

import com.web.automation.utility.Utility;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;

/**
 * Author: Priyanka
 * Description: This class represents the Home Page of the Automation Exercise website.
 *              It contains WebElements and actions related to the Footer Subscription,
 *              Cart, and other homepage interactions.
 */
public class HomePage extends Utility {

    // -------- Footer Subscription Elements --------

    @CacheLookup
    @FindBy(xpath = "//h2[text()='Subscription']")
    WebElement subscriptionText; // Subscription section header

    @CacheLookup
    @FindBy(id = "susbscribe_email")
    WebElement emailInput; // Input field to enter email for subscription

    @CacheLookup
    @FindBy(id = "subscribe")
    WebElement subscribeButton; // Subscribe button

    @CacheLookup
    @FindBy(xpath = "//div[contains(text(),'You have been successfully subscribed!')]")
    WebElement successMessage; // Success message after subscription

    @CacheLookup
    @FindBy(xpath = "//a[normalize-space()='Cart']//i[@class='fa fa-shopping-cart']")
    WebElement cart; // Cart icon/button

    // -------- Actions / Methods --------

    /**
     * Scrolls the page down to the footer section where Subscription is visible
     */
    public void scrollToFooter() {
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", subscriptionText);
    }

    /**
     * Verify that the Subscription text is displayed correctly
     * @param expectedText Expected text for Subscription header
     */
    public void verifySubscriptionText(String expectedText) {
        waitUntilVisibilityOfElement(subscriptionText, 10);
        verifyText(subscriptionText.getText(), expectedText,
                "Subscription text mismatch");
    }

    /**
     * Enter email and click on Subscribe button
     * @param email Email to subscribe
     */
    public void enterEmailAndSubscribe(String email) {
        sendTextToElement(emailInput, email);
        clickOnElement(subscribeButton);
    }

    /**
     * Verify the success message after subscription
     * @param expectedMessage Expected success message
     */
    public void verifySubscriptionSuccessMessage(String expectedMessage) {
        waitUntilVisibilityOfElement(successMessage, 10);
        verifyText(successMessage.getText(), expectedMessage,
                "Subscription success message mismatch");
    }

    /**
     * Click on Cart icon/button
     */
    public void clickOnCart() {
        clickOnElement(cart);
    }
}
