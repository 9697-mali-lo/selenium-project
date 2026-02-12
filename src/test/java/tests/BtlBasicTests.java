package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.BranchesPage;

public class BtlBasicTests extends TestBase {

    @Test(priority = 1, description = "בדיקת חיפוש דמי לידה")
    public void testSearchFunctionality() {
        HomePage homePage = new HomePage(driver);
        String searchTerm = "חישוב סכום דמי לידה ליום";

        // שלב 3: ביצוע חיפוש
        homePage.search(searchTerm);

        // בדיקת תוצאה צפויה
        String currentTitle = driver.getTitle();
        Assert.assertTrue(driver.getPageSource().contains("תוצאות חיפוש עבור " + searchTerm),
                "כותרת החיפוש אינה תקינה");
    }

    @Test(priority = 2, description = "בדיקת דף סניפים ומידע")
    public void testBranchesAndDetails() {
        HomePage homePage = new HomePage(driver);

        // שלב 4: כניסה לסניפים
        BranchesPage branchesPage = homePage.clickBranches();

        // בדיקת תוצאה צפויה - כותרת הדף
        Assert.assertTrue(driver.getTitle().contains("סניפים וערוצי שירות"));

        // שלב 5: כניסה לסניף ובדיקת מידע
        branchesPage.selectFirstBranch();

        Assert.assertTrue(branchesPage.isAddressDisplayed(), "מידע על כתובת חסר");
        Assert.assertTrue(branchesPage.isReceptionDisplayed(), "מידע על קבלת קהל חסר");
        Assert.assertTrue(branchesPage.isPhoneResponseDisplayed(), "מידע על מענה טלפוני חסר");
    }
}