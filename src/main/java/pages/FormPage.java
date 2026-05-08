package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FormPage extends BasePage {

    private final By username = By.name("username");
    private final By password = By.name("password");
    private final By comments = By.name("comments");
    private final By checkboxOne = By.cssSelector("input[name='checkboxes[]'][value='cb1']");
    private final By checkboxTwo = By.cssSelector("input[name='checkboxes[]'][value='cb2']");
    private final By radioTwo = By.cssSelector("input[name='radioval'][value='rd2']");
    private final By dropdown = By.name("dropdown");
    private final By submitButton = By.cssSelector("input[type='submit']");
    private final By resultBody = By.tagName("body");

    public FormPage(WebDriver driver) {
        super(driver);
    }

    public void openFormPage() {
        openPath("/pages/forms/html-form/");
    }

    public void fillForm(String user, String pass, String comment, String dropdownText) throws InterruptedException {
        enterText(username, user);
        enterText(password, pass);
        enterText(comments, comment);
        Thread.sleep(3000);
        selectRadioTwo();
        Thread.sleep(3000);
        selectCheckboxOne();
        Thread.sleep(3000);
        selectDropdown(dropdownText);
    }

    public void selectDropdown(String visibleText) {
        selectDropdownByVisibleText(dropdown, visibleText);
    }

    public void selectRadioTwo() {
        if (!waitForVisibility(radioTwo).isSelected()) {
            clickElement(radioTwo);
        }
    }

    public void selectCheckboxOne() {
        if (!waitForVisibility(checkboxOne).isSelected()) {
            clickElement(checkboxOne);
        }
    }

    public void selectCheckboxTwo() {
        if (!waitForVisibility(checkboxTwo).isSelected()) {
            clickElement(checkboxTwo);
        }
    }

    public void submitForm() {
        waitForVisibility(submitButton).submit();
    }

    public String getConfirmationText() {
        return getText(resultBody);
    }
}
