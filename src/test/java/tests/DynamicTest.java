package tests;

import base.BaseTest;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DynamicPage;
import utils.ConfigReader;

import java.time.Duration;

public class DynamicTest extends BaseTest {

    @Test
    public void testHiddenFieldVisibility() {
        DynamicPage dynamic = new DynamicPage(driver);
        dynamic.openDynamicButtonsPage();

        Assert.assertFalse(dynamic.isFirstDynamicButtonVisible());
        dynamic.revealFirstDynamicButton();
        Assert.assertTrue(dynamic.isFirstDynamicButtonVisible());
    }

    @Test
    public void testDynamicElementInteraction() {
        DynamicPage dynamic = new DynamicPage(driver);
        dynamic.openDynamicButtonsPage();
        dynamic.clickAllDynamicButtons();

        Assert.assertTrue(dynamic.isDynamicMessageVisible());
    }

    @Test
    public void testRedirectValidation() {
        DynamicPage dynamic = new DynamicPage(driver);
        dynamic.openRedirectPage();
        dynamic.clickTwoSecondRedirect();

        new WebDriverWait(driver, Duration.ofSeconds(ConfigReader.getTimeout()))
                .until(ExpectedConditions.urlContains("/redirected/"));
        Assert.assertTrue(dynamic.getCurrentUrl().contains("/redirected/"));
    }
}
