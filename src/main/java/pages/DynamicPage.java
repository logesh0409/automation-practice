package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DynamicPage extends BasePage {

    private final By startButton = By.id("button00");
    private final By buttonOne = By.id("button01");
    private final By buttonTwo = By.id("button02");
    private final By buttonThree = By.id("button03");
    private final By successMessage = By.id("buttonmessage");
    private final By redirectTwoSeconds = By.id("delaygotobounce");

    public DynamicPage(WebDriver driver) {
        super(driver);
    }

    public void openDynamicButtonsPage() {
        openPath("/challenges/synchronization/dynamic-buttons-01/");
    }

    public void openRedirectPage() {
        openPath("/pages/navigation/javascript-redirects/");
    }

    public void clickAllDynamicButtons() {
        clickElement(startButton);
        clickElement(buttonOne);
        clickElement(buttonTwo);
        clickElement(buttonThree);
    }

    public boolean isDynamicMessageVisible() {
        return isVisible(successMessage);
    }

    public boolean isFirstDynamicButtonVisible() {
        return isVisible(buttonOne);
    }

    public void revealFirstDynamicButton() {
        clickElement(startButton);
        waitForVisibility(buttonOne);
    }

    public void clickTwoSecondRedirect() {
        clickElement(redirectTwoSeconds);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
