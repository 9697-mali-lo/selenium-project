package pages;

import org.openqa.selenium.WebDriver;

/**
 * מחלקה המייצגת את דף הבית של ביטוח לאומי.
 * יורשת מ-BtlBasePage ומקבלת את כל יכולות התפריט והחיפוש.
 */
public class HomePage extends BtlBasePage {

    public HomePage(WebDriver driver) {
        // קריאה לקונסטרקטור של BtlBasePage שמפעיל את ה-PageFactory
        super(driver);
    }
}