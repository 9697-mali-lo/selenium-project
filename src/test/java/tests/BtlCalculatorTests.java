package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.BtlBasePage;
import pages.InsuranceCalculatorPage;
import java.time.LocalDate;
import java.util.Random;

public class BtlCalculatorTests extends TestBase {

    @Test(description = "חישוב דמי ביטוח לבחור ישיבה")
    public void testYeshivaStudentCalculator() {
        HomePage homePage = new HomePage(driver);

        // ניווט דרך התפריט: דמי ביטוח -> דמי ביטוח לאומי
        homePage.navigateTo(BtlBasePage.MainMenu.INSURANCE_PREMIUMS, "דמי ביטוח לאומי");

        // בדיקת תוצאה צפויה: כותרת הדף
        Assert.assertTrue(driver.getPageSource().contains("דמי ביטוח לאומי"), "לא הגענו לדף דמי ביטוח לאומי");

        // כניסה למחשבון (בהנחה שיצרנו פונקציה כזו או לחיצה על לינק)
        homePage.clickOnSubMenu("מחשבון לחישוב דמי ביטוח");
        InsuranceCalculatorPage calcPage = new InsuranceCalculatorPage(driver);

        // הגרלת תאריך לידה (לפחות 18 שנה אחורה ועד 70)
        String randomBirthDate = generateRandomBirthDate(18, 70);

        // צעד ראשון: הזנת תאריך לידה
        calcPage.fillBirthDate(randomBirthDate);
        calcPage.clickContinue();

        // צעד שני: בחירת "לא" לקצבת נכות
        calcPage.selectNoInvalidity();
        calcPage.clickContinue();

        // בדיקת תוצאות החישוב (סעיף 6 - סיום)
        // הערה: בגלל שהערכים קבועים בתרגיל, אנו בודקים את הטקסט המופיע בדף
        String pageContent = driver.getPageSource();
        Assert.assertTrue(pageContent.contains("43"), "דמי ביטוח לאומי לא תקינים");
        Assert.assertTrue(pageContent.contains("120"), "דמי ביטוח בריאות לא תקינים");
        Assert.assertTrue(pageContent.contains("163"), "סך הכל לא תקין");
    }

    /**
     * פונקציית עזר להגרלת תאריך לידה בפורמט DD/MM/YYYY
     */
    private String generateRandomBirthDate(int minAge, int maxAge) {
        Random random = new Random();
        int age = random.nextInt(maxAge - minAge + 1) + minAge;
        LocalDate date = LocalDate.now().minusYears(age).minusDays(random.nextInt(365));

        // החזרת התאריך בפורמט המתאים לשדה (לפעמים צריך String.format)
        return String.format("%02d%02d%d", date.getDayOfMonth(), date.getMonthValue(), date.getYear());
    }
}