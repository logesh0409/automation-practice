package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.FramePage;

public class FrameTest extends BaseTest {

    @Test
    public void testIframeInteraction() {
        FramePage frame = new FramePage(driver);
        frame.openIframePage();
        frame.switchToInteractiveIframe();
        frame.clickIncrementButton();

        Assert.assertEquals(frame.getTotalValue(), "5");
    }

    @Test
    public void testNestedIframeContent() {
        FramePage frame = new FramePage(driver);
        frame.openIframePage();
        frame.switchToFirstIframe();

        Assert.assertEquals(frame.getFirstListItemText(), "iFrame List Item 0");
    }

    @Test
    public void testSwitchBackToMainPage() {
        FramePage frame = new FramePage(driver);
        frame.openIframePage();
        frame.switchToFirstIframe();
        frame.switchBackToMainPage();

        Assert.assertEquals(frame.getMainPageHeadingText(), "iFrames");
    }
}
