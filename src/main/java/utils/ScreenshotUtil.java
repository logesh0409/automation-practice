package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class ScreenshotUtil {

    private ScreenshotUtil() {
    }

    public static String capture(WebDriver driver, String testName) {
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss_SSS").format(new Date());
        String path = "screenshots/" + testName + "_" + timestamp + ".png";

        try {
            File destination = new File(path);
            Files.createDirectories(destination.toPath().getParent());
            File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Files.copy(source.toPath(), destination.toPath());
            return destination.getAbsolutePath();
        } catch (IOException e) {
            throw new IllegalStateException("Unable to save screenshot for " + testName, e);
        }
    }
}
