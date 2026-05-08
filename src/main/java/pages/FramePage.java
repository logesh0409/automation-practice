package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FramePage extends BasePage {

    private final By listIframe = By.cssSelector("iframe[src*='iframe-list']");
    private final By interactiveIframe = By.cssSelector("iframe[src*='iframe-interactive']");
    private final By pageHeading = By.tagName("h1");
    private final By firstListItem = By.id("iframe0");
    private final By incrementButton = By.id("incBtn");
    private final By totalValue = By.id("numField");

    public FramePage(WebDriver driver) {
        super(driver);
    }

    public void openIframePage() {
        openPath("/pages/embedded-pages/iframes/");
    }

    public void switchToFirstIframe() {
        switchToFrame(listIframe);
    }

    public void switchToInteractiveIframe() {
        switchToFrame(interactiveIframe);
    }

    public String getFrameHeadingText() {
        return getText(pageHeading);
    }

    public String getFirstListItemText() {
        return getText(firstListItem);
    }

    public void clickIncrementButton() {
        clickElement(incrementButton);
    }

    public String getTotalValue() {
        return waitForVisibility(totalValue).getAttribute("value");
    }

    public void switchBackToMainPage() {
        switchToDefaultContent();
    }

    public String getMainPageHeadingText() {
        return getText(pageHeading);
    }
}
