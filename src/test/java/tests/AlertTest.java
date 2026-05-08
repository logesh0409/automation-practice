package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertPage;

public class AlertTest extends BaseTest {

    @Test
    public void testSimpleAlert() {
        AlertPage alert = new AlertPage(driver);
        alert.openAlertPage();
        alert.triggerSimpleAlert();
        alert.acceptSimpleAlert();

        Assert.assertTrue(alert.getAlertResult().length() > 0);
    }

    @Test
    public void testConfirmAccept() {
        AlertPage alert = new AlertPage(driver);
        alert.openAlertPage();
        alert.acceptConfirm();

        Assert.assertTrue(alert.getConfirmResult().toLowerCase().contains("true"));
    }

    @Test
    public void testConfirmDismiss() {
        AlertPage alert = new AlertPage(driver);
        alert.openAlertPage();
        alert.dismissConfirm();

        Assert.assertTrue(alert.getConfirmResult().toLowerCase().contains("false"));
    }

    @Test
    public void testPromptAlert() {
        AlertPage alert = new AlertPage(driver);
        alert.openAlertPage();
        alert.submitPrompt("admin");

        Assert.assertTrue(alert.getPromptResult().contains("admin"));
    }
}
