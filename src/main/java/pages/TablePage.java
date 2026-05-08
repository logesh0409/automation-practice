package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class TablePage extends BasePage {

    private final By sortableHeaders = By.cssSelector("#sortableTable th");
    private final By sortableLastNameHeader = By.cssSelector("#sortableTable th:nth-child(1)");
    private final By sortableFirstRowLastName = By.cssSelector("#sortableTable tbody tr:first-child td:first-child");
    private final By pagedHeaders = By.cssSelector("#pagedTable th");
    private final By pagedRows = By.cssSelector("#pagedTable tbody tr");
    private final By pagedFirstRowStudentName = By.cssSelector("#pagedTable tbody tr:first-child td:first-child");
    private final By nextPageButton = By.id("nextPage");

    public TablePage(WebDriver driver) {
        super(driver);
    }

    public void openTablePage() {
        openUrl(Paths.get("src", "test", "resources", "testpages", "table-fixture.html").toAbsolutePath().toUri().toString());
    }

    public List<String> getSortableColumnHeaders() {
        return waitForAllVisible(sortableHeaders).stream().map(WebElement::getText).collect(Collectors.toList());
    }

    public List<String> getPagedColumnHeaders() {
        return waitForAllVisible(pagedHeaders).stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public int getPagedRowCount() {
        return waitForAllVisible(pagedRows).size();
    }

    public void clickLastNameHeader() {
        clickElement(sortableLastNameHeader);
    }

    public String getSortableFirstRowLastName() {
        return getText(sortableFirstRowLastName);
    }

    public void clickNextPage() {
        clickElement(nextPageButton);
    }

    public String getPagedFirstRowStudentName() {
        return getText(pagedFirstRowStudentName);
    }
}
