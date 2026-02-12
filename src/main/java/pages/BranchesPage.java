package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

/**
 * מחלקה המייצגת את דף סניפים וערוצי שירות.
 * יורשת מ-BtlBasePage כי גם כאן מופיע התפריט הראשי והחיפוש.
 */
public class BranchesPage extends BtlBasePage {

    // לוקייטור לרשימת הסניפים (לפי ה-HTML של האתר)
    @FindBy(css = ".branch-name a, .branch-item")
    private List<WebElement> branchList;

    // לוקייטורים למידע בתוך דף סניף ספציפי
    @FindBy(xpath = "//*[contains(text(), 'כתובת')]")
    private WebElement addressSection;

    @FindBy(xpath = "//*[contains(text(), 'קבלת קהל')]")
    private WebElement receptionSection;

    @FindBy(xpath = "//*[contains(text(), 'מענה טלפוני')]")
    private WebElement phoneSection;

    public BranchesPage(WebDriver driver) {
        super(driver);
    }

    /**
     * פונקציה הנכנסת לסניף הראשון שמופיע ברשימה
     */
    public void clickOnFirstBranch() {
        if (!branchList.isEmpty()) {
            branchList.get(0).click();
        } else {
            throw new RuntimeException("לא נמצאו סניפים ברשימה!");
        }
    }

    /**
     * פונקציות לבדיקת קיום המידע הנדרש
     */
    public boolean isAddressDisplayed() {
        return addressSection.isDisplayed();
    }

    public boolean isReceptionDisplayed() {
        return receptionSection.isDisplayed();
    }

    public boolean isPhoneResponseDisplayed() {
        return phoneSection.isDisplayed();
    }
}