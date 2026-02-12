package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.util.List;

public class BtlBasePage extends BasePage {

    // לוקייטורים לתפריט הראשי ולחיפוש
    @FindBy(css = ".main-menu > li > a")
    private List<WebElement> mainMenuItems;

    @FindBy(id = "SearchInput")
    private WebElement searchField;

    @FindBy(css = ".search-button")
    private WebElement searchButton;

    @FindBy(linkText = "סניפים וערוצי שירות")
    private WebElement branchesButton;

    // קונסטרקטור
    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    // 1. הגדרת ENUM לתפריט הראשי
    public enum MainMenu {
        BENEFITS("קצבאות והטבות"),
        INSURANCE_PREMIUMS("דמי ביטוח"),
        SERVICES("שירותים ומידע"),
        ABOUT("אודות");

        private String text;
        MainMenu(String text) { this.text = text; }
        public String getText() { return text; }
    }

    // 2. פונקציה להקלקלה על תפריט ראשי לפי ה-Enum
    public void clickOnMainMenu(MainMenu menu) {
        for (WebElement item : mainMenuItems) {
            if (item.getText().trim().contains(menu.getText())) {
                item.click();
                return;
            }
        }
    }

    // 3. פונקציה להקלקלה על תת-תפריט לפי טקסט (String)
    public void clickOnSubMenu(String subMenuName) {
        // ממתינים שהתפריט יפתח ויהיה ניתן ללחוץ על תת-התפריט
        By subMenuLocator = By.linkText(subMenuName);
        wait.until(ExpectedConditions.elementToBeClickable(subMenuLocator)).click();
    }

    // 4. פונקציה משולבת לניווט מלא
    public void navigateTo(MainMenu menu, String subMenu) {
        clickOnMainMenu(menu);
        clickOnSubMenu(subMenu);
    }

    // 5. פונקציית חיפוש
    public void search(String term) {
        wait.until(ExpectedConditions.visibilityOf(searchField));
        searchField.clear();
        searchField.sendKeys(term);
        searchButton.click();
    }

    // 6. מעבר לדף סניפים - מחזיר מופע של הדף החדש
    public BranchesPage clickBranches() {
        branchesButton.click();
        return new BranchesPage(driver);
    }
}