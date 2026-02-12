package tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.BtlBasePage;
import pages.HomePage;

public class BtlNavigationTests extends TestBase {

    // 1. הגדרת מקור הנתונים - 5 דפים שונים מקטגוריית "קצבאות והטבות"
    @DataProvider(name = "navigationPages")
    public Object[][] getPagesData() {
        return new Object[][] {
                {"אבטלה", "אבטלה"},
                {"זקנה", "זקנה"},
                {"ילדים", "ילדים"},
                {"סיעוד", "סיעוד"},
                {"נכות כללית", "נכות כללית"}
        };
    }

    // 2. הטסט המורץ 5 פעמים עם נתונים משתנים
    @Test(dataProvider = "navigationPages", description = "בדיקת ניווט ופירורי לחם ל-5 דפים")
    public void testBreadcrumbsNavigation(String subMenuName, String expectedBreadcrumb) {
        HomePage homePage = new HomePage(driver);

        // שימוש בפונקציה הגנרית שיצרנו ב-BtlBasePage
        homePage.navigateTo(BtlBasePage.MainMenu.BENEFITS, subMenuName);

        // איתור אלמנט ה-Breadcrumbs (נתיב הניווט)
        // בדרך כלל נמצא תחת קלאס בשם breadcrumb או ol/li
        WebElement breadcrumbElement = driver.findElement(By.cssSelector(".breadcrumb, .bread-crumbs"));

        String actualText = breadcrumbElement.getText();

        // בדיקה שהדף הנכון עלה לפי פירורי הלחם
        Assert.assertTrue(actualText.contains(expectedBreadcrumb),
                "נתיב הניווט (Breadcrumb) לא תקין! צפוי: " + expectedBreadcrumb + " אך נמצא: " + actualText);
    }
}