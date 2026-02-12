package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BtlBasePage;
import pages.HomePage;
import pages.UnemploymentCalculatorPage;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class UnemploymentTests extends TestBase {

    @Test(description = "חישוב דמי אבטלה")
    public void testUnemploymentCalculator() {
        HomePage homePage = new HomePage(driver);

        // 1. כניסה לקצבאות והטבות -> אבטלה
        homePage.navigateTo(BtlBasePage.MainMenu.BENEFITS, "אבטלה");

        // 2. לחצי על הלינק: מחשבוני דמי אבטלה
        homePage.clickOnSubMenu("מחשבוני דמי אבטלה");

        // 3. היכנסי לחישוב סכום דמי אבטלה
        homePage.clickOnSubMenu("חישוב סכום דמי אבטלה");
        UnemploymentCalculatorPage unemploymentPage = new UnemploymentCalculatorPage(driver);

        // 4. מלאי תאריך הפסקת עבודה (עד חודש אחורה מהיום)
        String lastMonthDate = LocalDate.now().minusMonths(1).format(DateTimeFormatter.ofPattern("ddMMyyyy"));
        unemploymentPage.enterTerminationDate(lastMonthDate);

        // 5. גיל: מעל 28 ולחיצה על המשך
        unemploymentPage.selectAgeAbove28();
        unemploymentPage.clickContinue();

        // 6. מלאי סכומי השתכרות (נזין 10,000 ש"ח כדוגמה לכל החודשים)
        unemploymentPage.fillSalaries("10000");
        unemploymentPage.clickContinue();

        // 7. בדיקה שמופיע דף תוצאות חישוב
        Assert.assertTrue(driver.getPageSource().contains("תוצאות חישוב"), "דף תוצאות החישוב לא נפתח");

        // 8. בדיקה שהנתונים הנדרשים מופיעים על המסך
        Assert.assertTrue(unemploymentPage.areResultsDisplayed(), "אחד מנתוני התוצאה (שכר יומי/דמי אבטלה) חסר בדף");
    }
}