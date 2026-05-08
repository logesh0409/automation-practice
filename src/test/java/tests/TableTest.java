package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TablePage;

public class TableTest extends BaseTest {

    @Test
    public void testSortableTableHeaders() throws InterruptedException {
        TablePage table = new TablePage(driver);
        Thread.sleep(3000);
        table.openTablePage();
        Thread.sleep(3000);
        Assert.assertTrue(table.getSortableColumnHeaders().contains("Last Name"));
    }

    @Test
    public void testColumnSorting() {
        TablePage table = new TablePage(driver);
        table.openTablePage();
        String firstRowBeforeSort = table.getSortableFirstRowLastName();
        table.clickLastNameHeader();

        Assert.assertNotEquals(table.getSortableFirstRowLastName(), firstRowBeforeSort);
    }

    @Test
    public void testPagedTableFirstPage() {
        TablePage table = new TablePage(driver);
        table.openTablePage();

        Assert.assertTrue(table.getPagedRowCount() > 1);
        Assert.assertTrue(table.getPagedColumnHeaders().contains("Student Name"));
    }

    @Test
    public void testPaginationNavigation() {
        TablePage table = new TablePage(driver);
        table.openTablePage();
        String firstRowBeforeNext = table.getPagedFirstRowStudentName();
        table.clickNextPage();

        Assert.assertNotEquals(table.getPagedFirstRowStudentName(), firstRowBeforeNext);
    }
}
