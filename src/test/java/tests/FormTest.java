package tests;

import base.BaseTest;
import org.apache.hc.core5.reactor.Command;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FormPage;

public class FormTest extends BaseTest {

    @Test(priority = 1)
    public void testValidForm() throws InterruptedException {
        FormPage form = new FormPage(driver);
        form.openFormPage();
        Thread.sleep(3000);
        form.fillForm("adminUser", "admin123", "Valid form submission", "Drop Down Item 2");
        Thread.sleep(3000);
        form.submitForm();

        Assert.assertTrue(form.getConfirmationText().contains("adminUser"));
    }

    @Test(priority = 2)
    public void testDropdown() throws InterruptedException {
        FormPage form = new FormPage(driver);
        form.openFormPage();
        Thread.sleep(2000);
        form.selectDropdown("Drop Down Item 2");
        Thread.sleep(2000);
        form.submitForm();

        Assert.assertTrue(form.getConfirmationText().contains("Drop Down Item 2"));
    }

    @Test(priority = 3)
    public void testRadioButton() {
        FormPage form = new FormPage(driver);
        form.openFormPage();
        form.selectRadioTwo();
        form.submitForm();

        Assert.assertTrue(form.getConfirmationText().contains("rd2"));
    }

    @Test(priority = 4)
    public void testCheckbox() throws InterruptedException {
        FormPage form = new FormPage(driver);
        form.openFormPage();
        Thread.sleep(2000);
        form.selectCheckboxOne();
        Thread.sleep(2000);
        form.selectCheckboxTwo();
        Thread.sleep(2000);
        form.submitForm();

        Assert.assertTrue(form.getConfirmationText().contains("cb1"));
    }

    @Test(priority = 5)
    public void testEmptyForm() {
        FormPage form = new FormPage(driver);
        form.openFormPage();
        form.submitForm();

        Assert.assertTrue(form.getConfirmationText().contains("username"));
    }
}
