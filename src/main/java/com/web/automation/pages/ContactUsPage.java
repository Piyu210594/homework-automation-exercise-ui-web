package com.web.automation.pages;

import com.web.automation.utility.Utility;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

/**
 * Author: Priyanka
 * Description: This class represents the Contact Us page of the Automation Exercise website.
 *              It contains WebElements using Page Factory and actions that can be performed
 *              on the Contact Us page, such as filling the contact form, uploading files,
 *              submitting the form, and validating messages.
 */
public class ContactUsPage extends Utility {

    // WebElements on Contact Us page
    @FindBy(xpath = "//a[normalize-space()='Contact us']")
    WebElement contactUsButton; // Button to open Contact Us form

    @FindBy(xpath = "//h2[normalize-space()='Get In Touch']")
    WebElement getInTouchText; // Header text 'Get In Touch'

    @FindBy(name = "name")
    WebElement nameField; // Name input field

    @FindBy(name = "email")
    WebElement emailField; // Email input field

    @FindBy(name = "subject")
    WebElement subjectField; // Subject input field

    @FindBy(id = "message")
    WebElement messageField; // Message textarea field

    @FindBy(name = "upload_file")
    WebElement uploadFile; // File upload input

    @FindBy(name = "submit")
    WebElement submitButton; // Submit button

    @FindBy(xpath = "//div[@class='status alert alert-success']")
    WebElement successMessage; // Success message after form submission

    @FindBy(xpath = "//a[normalize-space()='Home']")
    WebElement homeButton; // Home button to navigate back to homepage

    // Actions / Methods

    /** Click on the Contact Us button */
    public void clickContactUs() {
        clickOnElement(contactUsButton);
    }

    /** Verify that 'Get In Touch' text is visible */
    public void verifyGetInTouchVisible(String text) {
        verifyThatTextIsDisplayed(getInTouchText, text);
    }

    /**
     * Fill the Contact Us form
     * @param name Name of the user
     * @param email Email of the user
     * @param subject Subject of the message
     * @param message Message content
     */
    public void fillContactForm(String name, String email, String subject, String message) {
        sendTextToElement(nameField, name);
        sendTextToElement(emailField, email);
        sendTextToElement(subjectField, subject);
        sendTextToElement(messageField, message);
    }

    /**
     * Upload a file in the Contact Us form
     * @param filePath Path to the file to be uploaded
     */
    public void uploadFile(String filePath) {
        uploadFile.sendKeys(System.getProperty("user.dir") + "/" + filePath);
    }

    /** Click on the Submit button */
    public void submitForm() {
        clickOnElement(submitButton);
    }

    /**
     * Verify the success message after form submission
     * @param expected Expected success message
     */
    public void verifySuccessMessage(String expected) {
        String actual = getTextFromElement(successMessage);
        verifyIncludeText(actual, expected);
    }

    /** Click on the Home button */
    public void clickHomeButton() {
        clickOnElement(homeButton);
    }
}
