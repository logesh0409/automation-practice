package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlertPage extends BasePage {

    private final By alertButton = By.id("alertexamples");
    private final By confirmButton = By.id("confirmexample");
    private final By promptButton = By.id("promptexample");
    private final By alertResult = By.id("alertexplanation");
    private final By confirmResult = By.id("confirmreturn");
    private final By promptResult = By.id("promptreturn");

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public void openAlertPage() {
        openPath("/pages/basics/alerts-javascript/");
    }

    public void triggerSimpleAlert() {
        clickElement(alertButton);
    }

    public void acceptSimpleAlert() {
        switchToAlert().accept();
    }

    public void acceptConfirm() {
        clickElement(confirmButton);
        switchToAlert().accept();
    }

    public void dismissConfirm() {
        clickElement(confirmButton);
        switchToAlert().dismiss();
    }

    public void submitPrompt(String value) {
        clickElement(promptButton);
        switchToAlert().sendKeys(value);
        switchToAlert().accept();
    }

    public String getAlertResult() {
        return getText(alertResult);
    }

    public String getConfirmResult() {
        return getText(confirmResult);
    }

    public String getPromptResult() {
        return getText(promptResult);
    }
}
